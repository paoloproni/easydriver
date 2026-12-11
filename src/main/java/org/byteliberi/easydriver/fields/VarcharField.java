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
package org.byteliberi.easydriver.fields;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import org.byteliberi.easydriver.DBTable;
import org.byteliberi.easydriver.TableField;

/**
 * This is a table field that matches the VARCHAR database type.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class VarcharField extends TableField<String> {
	/**
	 * This instance is used when the caller needs the map methods only.
	 */
	private final static VarcharField empty = new VarcharField();
	
	/**
	 * Creates a new instance of this class.
	 */
	private VarcharField() {
		super();
	}
	
	/**
	 * Returns a singleton empty instance.
	 * @return This instance is used when the caller needs the map methods only.
	 */
	public static VarcharField getEmpty() {
		return empty;
	} 
	
	/**
	 * Creates a new instance of this class.
	 * @param name Field name.
	 * @param table This field belong to the specified table.
	 */
	public VarcharField(final String name, final DBTable<?> table) {
		super(name, table);
	}
	
	/**
	 * Creates a new instance of this class.
	 * @param name Field name.
	 * @param annullable This is true when this field accepts a null value	 
	 * @param table This field belongs to the specified table.
	 */
	public VarcharField(final String name, final boolean annullable, final DBTable<?> table) {
		super(name, annullable, table);
	}

    
	@Override
	public final String map(final ResultSet rs, final int index) throws SQLException {
		final String res = rs.getString(index);
		if (rs.wasNull())
			return null;
		else
			return res;
	}

	@Override
	public final void map(final PreparedStatement pstm, final int index, final String value) throws SQLException {        
		if (value == null) {
			if (isAnnullable())
				pstm.setNull(index, Types.VARCHAR);
			else
				throw new SQLException("Attempt to set a null value to the field " + getCompleteName());
		}
		else
			pstm.setString(index, value);
	}
}
