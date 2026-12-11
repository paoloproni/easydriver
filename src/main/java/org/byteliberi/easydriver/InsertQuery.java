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
package org.byteliberi.easydriver;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.byteliberi.easydriver.impl.ExecutableQuery;

/**
 * This class contains a query which inserts a record in a table.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class InsertQuery extends ExecutableQuery {
        private final static Level LOG_LEVEL = Level.FINE;
	private final static String INSERT = "INSERT INTO ";
	private final static String VALUES = " VALUES ";
	
	/**
	 * Fields which appears in the select part of the query
	 */
	protected TableField<?>[] fields = null;	
	
	/**
	 * Creates a new instance of this class 
	 * 
	 * @param selectFields Fields which appears in the select part of the query
	 * @param table This is the table where the newly created records are going
	 * to be inserted.
	 */
	public InsertQuery(final TableField<?>[] selectFields, final DBTable<?> table) {
		this.table = table;
		this.fields = selectFields;
	}
	
	@Override
	protected String createQueryString() {
		final StringBuilder sbQuery = new StringBuilder(100);
		sbQuery.append(INSERT).append(this.table.getCompleteName()).append(" (");
		for (TableField<?> tableField : fields)
			sbQuery.append(tableField.getName()).append(',');

		sbQuery.deleteCharAt(sbQuery.length() - 1);
		sbQuery.append(')').append(VALUES).append('(');
		final int fieldLen = this.fields.length;
		for (int i = 0; i < fieldLen; i++)			
			sbQuery.append("?,");
		sbQuery.deleteCharAt(sbQuery.length() - 1);
		sbQuery.append(')');
		
		final String query = sbQuery.toString();
		final Logger logger = Logger.getLogger(InsertQuery.class.getName());
		logger.log(LOG_LEVEL, query);
		return query;
	}
}
