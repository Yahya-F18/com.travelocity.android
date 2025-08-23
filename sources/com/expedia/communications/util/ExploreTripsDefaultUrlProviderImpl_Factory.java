package com.expedia.communications.util;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ExploreTripsDefaultUrlProviderImpl_Factory implements InterfaceC86007c<ExploreTripsDefaultUrlProviderImpl> {
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public ExploreTripsDefaultUrlProviderImpl_Factory(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        this.egWebViewLauncherProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
    }

    public static ExploreTripsDefaultUrlProviderImpl_Factory create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        return new ExploreTripsDefaultUrlProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ExploreTripsDefaultUrlProviderImpl newInstance(EGWebViewLauncher eGWebViewLauncher, EndpointProviderInterface endpointProviderInterface) {
        return new ExploreTripsDefaultUrlProviderImpl(eGWebViewLauncher, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public ExploreTripsDefaultUrlProviderImpl get() {
        return newInstance(this.egWebViewLauncherProvider.get(), this.endpointProvider.get());
    }
}
