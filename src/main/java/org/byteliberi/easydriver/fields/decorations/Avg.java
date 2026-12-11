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
import org.byteliberi.easydriver.fields.DoubleField;

/**
 * An <code>Avg</code> calculates the average of a column.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class Avg extends TableField<Double> {	
	private final static String TEXT = "AVG";
	
	/**
	 * Name of the field of which we want to calculate the average 
	 */
	private String name;
	
	/**
	 * Complete name of the field of which we want to calculate the average
	 */
	private String completeName;	
	
	/**
	 * Creates a new instance of this class.
	 * @param field Field to calculate te average
	 */
	public Avg(TableField<?> field) {		
		this.name = fillName( field.getName() );
		this.completeName = fillName( field.getCompleteName() );
	}
	
	// TODO create a constructor that accepts an ExpressionAPI
	
	/**
	 * Creates a string with the function name followed by
	 * the field name as a parameter.
	 * @return String with the function to be inserted in the
	 * query string.
	 */
	private String fillName(final String name) {
		final StringBuilder sb = new StringBuilder();
		sb.append(TEXT).append('(').append(name).append(')');
		return sb.toString();
	}
	
	@Override
	public String getCompleteName() {
		return this.completeName;
	}
	
	@Override
	public String getName() {
		return this.name;
	}
	
	@Override
	public Double map(ResultSet rs, int index) throws SQLException {
		return ( DoubleField.getEmpty() ).map(rs, index);		
	}

	@Override
	public void map(PreparedStatement pstm, int index, Double value) throws SQLException {
		// useless		
	}
}
