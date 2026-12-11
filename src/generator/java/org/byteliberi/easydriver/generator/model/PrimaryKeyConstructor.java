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

import java.io.PrintStream;
import java.text.MessageFormat;
import java.util.List;

import org.byteliberi.easydriver.generator.Utils;

/**
 * This class creates two constructors: one has no parameters and the other
 * has the parameters that match the fields in the primary key.
 * 
 * @author Paolo Proni
 */
public class PrimaryKeyConstructor implements ConstructorGeneratorAPI {
	private final String className;
	private final List<PropertyModel> params;
	
	/**
	 * Creates a new instance of this class.
	 * @param className Name of the class.
	 * @param params Parameter which have to be passed to the constructor.
	 */
	public PrimaryKeyConstructor(final String className, final List<PropertyModel> params) {
		this.className = Utils.getCamelNameFirstCapital( className );
		this.params = params;
	}
	
	@Override
	public void write(final PrintStream out) {
		// Empty constructor
		out.println("\tpublic " + className + "() {");
		out.println("\t}");
		out.println();
		
		// Constructor for the primary key
		out.print("\tpublic " + className + "(");
		final StringBuilder sb = new StringBuilder();
		for (PropertyModel pm : this.params) {
			sb.append("final ").append(pm.getPropertyClass()).append(' ')
			  .append(Utils.getCamelName( pm.getName()) ).append(',');
		}
		sb.deleteCharAt(sb.length() - 1);
		sb.append(") {");
		out.println(sb.toString());
		
		for (PropertyModel pm : this.params) {
			final String propName = Utils.getCamelName( pm.getName());
			out.println(MessageFormat.format("\t\tthis.{0} = {0};", propName));
		}
				
		out.println("\t}");
	}
}
