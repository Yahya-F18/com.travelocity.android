package com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm;

import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm.CancelHeadsUpVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CancelHeadsUpVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final CancelHeadsUpVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new CancelHeadsUpVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static CancelHeadsUpVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CancelHeadsUpVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
