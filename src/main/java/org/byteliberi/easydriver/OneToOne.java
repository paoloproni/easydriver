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

import java.util.ArrayList;
import java.util.List;

import org.byteliberi.easydriver.impl.RelatedFields;
import org.byteliberi.easydriver.impl.Relationship;

/**
 * This class is the relationship between a single record of
 * table A and only one record of table B.<P>
 * This kind of relation joins the primary keys. 
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 * 
 * @param F foreign key type
 */
public class OneToOne<F> implements Relationship<F> {	
	private List<RelatedFields<F>> relatedFields;
    private DBTable<F> relatedTable;
    private String alias;
    
    /**
     * This constructor supposes that the tables have a simple primary key
     * made by a single field.
     * @param mainTable Table in the FROM part of the select query
     * @param relatedTable Table in the JOIN part of the select query
     */	
	public OneToOne(final DBTable<F> mainTable, final DBTable<F> relatedTable) {
		this.relatedTable = relatedTable;
		final TableField<F> fieldA = mainTable.getPrimaryKey().getSingleField();
		final TableField<F> fieldB = relatedTable.getPrimaryKey().getSingleField();
		
		this.relatedFields = new ArrayList<RelatedFields<F>>();
		this.relatedFields.add(new RelatedFields<F>(fieldA, fieldB));
	}
		
	@Override
	public DBTable<F> getRelatedTable() {
		return this.relatedTable;
	}

	@Override
	public List<RelatedFields<F>> getRelationFields() {
		return this.relatedFields;
	}
	
    public String getAlias() {
    	return this.alias;
    }
    
    public void setAlias(String alias) {
    	this.alias = alias;
    }
}
