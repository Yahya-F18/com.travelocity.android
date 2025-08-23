package com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.p091vm;

import com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.p091vm.AcceptConfirmationVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AcceptConfirmationVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final AcceptConfirmationVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new AcceptConfirmationVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static AcceptConfirmationVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return AcceptConfirmationVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
