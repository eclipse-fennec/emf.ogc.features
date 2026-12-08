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

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;

/**
 * What one configured OGC API - Features root conforms to, answered in the framework
 * instead of over HTTP.
 * <p>
 * The answer is not a constant: it starts from {@link ConformanceClasses#CORE_CLASSES} and
 * grows with what is installed beside the root, the filter languages above all, so a
 * consumer that publishes the root in a catalogue reads it here rather than assuming it.
 * The same list is served at the root's {@code /conformance}.
 * <p>
 * The server registers one service per configuration, together with the {@code Servlet} of
 * that root and carrying the same service properties: a consumer selects the root it means
 * by what that configuration set, e.g.
 * {@code (osgi.http.whiteboard.servlet.name=fennec-ogc-features)}, a {@code service.pid}
 * filter, or {@code (baseUrl=https://example.org/ogc)}.
 */
@ProviderType
public interface ConformanceDeclaration {

	/**
	 * @return the conformance class IRIs this root implements, as {@code /conformance} lists them
	 */
	List<String> conformanceClasses();

	/**
	 * The standards behind {@link #conformanceClasses()}, each once: the IRIs a catalogue
	 * entry for this root carries as {@code dct:conformsTo}.
	 *
	 * @return the IRIs of the standard documents
	 */
	default List<String> standards() {
		return ConformanceClasses.standardsOf(conformanceClasses());
	}
}
