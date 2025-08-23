package com.expedia.bookingservicing.search.reshop.p103vm;

import com.expedia.bookingservicing.search.reshop.p103vm.FlightSearchListingsVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchListingsVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final FlightSearchListingsVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new FlightSearchListingsVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static FlightSearchListingsVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return FlightSearchListingsVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
