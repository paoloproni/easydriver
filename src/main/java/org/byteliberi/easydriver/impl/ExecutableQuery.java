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

import java.sql.SQLException;

/**
 * This is the super class of the queries that can update, insert or delete data.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 */
public abstract class ExecutableQuery extends Query {

	/**
	 * This method executes the update, insert or delete.
	 * @return Number of rows affected by the execution of this query.
	 * @throws SQLException A problem occurred in the query or in the database.
	 */
	public int execute() throws SQLException {
		return pstm.executeUpdate();
	}

}
