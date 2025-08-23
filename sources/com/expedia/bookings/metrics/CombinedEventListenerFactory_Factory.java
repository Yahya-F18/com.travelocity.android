package com.expedia.bookings.metrics;

import com.expedia.bookings.utils.networklogging.NetworkCallLoggingEventListenerFactory;
import sg0.C68665a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CombinedEventListenerFactory_Factory implements InterfaceC86007c<CombinedEventListenerFactory> {
    private final InterfaceC83974a<C68665a.a> datadogEventListenerFactoryProvider;
    private final InterfaceC83974a<NetworkCallLoggingEventListenerFactory> networkCallLoggingEventListenerFactoryProvider;

    public CombinedEventListenerFactory_Factory(InterfaceC83974a<NetworkCallLoggingEventListenerFactory> interfaceC83974a, InterfaceC83974a<C68665a.a> interfaceC83974a2) {
        this.networkCallLoggingEventListenerFactoryProvider = interfaceC83974a;
        this.datadogEventListenerFactoryProvider = interfaceC83974a2;
    }

    public static CombinedEventListenerFactory_Factory create(InterfaceC83974a<NetworkCallLoggingEventListenerFactory> interfaceC83974a, InterfaceC83974a<C68665a.a> interfaceC83974a2) {
        return new CombinedEventListenerFactory_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CombinedEventListenerFactory newInstance(NetworkCallLoggingEventListenerFactory networkCallLoggingEventListenerFactory, C68665a.a aVar) {
        return new CombinedEventListenerFactory(networkCallLoggingEventListenerFactory, aVar);
    }

    @Override // xt3.InterfaceC83974a
    public CombinedEventListenerFactory get() {
        return newInstance(this.networkCallLoggingEventListenerFactoryProvider.get(), this.datadogEventListenerFactoryProvider.get());
    }
}
