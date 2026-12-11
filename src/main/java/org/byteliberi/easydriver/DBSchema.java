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

/**
 * A schema is an aggregation of tables and other database objects.
 * Some databases use the concept of schema as an alias for a db user.
 * Here is just in order to complete tables names for application
 * with more than one schema.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class DBSchema {
	/**
	 * Schema name
	 */
	private String name;

	/**
	 * Creates a new instance of this class, setting an empty schema name
	 */
	public DBSchema() {
		setName("");
	}

	/**
	 * Creates a new instance of this class
	 * @param schemaName Schema name
	 */
	public DBSchema(final String schemaName) {
		setName(schemaName);
	}

	/**
	 * Getter of the schema name
	 * @return Schema name
	 */
	public final String getName() {
		return this.name;
	}

	/**
	 * Setter of the schema name
	 * @param schemaName Schema name
	 */
	private void setName(final String schemaName) {
		if (schemaName == null)
			throw new IllegalArgumentException("The schema name can be emtpy, but not null");

		this.name = schemaName;
	}
}