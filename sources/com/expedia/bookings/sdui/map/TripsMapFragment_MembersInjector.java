package com.expedia.bookings.sdui.map;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.map.MapStyleProvider;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsMapFragment_MembersInjector implements InterfaceC53110b<TripsMapFragment> {
    private final InterfaceC83974a<MapStyleProvider> mapStyleProvider;
    private final InterfaceC83974a<TripsMapRouter> routerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsMapFragment_MembersInjector(InterfaceC83974a<TripsMapRouter> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<MapStyleProvider> interfaceC83974a3) {
        this.routerProvider = interfaceC83974a;
        this.viewModelFactoryProvider = interfaceC83974a2;
        this.mapStyleProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<TripsMapFragment> create(InterfaceC83974a<TripsMapRouter> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<MapStyleProvider> interfaceC83974a3) {
        return new TripsMapFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectMapStyleProvider(TripsMapFragment tripsMapFragment, MapStyleProvider mapStyleProvider) {
        tripsMapFragment.mapStyleProvider = mapStyleProvider;
    }

    public static void injectRouter(TripsMapFragment tripsMapFragment, TripsMapRouter tripsMapRouter) {
        tripsMapFragment.router = tripsMapRouter;
    }

    public static void injectViewModelFactory(TripsMapFragment tripsMapFragment, C4095g1.c cVar) {
        tripsMapFragment.viewModelFactory = cVar;
    }

    public void injectMembers(TripsMapFragment tripsMapFragment) {
        injectRouter(tripsMapFragment, this.routerProvider.get());
        injectViewModelFactory(tripsMapFragment, this.viewModelFactoryProvider.get());
        injectMapStyleProvider(tripsMapFragment, this.mapStyleProvider.get());
    }
}
