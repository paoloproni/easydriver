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

import org.byteliberi.easydriver.TableField;

/**
 * This class contains the field or the fields that are
 * part of the primary key of a table.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 * 
 * @param <T> Class of a single primary key
 */
public class PrimaryKey<T> {
	/**
	 * Single field of the primary key, if there is one only.
	 */
	private TableField<T> field;
	
	/**
	 * Fiels of the primary key, if there are many.
	 */
	private TableField<?>[] fields;
	
	/**
	 * Creates a new instance of this class
	 * @param field Single field of the primary key, if there is one only.	
	 */
	public PrimaryKey(TableField<T> field) {
		this.field = field;
		this.fields = new TableField<?>[] { field };
	}

	/**
	 * Creates new instance of this class. 
	 * @param fieldList Fiels of the primary key, if there are many.
	 */
	public PrimaryKey(TableField<?>[] fieldList) {
		this.field = null;
		this.fields = fieldList;
	}

	/**
	 * Getter of the primary key fields
	 * @return Fiels of the primary key, if there are many.
	 */
	public TableField<?>[] getFields() {
		return this.fields;
	}

	/**
	 * Getter of the single primary key field
	 * @return Single field of the primary key, if there is one only.
	 * @throws UnsupportedOperationException This exception is risen
	 * if this method is called and the primary key is made by one
	 * field only.
	 */
	public TableField<T> getSingleField() {
		if (field == null)
			throw new UnsupportedOperationException(
						"There is more than one field in the primary key");

		return this.field;
	}

	/**
	 * This method checks if in the primary key there is one field
	 * @return true if the primary key is made by one field only.
	 */
	public boolean isSingle() {
		return (this.fields == null) || (this.fields.length == 0);
	}
}

