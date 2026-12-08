/**
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     Data In Motion - initial API and implementation
 */
package org.eclipse.fennec.ogc.features.api.conformance;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;

class ConformanceClassesTest {

	@Test
	void coreClassesAreThePartOneRequirements() {
		assertThat(ConformanceClasses.CORE_CLASSES).containsExactly(ConformanceClasses.CORE,
				ConformanceClasses.GEOJSON, ConformanceClasses.HTML, ConformanceClasses.OAS30);
		assertThat(ConformanceClasses.CORE).isEqualTo("http://www.opengis.net/spec/ogcapi-features-1/1.0/conf/core");
		assertThat(ConformanceClasses.FEATURES_PART_1_STANDARD)
				.isEqualTo("http://www.opengis.net/doc/IS/ogcapi-features-1/1.0");
	}

	@Test
	void standardOfAConformanceClassIsTheDocumentIri() {
		assertThat(ConformanceClasses.standardOf(ConformanceClasses.CORE))
				.contains(ConformanceClasses.FEATURES_PART_1_STANDARD);
		assertThat(ConformanceClasses.standardOf(ConformanceClasses.FILTER))
				.contains(ConformanceClasses.FEATURES_PART_3_STANDARD);
		assertThat(ConformanceClasses.standardOf("http://www.opengis.net/spec/cql2/1.0/conf/cql2-text"))
				.contains(ConformanceClasses.CQL2_STANDARD);
	}

	@Test
	void anIriOfAnotherShapeHasNoStandard() {
		assertThat(ConformanceClasses.standardOf(null)).isEmpty();
		assertThat(ConformanceClasses.standardOf("http://example.org/conf/core")).isEmpty();
		// no version segment in front of /conf/
		assertThat(ConformanceClasses.standardOf("http://www.opengis.net/spec/cql2/conf/cql2-text")).isEmpty();
		assertThat(ConformanceClasses.standardOf("http://www.opengis.net/spec/cql2/1.0")).isEmpty();
	}

	@Test
	void standardsOfNamesEachStandardOnceInOrder() {
		List<String> classes = List.of(ConformanceClasses.CORE, ConformanceClasses.GEOJSON,
				ConformanceClasses.QUERYABLES, "http://www.opengis.net/spec/cql2/1.0/conf/cql2-text",
				"http://www.opengis.net/spec/cql2/1.0/conf/cql2-json", "urn:example:homegrown");
		assertThat(ConformanceClasses.standardsOf(classes)).containsExactly(
				ConformanceClasses.FEATURES_PART_1_STANDARD, ConformanceClasses.FEATURES_PART_3_STANDARD,
				ConformanceClasses.CQL2_STANDARD);
	}

	@Test
	void aDeclarationDerivesItsStandardsFromItsClasses() {
		ConformanceDeclaration declaration = () -> List.of(ConformanceClasses.CORE, ConformanceClasses.FILTER);
		assertThat(declaration.standards()).containsExactly(ConformanceClasses.FEATURES_PART_1_STANDARD,
				ConformanceClasses.FEATURES_PART_3_STANDARD);
	}
}
