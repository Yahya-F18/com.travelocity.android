package com.expedia.insurtech.presentation;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.insurtech.utils.InsurtechNavigator;
import mr3.InterfaceC53110b;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class InsurtechPostPurchaseActivity_MembersInjector implements InterfaceC53110b<InsurtechPostPurchaseActivity> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<InsurtechNavigator> insurtechNavigatorProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;

    public InsurtechPostPurchaseActivity_MembersInjector(InterfaceC83974a<InsurtechNavigator> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<InterfaceC77835d> interfaceC83974a3) {
        this.insurtechNavigatorProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
        this.signalProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<InsurtechPostPurchaseActivity> create(InterfaceC83974a<InsurtechNavigator> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<InterfaceC77835d> interfaceC83974a3) {
        return new InsurtechPostPurchaseActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectEndPointProvider(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, EndpointProviderInterface endpointProviderInterface) {
        insurtechPostPurchaseActivity.endPointProvider = endpointProviderInterface;
    }

    public static void injectInsurtechNavigator(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, InsurtechNavigator insurtechNavigator) {
        insurtechPostPurchaseActivity.insurtechNavigator = insurtechNavigator;
    }

    public static void injectSignalProvider(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, InterfaceC77835d interfaceC77835d) {
        insurtechPostPurchaseActivity.signalProvider = interfaceC77835d;
    }

    public void injectMembers(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity) {
        injectInsurtechNavigator(insurtechPostPurchaseActivity, this.insurtechNavigatorProvider.get());
        injectEndPointProvider(insurtechPostPurchaseActivity, this.endPointProvider.get());
        injectSignalProvider(insurtechPostPurchaseActivity, this.signalProvider.get());
    }
}
