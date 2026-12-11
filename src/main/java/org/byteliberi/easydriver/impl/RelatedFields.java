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

/**
 * This class contains the field that take
 * part of a relationship between two tables.
 *  
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 *
 * @param <T> Class of the fields
 */
public class RelatedFields<T> {
	/**
	 * Field in the main table
	 */
	private TableField<T> field;

	/**
	 * Field in the related table
	 */
	private TableField<T> relatedField;

	/**
	 * Creates a new instance of this class.
	 * @param mainField Field in the main table.
	 * @param relatedField Field in the related table.
	 */
	public RelatedFields(final TableField<T> mainField, final TableField<T> relatedField) {
		this.field = mainField;
		this.relatedField = relatedField;
	}

	/**
	 * Getter of the main field.
	 * @return main field.
	 */
	public final TableField<T> getField() {
		return field;
	}

	/**
	 * Setter of the main field.
	 * @param field main field.
	 */
	public final void setField(final TableField<T> field) {
		this.field = field;
	}

	/**
	 * Getter of the related field.
	 * @return Related field.
	 */
	public final TableField<T> getRelatedField() {
		return relatedField;
	}

	/**
	 * Setter of the related field.
	 * @param relatedField Related field
	 */
	public final void setRelatedField(final TableField<T> relatedField) {
		this.relatedField = relatedField;
	}
}
