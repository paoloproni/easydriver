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
package org.byteliberi.easydriver.fields.decorations;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.byteliberi.easydriver.TableField;

/**
 * This is a particular decoration, used to specify an inverse order
 * for an <code>ORDER BY</code> clause.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 *
 * @param <T> Type of the field that we want to put in the <code>ORDER BY</code> clause
 * with reverse order. 
 */
public class Desc<T> extends TableField<T> {
	private final static String DESC = " DESC ";
	
	/**
	 * Field that we want to put in the <code>ORDER BY</code> clause
	 * with reverse order.
	 */
	private TableField<T> field;	
	
	/**
	 * Creates a new instance of this class
	 * @param field Field that we want to put in the <code>ORDER BY</code>
	 * clause with reverse order.
	 */
	public Desc(final TableField<T> field) {
		this.field = field;
	}
	
	/**
	 * Get the complete name of the field, followed by a <code>DESC</code> clause.
	 * @return Complete name.
	 */
	@Override	
	public String getCompleteName() {
		final StringBuilder sb = new StringBuilder();
		sb.append(this.field.getCompleteName()).append(DESC);
		return sb.toString();
	}
	
	/**
	 * Get the name of the field, followed by a <code>DESC</code> clause.
	 * @return Name of the field to order. 
	 */
	@Override
	public String getName() {
		final StringBuilder sb = new StringBuilder();
		sb.append(this.field.getName()).append(DESC);
		return sb.toString();
	}

	@Override
	public T map(ResultSet rs, int index) throws SQLException {
		return this.field.map(rs, index);
	}

	@Override
	public void map(PreparedStatement pstm, int index, T value) throws SQLException {
		this.field.map(pstm, index, value);
	}
}