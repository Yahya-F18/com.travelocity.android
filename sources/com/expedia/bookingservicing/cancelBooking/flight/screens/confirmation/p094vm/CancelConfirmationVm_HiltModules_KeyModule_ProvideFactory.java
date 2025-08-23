package com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.p094vm;

import com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.p094vm.CancelConfirmationVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CancelConfirmationVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final CancelConfirmationVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new CancelConfirmationVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static CancelConfirmationVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CancelConfirmationVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
