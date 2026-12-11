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
package org.byteliberi.easydriver.impl;

import java.util.List;
import org.byteliberi.easydriver.DBTable;

/**
 * This interface is implemented by the classes which represent
 * the database relationships between the database tables.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 * 
 * @param T Class of the fields
 */
public interface Relationship<T> {

	/**
	 * Getter or the related table
	 * @return related table
	 */
	public DBTable<T> getRelatedTable();

	/**
	 * Getter of the related field
	 * @return fields in the related table
	 */
	public List<RelatedFields<T>> getRelationFields();
	
	/**
	 * Getter of the alias name of the related table,
	 * this is useful in the join part of a select query,
	 * where the same table name could be used more
	 * than once.
	 * @return
	 */
	public String getAlias();
}
