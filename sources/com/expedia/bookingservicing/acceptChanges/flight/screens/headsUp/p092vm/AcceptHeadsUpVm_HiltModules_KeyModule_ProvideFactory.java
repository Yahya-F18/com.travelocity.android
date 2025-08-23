package com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.p092vm;

import com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.p092vm.AcceptHeadsUpVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AcceptHeadsUpVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final AcceptHeadsUpVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new AcceptHeadsUpVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static AcceptHeadsUpVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return AcceptHeadsUpVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
