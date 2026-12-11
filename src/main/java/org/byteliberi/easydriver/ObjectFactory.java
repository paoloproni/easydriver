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

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * An <code>ObjectFactory</code> is a factory which creates a new instance
 * of a value object and fills its properties with the values read from
 * a JDBC result set.
 * 
 * @param T Class of the newly created value object.
 */
public interface ObjectFactory<T> {

	/**
	 * Creates an object of class T and fills its properties,
	 * reading from the passed result set.
	 * 
	 * @param rs Result set which is created by the query that this
	 * factory belongs to.
	 * @return Value object
	 * @throws SQLException A problem occurred with the query or the database itself.
	 */
    public T map(ResultSet rs) throws SQLException;
}
