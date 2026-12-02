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

package org.eclipse.edc.connector.controlplane.callback.dispatcher.http;

import org.eclipse.edc.connector.controlplane.services.spi.callback.CallbackEventRemoteMessage;
import org.eclipse.edc.connector.controlplane.transfer.spi.event.TransferProcessCompleted;
import org.eclipse.edc.json.JacksonTypeManager;
import org.eclipse.edc.spi.EdcException;
import org.eclipse.edc.spi.event.EventEnvelope;
import org.eclipse.edc.spi.security.Vault;
import org.eclipse.edc.spi.types.domain.callback.CallbackAddress;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.eclipse.edc.connector.controlplane.callback.dispatcher.http.GenericHttpRemoteDispatcherImpl.CALLBACK_EVENT_HTTP;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class CallbackEventRemoteMessageDispatcherTest {

    private final Vault vault = mock();
    private final CallbackEventRemoteMessageDispatcher dispatcher = new CallbackEventRemoteMessageDispatcher(new JacksonTypeManager().getMapper(), vault);

    @Test
    void buildRequest_shouldSetAuthHeader_whenAuthCodeIdIsUserSecret() {
        when(vault.resolveSecret("user-callback-secret")).thenReturn("secret-value");

        var request = dispatcher.buildRequest(message("user-callback-secret"));

        assertThat(request.header("X-Auth")).isEqualTo("secret-value");
    }

    @Test
    void buildRequest_shouldFail_whenAuthCodeIdIsNoUserSecret() {
        assertThatExceptionOfType(EdcException.class)
                .isThrownBy(() -> dispatcher.buildRequest(message("sts-client-secret")))
                .withMessageContaining("must reference a vault secret whose name starts with 'user-'");
        verifyNoInteractions(vault);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private CallbackEventRemoteMessage message(String authCodeId) {
        var callback = CallbackAddress.Builder.newInstance()
                .events(Set.of("test"))
                .uri("http://callback.example/hooks")
                .authKey("X-Auth")
                .authCodeId(authCodeId)
                .build();
        var event = TransferProcessCompleted.Builder.newInstance().transferProcessId("test").callbackAddresses(List.of(callback)).build();
        var envelope = EventEnvelope.Builder.newInstance().id("test").at(10).payload(event).build();
        return new CallbackEventRemoteMessage<>(callback, envelope, CALLBACK_EVENT_HTTP);
    }
}
