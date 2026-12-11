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
package org.byteliberi.easydriver.generator.model;
import java.util.List;

/**
 * This class contains the initialization values for a property bean.
 * @author Paolo Proni
 */
public class FieldInit {
	/**
	 * When it is true, the field is not an external class
	 */
	private boolean simpleField;
	
	/**
	 * When the field is simple, this is the field name, 
	 * with the first character as capital letter.
	 */
	private String fieldName;

	/**
	 * Then the field is not simple, this is the list of 
	 * constructor fields
	 */
	private List<String> fieldNames;
	
	/**
	 * Property name, that points to a local instance variable.
	 */
	private String propertyName;
	
	/**
	 * This is the name of an external Class, which matches
	 * a table that is connected by a foreign key.
	 */
	private String referredClassName;
	
	/**
	 * Creates a new instance for 
	 * @param fieldName Javized field name
	 */
	public FieldInit(final String fieldName) {
		this.fieldName = fieldName;
		this.simpleField = true;
	}
	
	/**
	 * Creates a new instance for this class, when the field matches an external class
	 * @param fieldNames List of javized field names
	 */
	public FieldInit(final List<String> fieldNames, final String propertyName, final String referredClassName) {
		this.fieldNames = fieldNames;
		this.propertyName = propertyName;
		this.referredClassName = referredClassName;
	}
	
	/**
	 * Checks if this is a simple field
	 * @return When it is true, the field is not an external class
	 */
	public boolean isSimpleField() {
		return this.simpleField;
	}
	
	/**
	 * Getter of the javized field name
	 * @return Name of the property
	 */
	public String getFieldName() {
		return this.fieldName;
	}
	
	/**
	 * Getter of the javized field names.
	 * @return Name of the properties to initialize the external field
	 */
	public List<String> getFieldNames() {
		return this.fieldNames;
	}
	
	/**
	 * Getter of the referred class name
	 * @return Name of the class with matches the table that is referenced by a foreign key.
	 */
	public String getReferredClassName() {
		return this.referredClassName;
	}
	
	/**
	 * Getter of the propery name
	 * @return Property name, that points to a local instance variable.
	 */
	public String getPropertyName() {
		return this.propertyName;
	}
}
