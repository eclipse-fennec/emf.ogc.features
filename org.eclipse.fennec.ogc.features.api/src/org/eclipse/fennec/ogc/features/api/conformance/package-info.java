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
/**
 * What an OGC API - Features root conforms to, for a consumer that only asks that: the
 * conformance class IRIs, the IRIs of the standards behind them, and the service a
 * configured root answers with.
 * <p>
 * The package is kept apart from {@code org.eclipse.fennec.ogc.features.api} on purpose.
 * It uses nothing but {@code java.util}, so it exports without a {@code uses:} constraint
 * and a consumer importing it takes on neither EMF nor the CQL2 model nor the provider
 * side of the feature SPI.
 */
@org.osgi.annotation.bundle.Export
@org.osgi.annotation.versioning.Version("0.1.0")
package org.eclipse.fennec.ogc.features.api.conformance;
