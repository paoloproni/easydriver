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

import java.io.PrintStream;

import org.byteliberi.easydriver.generator.model.Visibility;

/**
 * This class models a a setter method
 * @author Paolo Proni
 */
public class SetMethodModel extends MethodModel {

	/**
	 * Creates a new instance of this model.
	 * @param visibility Public, protected, package or private.
	 * @param returnClass Type of the return value or void.
	 * @param methodName Name of the instance method.
	 * @param propName Name of the property.
	 */
	public SetMethodModel(final Visibility visibility, final String returnClass, 
						  final String methodName, final String propName) {
		super(visibility, returnClass, methodName, propName);
	}

	@Override
	public void write(final PrintStream out) {
		StringBuilder sb = new StringBuilder();
		sb.append('\t').append(visibility.getToken()).append(" final void ").append(methodName).append('(')
		  .append("final ").append(returnClass)
		  .append(' ').append(propName).append(") {");
		out.println(sb.toString());
	
		sb = new StringBuilder();
		sb.append("\t\tthis.").append(propName).append(" = ").append(propName).append(';');
		out.println(sb.toString());
		
		out.println("\t}");
	}
}
