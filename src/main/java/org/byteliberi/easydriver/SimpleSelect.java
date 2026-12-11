/*
 * EasyDriver is a library that let a programmer build queries easier
 * than using plain JDBC.
 * Copyright (C) 2011 Paolo Proni
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.byteliberi.easydriver;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * This class is used to make a query that reads a single field only.
 * @author Paolo Proni 
 *
 * @param <T> Selected field class type.
 * @param <K> Primary key class type.
 */
public class SimpleSelect<T,K> {
	private TableField<T> selectField = null;	
	private PreparedStatement pstm = null;
	private TableField<K> primaryKey = null;
	
	@SuppressWarnings("unchecked")
	public SimpleSelect(final Connection con, final TableField<T> selectField, 
						final DBTable<?> table) throws SQLException {
		
		this.selectField = selectField;
		this.primaryKey = (TableField<K>) table.getPrimaryKey().getSingleField();
		
		final StringBuilder sb = new StringBuilder(100);
		sb.append("SELECT ").append(selectField.getCompleteName())
		  .append(" FROM ").append(table.getCompleteName())
		  .append(" WHERE ").append(this.primaryKey.getCompleteName()).append("=?");
		this.pstm = con.prepareStatement(sb.toString());
		
	}
	
	public T readSingleField(K pkValue) throws SQLException {
		primaryKey.map(this.pstm, 1, pkValue);
		final ResultSet rs = this.pstm.getResultSet();
		if (rs.next())
			return selectField.map(rs, 1);
		else
			return null;
	}
}
