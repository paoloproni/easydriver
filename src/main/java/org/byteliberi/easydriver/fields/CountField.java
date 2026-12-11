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

/**
 * This is a calculated field, which counts the records.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class CountField extends IntField {
	private final static String COUNT = "COUNT(*)";
	
	private final static CountField instance = new CountField();
	
	/**
	 * Creates a new instance of this class.
	 */
	private CountField() {
		super(COUNT, false, null);
	}
	
	public static CountField getInstance() {
		return instance;
	}
	
	/**
	 * Get the <code>count(*)</code> string.
	 * @return count(*)
	 */
	public String getName() {
		return COUNT;
	}
	
	/**
	 * Get the <code>count(*)</code> string.
	 * @return count(*)
	 */
	public String getCompleteName() {
		return COUNT;
	}
	
	/**
	 * Get the fact that this calculated field is not annullable
	 * @return false
	 */
	public boolean isAnnullable() {
		return false;
	}
}
