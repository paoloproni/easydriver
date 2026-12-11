/*
 * EasyDriver is a library that let a programmer build queries easier
 * than using plain JDBC.
 * Copyright (C) 2012 Paolo Proni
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

import org.byteliberi.easydriver.SelectQuery;
import org.byteliberi.easydriver.TableField;

public class In<T> extends DualOperator {
	private final static String OPERATOR = " in (";
	private final static String NEGATED_OPERATOR = " not in ("; 
	
	public In(final TableField<T> field, final String valueList, final boolean negation) {
		super(field, negation ? NEGATED_OPERATOR : OPERATOR, valueList + ")");
	}
	
	public In(final TableField<T> field, final SelectQuery<T> subQuery) {
		super(field, OPERATOR, subQuery.createQueryString() + ") ");
	}
}
