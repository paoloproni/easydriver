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

import java.util.UUID;

import org.byteliberi.easydriver.DBTable;

/**
 * This is a constant field, used to specify some uuid
 * constants
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class UUIDConstantField extends UUIDField {
	/**
	 * Field name
	 */
	private String name;
	
	public UUIDConstantField(final UUID value, final DBTable<?> table) {
		super(value.toString(), table);
		this.name = String.valueOf( value );
	}
	
	/**
	 * Creates a new instance of this class.
	 * @param value Constant expression.
	 * @param table This field belong to the specified table.
	 */
	public UUIDConstantField(final String value, final DBTable<?> table) {
		super(value, table);
		this.name = value;
	}
	
	/**
	 * Get the constant expression
	 * @return the constant expression
	 */
	@Override
	public String getCompleteName() {
		return this.name;
	}
	
	/**
	 * Get the constant expression
	 * @return the constant expression
	 */
	@Override
	public String getName() {
		return this.name;
	}	
}
