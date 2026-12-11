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

import org.byteliberi.easydriver.ObjectFactory;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * This interface is implemented by the mappers that get a single value object
 * or a list.<P>
 * This should never be used directly by the API user.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 *
 * @param <T> Class of the value objects that are created by this class.
 */
interface RecordObjectMap<T> {
	/**
	 * 
	 * This method reads the Result Set data and calls the passed object factory, in order
	 * to create a new instance of the Value Object or a list on Value Objects and appends
	 * them to the result list.
	 *
	 * @param rs Result Set where to read the data
	 * @param mapper Creates the value objects
	 * @throws SQLException A problem occurred with the query or the database. 
	 */
	public void map(ResultSet rs, ObjectFactory<T> mapper) throws SQLException;
}
