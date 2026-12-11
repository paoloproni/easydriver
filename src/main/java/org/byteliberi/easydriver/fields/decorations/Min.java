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
package org.byteliberi.easydriver.fields.decorations;

import org.byteliberi.easydriver.TableField;

/**
 * A <code>Min</code> function finds the max value for a field.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 * 
 * @param <T> Class type of the field whose we want to find the min value.
 */
public class Min<T> extends Decoration<T> {
	private final static String TEXT = "MIN";
		
	/**
	 * Creates a new instance of this class.
	 * @param field Field whose we want to find the max. 
	 */
	public Min(final TableField<T> field) {
		super(field, TEXT);
	}
}
