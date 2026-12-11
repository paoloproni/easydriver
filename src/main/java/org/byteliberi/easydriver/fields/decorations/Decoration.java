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
 * A <code>Decoration</code> is some text that add something to
 * a field name, such as a function name.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 *
 * @param <T> Type of the table field.
 */
public class Decoration<T> extends TableField<T> {
	/**
	 * Name of the function
	 */
	private String functionName;
	
	/**
	 * Field whose name we want to decorate
	 */
	private TableField<T> field;
	
	/**
	 * Creates a new instance of this class.
	 * @param field Field whose name we want to decorate.
	 * @param functionName Name of the function we want to add.
	 */
	public Decoration(final TableField<T> field, final String functionName) {
		this.field = field;
		this.functionName = functionName;
	}
	
	/**
	 * Creates a text with a function and the name.
	 * @return Function followed by the field name  
	 */
	@Override
	public String getName() {
		final StringBuilder sb = new StringBuilder();
		sb.append(this.functionName).append('(').append(this.field.getName()).append(')');
		return sb.toString();
	}
	
	/**
	 * Creates a text with a function and the name.
	 * @return Function followed by the field complete name 
	 */
	@Override
	public String getCompleteName() {
		final StringBuilder sb = new StringBuilder();
		sb.append(this.functionName).append('(').append(this.field.getCompleteName()).append(')');
		return sb.toString();
	}
	
	@Override
	public T map(final ResultSet rs, final int index) throws SQLException {
		return this.field.map(rs, index);
	}

	@Override
	public void map(PreparedStatement pstm, int index, T value) throws SQLException {
		this.field.map(pstm, index, value);
	}
}
