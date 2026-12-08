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

import java.lang.System.Logger.Level;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * The conformance class IRIs of OGC API - Features that the server implements itself, the
 * IRIs of the standard documents behind them, and the mapping from one to the other.
 * <p>
 * The two kinds of IRI are not interchangeable. A conformance class names one requirements
 * class an implementation satisfies, which is what {@code /conformance} lists; the IRI of
 * the standard document names the specification as a whole, which is what a catalogue
 * entry carries as {@code dct:conformsTo}. {@link #standardOf(String)} turns the first into
 * the second.
 * <p>
 * The constants here are the classes the runtime contributes on its own. What a configured
 * root actually serves grows with what is installed, so read it from the
 * {@link ConformanceDeclaration} of that root rather than assuming these.
 */
public final class ConformanceClasses {

	private static final System.Logger LOGGER = System.getLogger(ConformanceClasses.class.getName());

	private static final String SPEC = "http://www.opengis.net/spec/";
	private static final String DOCUMENT = "http://www.opengis.net/doc/IS/";
	private static final String CONF = "/conf/";

	/** OGC API - Features Part 1: Core, the requirements every root satisfies */
	public static final String CORE = SPEC + "ogcapi-features-1/1.0/conf/core";

	/** features and feature collections as GeoJSON */
	public static final String GEOJSON = SPEC + "ogcapi-features-1/1.0/conf/geojson";

	/** features and feature collections as HTML */
	public static final String HTML = SPEC + "ogcapi-features-1/1.0/conf/html";

	/** the API definition as OpenAPI 3.0 */
	public static final String OAS30 = SPEC + "ogcapi-features-1/1.0/conf/oas30";

	/** the Part 1 classes of every root, in the order {@code /conformance} lists them */
	public static final List<String> CORE_CLASSES = List.of(CORE, GEOJSON, HTML, OAS30);

	/** OGC API - Features Part 3: Filtering, the queryables resource of a collection */
	public static final String QUERYABLES = SPEC + "ogcapi-features-3/1.0/conf/queryables";

	/** a queryable of a collection usable as a query parameter of its own */
	public static final String QUERYABLES_QUERY_PARAMETERS = SPEC
			+ "ogcapi-features-3/1.0/conf/queryables-query-parameters";

	/** the {@code filter} and {@code filter-lang} parameters */
	public static final String FILTER = SPEC + "ogcapi-features-3/1.0/conf/filter";

	/** the {@code filter} parameter on the items of a collection */
	public static final String FEATURES_FILTER = SPEC + "ogcapi-features-3/1.0/conf/features-filter";

	/** the Part 3 classes, served while at least one {@link FilterLanguage} is registered */
	public static final List<String> FILTER_CLASSES = List.of(QUERYABLES, QUERYABLES_QUERY_PARAMETERS, FILTER,
			FEATURES_FILTER);

	/** the document IRI of OGC API - Features Part 1: Core */
	public static final String FEATURES_PART_1_STANDARD = DOCUMENT + "ogcapi-features-1/1.0";

	/** the document IRI of OGC API - Features Part 3: Filtering */
	public static final String FEATURES_PART_3_STANDARD = DOCUMENT + "ogcapi-features-3/1.0";

	/** the document IRI of Common Query Language (CQL2), the standard of the filter languages */
	public static final String CQL2_STANDARD = DOCUMENT + "cql2/1.0";

	private ConformanceClasses() {
	}

	/**
	 * The standard a conformance class belongs to, derived from the IRI: an OGC conformance
	 * class {@code http://www.opengis.net/spec/<standard>/<version>/conf/<class>} is part of
	 * the standard document {@code http://www.opengis.net/doc/IS/<standard>/<version>}.
	 *
	 * @param conformanceClass a conformance class IRI, may be {@code null}
	 * @return the IRI of the standard document, empty for an IRI of another shape
	 */
	public static Optional<String> standardOf(String conformanceClass) {
		if (conformanceClass == null || !conformanceClass.startsWith(SPEC)) {
			return Optional.empty();
		}
		String name = conformanceClass.substring(SPEC.length());
		int conf = name.indexOf(CONF);
		// the standard and its version, both required: ogcapi-features-1/1.0
		if (conf < 1 || name.lastIndexOf('/', conf - 1) < 1) {
			return Optional.empty();
		}
		return Optional.of(DOCUMENT + name.substring(0, conf));
	}

	/**
	 * The standards behind conformance classes, each once, in the order the classes name
	 * them. A class of another shape than {@link #standardOf(String)} expects names no
	 * standard document, so it is left out and logged at {@code DEBUG}: the result goes into
	 * a published catalogue, where an IRI that is not one would be worse than a gap.
	 *
	 * @param conformanceClasses the conformance class IRIs
	 * @return the IRIs of the standard documents
	 */
	public static List<String> standardsOf(Collection<String> conformanceClasses) {
		Set<String> standards = new LinkedHashSet<>();
		for (String conformanceClass : conformanceClasses) {
			Optional<String> standard = standardOf(conformanceClass);
			if (standard.isEmpty()) {
				LOGGER.log(Level.DEBUG, "Conformance class {0} names no OGC standard document, "
						+ "so no standard of it is reported", conformanceClass);
			} else {
				standards.add(standard.get());
			}
		}
		return List.copyOf(standards);
	}
}
