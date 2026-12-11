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

import org.byteliberi.easydriver.ExpressionAPI;
import org.byteliberi.easydriver.TableField;
import org.byteliberi.easydriver.postgresql.Ilike;

/**
 * This factory class creates a <code>like</code> operator
 * which is case insensitive.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class LikeCIFactory {
// TODO: the constructors should look for some property which describes the database in order to choose the proper implementation
	
	/**
	 * Creates a new instance of the special case insensitive
	 * <code>LIKE</code> operator.
	 * @param field Field name lays at the left of the operator, a <code>?</code>
	 * is put at its right.
	 * @return case insensitive like operator.
	 */
	public static DualOperator newLikeCI(TableField<?> field) {
		return new Ilike(field);
	}
	
	/**
	 * Creates a new instance of the special case insensitive
	 * <code>LIKE</code> operator.
	 * 
	 * @param field Field name lays at the left of the operator.
	 * @param right String which lays at the right of the operator.
	 * @return case insensitive like operator.
	 */
	public static DualOperator newLikeCI(TableField<?> field, String right) {
		return new Ilike(field, right);
    }

	/**
	 * Creates a new instance of the special case insensitive
	 * <code>LIKE</code> operator.
	 * 
	 * @param left left String which lays at the left of the operator.
	 * @param right right String which lays at the right of the operator.
	 * @return case insensitive like operator.
	 */
	public static DualOperator newLikeCI(String left, String right) {
		return new Ilike(left, right);
	}

	/**
	 * Creates a new instance of the special case insensitive
	 * <code>LIKE</code> operator.
	 * 
	 * @param left Expression which lays at the left of the operator.
	 * @param right Expression which lays at the right of the operator.
	 * @return case insensitive like operator.
	 */
	public static DualOperator newLikeCI(ExpressionAPI left, ExpressionAPI right) {
		return new Ilike(left, right);
	}
}
