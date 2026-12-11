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
import org.byteliberi.easydriver.impl.FilteredQuery;
import org.byteliberi.easydriver.impl.FilteredQueryAPI;

/**
 * This class contains a query which deletes one or more records.
 *  
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class DeleteQuery extends ExecutableQuery implements FilteredQueryAPI {
	private final static Level LOG_LEVEL = Level.FINE;
	private final static String DELETE_FROM = "DELETE FROM ";
	
	/**
	 * This is used just to reuse the code among the query which can
	 * contain the where clause
	 */
	private FilteredQuery filteredQuery = null;
	
	/**
	 * Creates a new query for the passed table
	 * @param table Table where we can delete the records
	 */
	public DeleteQuery(final DBTable<?> table) {
		this.table = table;		
	}
	
	/**
	 * Creates the query string
	 */
	@Override
	protected String createQueryString() {
		final StringBuilder sbQuery = new StringBuilder(100);
		sbQuery.append(DELETE_FROM).append(this.table.getCompleteName());
		final ExpressionAPI[] whereClause = getFilteredQuery().getExpression();
		
		if (whereClause != null) {
			sbQuery.append(WHERE);
			for (ExpressionAPI expr : whereClause)
				sbQuery.append(expr.createString());
		}
		
		final String query = sbQuery.toString();
		final Logger logger = Logger.getLogger(InsertQuery.class.getName());
		logger.log(LOG_LEVEL, query);
		return query;
	}
	
	/**
	 * Getter of the query part which contains the where clause
	 * @return <code>Where</code> component
	 */
	private synchronized FilteredQuery getFilteredQuery() {
		// lazy constructor
		if (this.filteredQuery == null)
			this.filteredQuery = new FilteredQuery();
		return this.filteredQuery;
	}

	@Override
	public void setWhere(TableField<?> field) {
		getFilteredQuery().setWhere(field);
	}

	@Override
	public void setWhere(ExpressionAPI exp) {
		getFilteredQuery().setWhere(exp);
	}

	@Override
	public void setWhere(ExpressionAPI[] exp) {
		getFilteredQuery().setWhere(exp);
	}	
}
