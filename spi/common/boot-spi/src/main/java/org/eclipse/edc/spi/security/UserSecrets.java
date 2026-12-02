/*
 *  Copyright (c) 2026 sovity GmbH
 *
 *  This program and the accompanying materials are made available under the
 *  terms of the Apache License, Version 2.0 which is available at
 *  https://www.apache.org/licenses/LICENSE-2.0
 *
 *  SPDX-License-Identifier: Apache-2.0
 *
 *  Contributors:
 *       sovity GmbH - initial API and implementation
 *
 */

package org.eclipse.edc.spi.security;

import org.eclipse.edc.spi.result.Result;
import org.jetbrains.annotations.Nullable;

/**
 * Vault entries that a Management API user may reference, e.g. as callback {@code authCodeId} or data address
 * {@code secretName}. The value of a referenced entry is sent to an address that user chooses, so referencing any
 * other entry would expose the connector's own secrets.
 */
public final class UserSecrets {

    public static final String PREFIX = "user-";

    private UserSecrets() {
    }

    public static boolean isUserSecret(@Nullable String name) {
        return name != null && name.startsWith(PREFIX);
    }

    /**
     * Fails if {@code name} is set but not a user secret.
     *
     * @param property the property that holds the name, used in the failure message
     * @param name     the vault entry name, may be null
     * @return success if the name is null or starts with {@link #PREFIX}
     */
    public static Result<Void> validateReference(String property, @Nullable String name) {
        if (name == null || isUserSecret(name)) {
            return Result.success();
        }
        return Result.failure("'%s' must reference a vault secret whose name starts with '%s', but was '%s'".formatted(property, PREFIX, name));
    }
}
