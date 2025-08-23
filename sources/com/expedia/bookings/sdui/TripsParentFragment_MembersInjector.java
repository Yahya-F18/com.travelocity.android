package com.expedia.bookings.sdui;

import androidx.view.C4095g1;
import com.expedia.trips.common.navigation.TripsNavGraphSetter;
import com.expedia.trips.common.navigation.TripsNavigator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsParentFragment_MembersInjector implements InterfaceC53110b<TripsParentFragment> {
    private final InterfaceC83974a<TripsNavGraphSetter> tripsNavGraphSetterProvider;
    private final InterfaceC83974a<TripsNavigator> tripsNavigatorProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsParentFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<TripsNavigator> interfaceC83974a2, InterfaceC83974a<TripsNavGraphSetter> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.tripsNavigatorProvider = interfaceC83974a2;
        this.tripsNavGraphSetterProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<TripsParentFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<TripsNavigator> interfaceC83974a2, InterfaceC83974a<TripsNavGraphSetter> interfaceC83974a3) {
        return new TripsParentFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectTripsNavGraphSetter(TripsParentFragment tripsParentFragment, TripsNavGraphSetter tripsNavGraphSetter) {
        tripsParentFragment.tripsNavGraphSetter = tripsNavGraphSetter;
    }

    public static void injectTripsNavigator(TripsParentFragment tripsParentFragment, TripsNavigator tripsNavigator) {
        tripsParentFragment.tripsNavigator = tripsNavigator;
    }

    public static void injectViewModelFactory(TripsParentFragment tripsParentFragment, C4095g1.c cVar) {
        tripsParentFragment.viewModelFactory = cVar;
    }

    public void injectMembers(TripsParentFragment tripsParentFragment) {
        injectViewModelFactory(tripsParentFragment, this.viewModelFactoryProvider.get());
        injectTripsNavigator(tripsParentFragment, this.tripsNavigatorProvider.get());
        injectTripsNavGraphSetter(tripsParentFragment, this.tripsNavGraphSetterProvider.get());
    }
}
