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

import java.sql.ResultSet;
import java.sql.SQLException;

import org.byteliberi.easydriver.ObjectFactory;

/**
 * This class is a mapper which reads some data from a Result Set and creates
 * zero or one value object: it tries to read one record in the result set, 
 * then creates a value object and fills it properties with the column of
 * the read result set.
 * <P>
 * This class should not be used directly by the user of this libray.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 *
 * @param <T> Class of the value object that this class returns.
 */
class SingleRecordObjectMap<T> implements RecordObjectMap<T> {
	/**
	 * Value Object
	 */
	private T result = null;

	/**
	 * Creates a new instance of the value object, that will be stored inside the
	 * current instance, then reads a record from the result set and it fills the
	 * object parameters. 
	 */
	public void map(final ResultSet rs, final ObjectFactory<T> mapper) throws SQLException {
		result = mapper.map(rs);
	}

	/**
	 * Getter of the result.
	 * @return the found value object or null if no records have been found.
	 */
	public T getResult() {
		return this.result;
	}
}
