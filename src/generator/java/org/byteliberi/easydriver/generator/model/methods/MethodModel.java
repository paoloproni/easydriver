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
package org.byteliberi.easydriver.generator.model.methods;

import org.byteliberi.easydriver.generator.model.ConstructorGeneratorAPI;
import org.byteliberi.easydriver.generator.model.Visibility;

/**
 * This class is extended by the models which represents a method.
 * 
 * @author Paolo Proni
 */
public abstract class MethodModel implements ConstructorGeneratorAPI {
	public final static String VOID_TOKEN = "void";
	
	/**
	 * Public, protected, package or private.
	 */
	protected Visibility visibility;
	
	/**
	 * Type of the return value or void.
	 */
	protected String returnClass;
	
	/**
	 * Name of the instance method.
	 */
	protected String methodName;
	
	/**
	 * Name of the property.
	 */
	protected String propName;
	
	/**
	 * Creates a new instance of this class
	 * @param visibility Public, protected, package or private.
	 * @param returnClass Type of the return value or void.
	 * @param methodName Name of the instance method.
	 * @param propName Name of the property.
	 */
	public MethodModel(final Visibility visibility, final String returnClass, 
						final String methodName, final String propName) {
		this.visibility = visibility;
		this.returnClass = returnClass;
		this.methodName = methodName;
		this.propName = propName;
	}
}
