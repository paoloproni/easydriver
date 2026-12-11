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
package org.byteliberi.easydriver.expressions;

import org.byteliberi.easydriver.TableField;

/**
 * This expression increments the value of a field by 1 unit.
 * A typical use case is an update query, for a counter.
 * 
 * @author Paolo Proni
 */
public class Incrementor extends Equals {
	
	/**
	 * Creates a new instance of this class
	 * @param field Field which has to be incremented by one.
	 */
	public Incrementor(TableField<?> field) {
		super(field.getName(), field.getName() + "+1 ");
	}	
}
