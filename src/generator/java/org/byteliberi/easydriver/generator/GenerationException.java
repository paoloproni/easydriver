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

/**
 * This exception is raised when a logical problem occurred during the
 * source files generation.
 * 
 * @author Paolo Proni
 */
public class GenerationException extends Exception {
	private static final long serialVersionUID = 4908654778306772732L;

	/**
	 * Creates a new instance of this exception
	 */
	public GenerationException() {
		super();
	}
	
	/**
	 * Creates a new instance of this exception
	 * @param msg Explanatory message
	 */
	public GenerationException(final String msg) {
		super(msg);
	}
}
