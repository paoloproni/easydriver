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

import org.byteliberi.easydriver.DBTable;
import org.byteliberi.easydriver.TableField;
import org.byteliberi.easydriver.impl.RelatedFields;
import org.byteliberi.easydriver.impl.Relationship;

/**
 * A <code>Join</code> is a command which relates two table, based on
 * the equality of one or more fields.
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 * 
 * @param T join type
 */
public class Join<T> {
	/**
	 * Specific join clause, such as Left join or Right join etc...
	 */
	private String joinType="";

	/**
	 * Database relationships between the database tables.
	 */
	private Relationship<T> relationship;

	protected final static String ON = " ON (";
	protected final static String AND = " AND ";

	/**
	 * Creates a new instance of this class.
	 * @param relationship Relationship between the database tables.
	 * @param joinType Specific join clause, such as Left join or Right join etc...
	 */
	public Join(final Relationship<T> relationship, final String joinType) {
		this.relationship = relationship;
		this.joinType = joinType;
	}

	/**
	 * Create a String which will be inserted in the query in the <code>FROM</code> clause
	 * after the table name.
	 * 
	 * @return Join section of the query for the included relationship.
	 */
	public String createQueryPart() {
		final StringBuilder sbQuery = new StringBuilder(100);
		final DBTable<T> refTable = this.relationship.getRelatedTable();
		sbQuery.append(joinType).append(refTable.getCompleteName());
		final String alias = this.relationship.getAlias();
		final boolean hasAlias = ((alias != null) && (alias.length() > 0)); 
		if (hasAlias)
			sbQuery.append(' ').append(alias);
		
		sbQuery.append(ON);			
		
		for (RelatedFields<?> relatedFields : relationship.getRelationFields()) {
			final TableField<?> localField = relatedFields.getField();
			final TableField<?> refField = relatedFields.getRelatedField();
			sbQuery.append(localField.getCompleteName()).append('=');
			if (hasAlias)
				sbQuery.append(alias).append('.').append(refField.getName());
			else
				sbQuery.append(refField.getCompleteName());				
			
			sbQuery.append(AND);
		}
		final int sbLen = sbQuery.length();
		sbQuery.delete(sbLen - AND.length(), sbLen);
		sbQuery.append(") ");
		return sbQuery.toString();
	}
}