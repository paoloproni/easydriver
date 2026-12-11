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
package org.byteliberi.easydriver.impl;

import org.byteliberi.easydriver.TableField;
import org.byteliberi.easydriver.ExpressionAPI;

/**
 * This interface is implemented by the queries which can have
 * a <code>WHERE</code> clause
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 */
public interface FilteredQueryAPI {
	public final static String WHERE = " WHERE ";
	
	/**
	 * Set a <code>WHERE</code> clause of the query, where the
	 * passed field has to be equal to a lately passed parameter
	 * @param field Field that will put in a <code>WHERE</code> clause
	 * such as <code>field name = ?</code>
	 */
	public void setWhere(TableField<?> field);

	/**
	 * Set a <code>WHERE</code> clause of the query.
	 * @param exp Single expression, it could be an <code>equals</code> or an <code>AND</code> etc...
	 */
	public void setWhere(ExpressionAPI exp);

	/**
	 * Set a complex <code>WHERE</code> clause of the query, made by
	 * several logical part, such as several MANY, OR etc...
	 * @param exp <code>WHERE</code> clause, made by a list of logical operators.
	 */
	public void setWhere(ExpressionAPI[] exp);
}

