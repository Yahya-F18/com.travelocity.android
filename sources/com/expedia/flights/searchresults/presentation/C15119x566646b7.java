package com.expedia.flights.searchresults.presentation;

import com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C15119x566646b7 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C15119x566646b7 INSTANCE = new C15119x566646b7();

        private InstanceHolder() {
        }
    }

    public static C15119x566646b7 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return FlightSearchResultsViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
