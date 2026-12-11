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
package org.byteliberi.easydriver.join;

import org.byteliberi.easydriver.impl.Relationship;

/**
 * An <code>InnerJoin</code> is a join where a row in the main
 * table is extracted only if there is a matching row in the
 * related table.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 */
public class InnerJoin<T> extends Join<T> {
	private final static String JOIN_TYPE = "\nINNER JOIN ";

	/**
	 * Creates a new instance of this class.
	 * @param relationship Relationship between the database tables.
	 */
	public InnerJoin(final Relationship<T> relationship) {
		super(relationship, JOIN_TYPE);
	}
}
