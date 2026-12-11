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

import org.byteliberi.easydriver.expressions.Equals;
import org.byteliberi.easydriver.impl.ExecutableQuery;
import org.byteliberi.easydriver.impl.FilteredQuery;
import org.byteliberi.easydriver.impl.FilteredQueryAPI;

/**
 * This query modifies the values of the fields of a table in the database.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 */
public class UpdateQuery extends ExecutableQuery implements FilteredQueryAPI {
	private final static String UPDATE = "UPDATE ";
	private final static String SET = " SET ";
	private final static Level LOG_LEVEL = Level.FINE;	
		
	protected ExpressionAPI[] expressions = null;
	
	/**
	 * This class contains some reusable code for the queries that have
	 * a <code>WHERE</code> clause.
	 */
	private FilteredQuery filteredQuery = null;
	
	/**
	 * Creates a new instance of this class.
	 * @param updateFields Fields of the passed table, where the values are updated by this query.
	 * @param table 
	 */
	public UpdateQuery(final TableField<?>[] updateFields, final DBTable<?> table) {
		this.table = table;
		
		final int fieldLen = updateFields.length;
		this.expressions = new ExpressionAPI[fieldLen];
		for (int i = 0; i < fieldLen; i++)
			this.expressions[i] = new Equals( updateFields[i], false );		
	}
	
	public UpdateQuery(final ExpressionAPI[] expressions, final DBTable<?> table) {
		this.expressions = expressions;
		this.table = table;
	}
	
	@Override
	protected String createQueryString() {
		final StringBuilder sbQuery = new StringBuilder(100);
		sbQuery.append(UPDATE).append(this.table.getCompleteName()).append(SET);
		for (ExpressionAPI expression : this.expressions)
			sbQuery.append(expression.createString()).append(',');
						
		sbQuery.deleteCharAt(sbQuery.length() - 1);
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
	 * This method get the where part manager of the query.
	 * @return This class contains some reusable code for the queries that have
	 * a <code>WHERE</code> clause.
	 */
	private FilteredQuery getFilteredQuery() {
		// Lazy constructor		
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
