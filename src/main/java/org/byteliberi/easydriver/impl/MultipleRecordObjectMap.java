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
import java.util.LinkedList;
import java.util.List;

import org.byteliberi.easydriver.ObjectFactory;

/**
 * This class is a mapper which reads some data from a Result Set and creates
 * zero, one or more value objects: for each found records in the result set,
 * this class creates one value object and fills its property values.
 * <P>
 * This class should not be used directly by the user of this libray.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 *
 * @param <T> Class of the value object that this class returns.
 */
class MultipleRecordObjectMap<T> implements RecordObjectMap<T> {
	/**
	 * Result list, it is filled by the read data from the Result Set.
	 */
	private LinkedList<T> result = new LinkedList<T>();

	/**
	 * This method reads the Result Set data and calls the passed object factory, in order
	 * to create a new instance of the Value Object and appends it to the result list.
	 */
	@Override
	public void map(final ResultSet rs, final ObjectFactory<T> mapper) throws SQLException {
		result.add( mapper.map(rs) );
	}

	/**
	 * This method simply get the list of value objects that have been created
	 * by the {@link #map(ResultSet, ObjectFactory)} method.
	 * 
	 * @return Result list, it is filled by the read data from the Result Set.
	 * It can be an empy list, but it should never be null.
	 */
	public List<T> getResult() {
		return this.result;
	}
}
