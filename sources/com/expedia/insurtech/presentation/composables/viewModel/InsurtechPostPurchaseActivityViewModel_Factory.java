package com.expedia.insurtech.presentation.composables.viewModel;

import com.expedia.bookings.server.EndpointProviderInterface;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InsurtechPostPurchaseActivityViewModel_Factory implements InterfaceC86007c<InsurtechPostPurchaseActivityViewModel> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public InsurtechPostPurchaseActivityViewModel_Factory(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        this.rumTrackerProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
    }

    public static InsurtechPostPurchaseActivityViewModel_Factory create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        return new InsurtechPostPurchaseActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static InsurtechPostPurchaseActivityViewModel newInstance(InterfaceC72640c0 interfaceC72640c0, EndpointProviderInterface endpointProviderInterface) {
        return new InsurtechPostPurchaseActivityViewModel(interfaceC72640c0, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public InsurtechPostPurchaseActivityViewModel get() {
        return newInstance(this.rumTrackerProvider.get(), this.endPointProvider.get());
    }
}
