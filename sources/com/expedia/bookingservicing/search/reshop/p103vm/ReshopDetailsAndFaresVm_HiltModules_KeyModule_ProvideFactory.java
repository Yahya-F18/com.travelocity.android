package com.expedia.bookingservicing.search.reshop.p103vm;

import com.expedia.bookingservicing.search.reshop.p103vm.ReshopDetailsAndFaresVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReshopDetailsAndFaresVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ReshopDetailsAndFaresVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new ReshopDetailsAndFaresVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ReshopDetailsAndFaresVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ReshopDetailsAndFaresVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
