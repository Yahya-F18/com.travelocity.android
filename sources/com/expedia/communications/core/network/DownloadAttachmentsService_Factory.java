package com.expedia.communications.core.network;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.OkHttpClient;
import tz2.InterfaceC74589u;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DownloadAttachmentsService_Factory implements InterfaceC86007c<DownloadAttachmentsService> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<InterfaceC74589u> telemetryProvider;

    public DownloadAttachmentsService_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC74589u> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<OkHttpClient> interfaceC83974a4) {
        this.contextProvider = interfaceC83974a;
        this.telemetryProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
        this.okHttpClientProvider = interfaceC83974a4;
    }

    public static DownloadAttachmentsService_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC74589u> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<OkHttpClient> interfaceC83974a4) {
        return new DownloadAttachmentsService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DownloadAttachmentsService newInstance(Context context, InterfaceC74589u interfaceC74589u, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient) {
        return new DownloadAttachmentsService(context, interfaceC74589u, endpointProviderInterface, okHttpClient);
    }

    @Override // xt3.InterfaceC83974a
    public DownloadAttachmentsService get() {
        return newInstance(this.contextProvider.get(), this.telemetryProvider.get(), this.endpointProvider.get(), this.okHttpClientProvider.get());
    }
}
