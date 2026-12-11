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
package org.byteliberi.easydriver.generator;

import org.byteliberi.easydriver.generator.model.PropertyModel;

/**
 * This class associates a column name with a bean property.
 * @author Paolo Proni
 */
public class FieldPropertyAssociation {
	/**
	 * Property which is going to appear in the generated class.
	 */
	private PropertyModel prop;
	
	/**
	 * Name of the column.
	 */
	private String fieldName;
	
	/**
	 * If true, the column accepts a null value.
	 */
	private boolean annullable;

	/**
	 * Creates a new instance of this class
	 */
	public FieldPropertyAssociation() {		
	}
	
	/**
	 * Creates a new instance of this class
	 * @param prop Property which is going to appear in the generated class.
	 * @param fieldName Name of the column.
	 * @param annullable If this is true, the column accepts a null value.
	 */
	public FieldPropertyAssociation(final PropertyModel prop, final String fieldName, final boolean annullable) {
		this.prop = prop;
		this.fieldName = fieldName;
		this.annullable = annullable;
	}
	
	/**
	 * Sets if the columnn accepts a null value
	 * @param nullable If this is true, the column accepts a null value.
	 */
	public void setNullable(final boolean nullable) {
		this.annullable = nullable;
	}

	/**
	 * Checks if the column accepts a null value
	 * @return If this is true, the column accepts a null value.
	 */
	public boolean isNullable() {
		return this.annullable;
	}
	
	/**
	 * Gets the property
	 * @return Property which is going to appear in the generated class.
	 */
	public PropertyModel getProp() {
		return prop;
	}

	/**
	 * Sets the property
	 * @param prop Property which is going to appear in the generated class.
	 */
	public void setProp(PropertyModel prop) {
		this.prop = prop;
	}

	/**
	 * Gets the field name
	 * @return Name of the column.
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * Sets the field name
	 * @param fieldName Name of the column.
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}
}
