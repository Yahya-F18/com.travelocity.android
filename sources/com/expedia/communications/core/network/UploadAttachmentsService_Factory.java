package com.expedia.communications.core.network;

import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.OkHttpClient;
import tz2.InterfaceC74589u;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UploadAttachmentsService_Factory implements InterfaceC86007c<UploadAttachmentsService> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<InterfaceC74589u> telemetryProvider;

    public UploadAttachmentsService_Factory(InterfaceC83974a<InterfaceC74589u> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3) {
        this.telemetryProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.okHttpClientProvider = interfaceC83974a3;
    }

    public static UploadAttachmentsService_Factory create(InterfaceC83974a<InterfaceC74589u> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3) {
        return new UploadAttachmentsService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UploadAttachmentsService newInstance(InterfaceC74589u interfaceC74589u, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient) {
        return new UploadAttachmentsService(interfaceC74589u, endpointProviderInterface, okHttpClient);
    }

    @Override // xt3.InterfaceC83974a
    public UploadAttachmentsService get() {
        return newInstance(this.telemetryProvider.get(), this.endpointProvider.get(), this.okHttpClientProvider.get());
    }
}
