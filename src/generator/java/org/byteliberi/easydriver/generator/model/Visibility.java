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

/**
 * This is the visibility of a an element, such as a property or a method in a Java class.
 * 
 * @author Paolo Proni
 */
public enum Visibility {
	PRIVATE("private"), PACKAGE(""), PROTECTED("protected"), PUBLIC("public");
	
	/**
	 * This is the string which will appear in the generated class.
	 */
	private String token;
	
	/**
	 * Creates a new instance of this class.
	 * @param token This is the string which will appear in the generated class. 
	 */
	private Visibility(final String token) {
		this.token = token;		
	}
	
	/**
	 * Getter of the string which will appear in the generated class.
	 * @return string which will appear in the generated class.
	 */
	public final String getToken() {
		return this.token;
	}
}
