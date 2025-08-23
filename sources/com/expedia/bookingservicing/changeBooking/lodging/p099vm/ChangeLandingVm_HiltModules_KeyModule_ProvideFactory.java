package com.expedia.bookingservicing.changeBooking.lodging.p099vm;

import com.expedia.bookingservicing.changeBooking.lodging.p099vm.ChangeLandingVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChangeLandingVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ChangeLandingVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new ChangeLandingVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ChangeLandingVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ChangeLandingVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
