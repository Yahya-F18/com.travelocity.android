package com.expedia.bookings.androidcommon.trustwidget;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import tz2.InterfaceC74584p;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EFRServiceImpl_Factory implements InterfaceC86007c<EFRServiceImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<InterfaceC74584p> httpClientProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<TrustWidgetPayloadProvider> trustWidgetPayloadProvider;

    public EFRServiceImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<InterfaceC74584p> interfaceC83974a3, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a4, InterfaceC83974a<TrustWidgetPayloadProvider> interfaceC83974a5) {
        this.coroutineScopeProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.httpClientProvider = interfaceC83974a3;
        this.loggerProvider = interfaceC83974a4;
        this.trustWidgetPayloadProvider = interfaceC83974a5;
    }

    public static EFRServiceImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<InterfaceC74584p> interfaceC83974a3, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a4, InterfaceC83974a<TrustWidgetPayloadProvider> interfaceC83974a5) {
        return new EFRServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static EFRServiceImpl newInstance(InterfaceC84103o0 interfaceC84103o0, EndpointProviderInterface endpointProviderInterface, InterfaceC74584p interfaceC74584p, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, TrustWidgetPayloadProvider trustWidgetPayloadProvider) {
        return new EFRServiceImpl(interfaceC84103o0, endpointProviderInterface, interfaceC74584p, firebaseCrashlyticsLogger, trustWidgetPayloadProvider);
    }

    @Override // xt3.InterfaceC83974a
    public EFRServiceImpl get() {
        return newInstance(this.coroutineScopeProvider.get(), this.endpointProvider.get(), this.httpClientProvider.get(), this.loggerProvider.get(), this.trustWidgetPayloadProvider.get());
    }
}
