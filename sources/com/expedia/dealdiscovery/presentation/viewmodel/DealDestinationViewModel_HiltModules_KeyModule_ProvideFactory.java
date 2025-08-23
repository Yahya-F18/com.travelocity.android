package com.expedia.dealdiscovery.presentation.viewmodel;

import com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealDestinationViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final DealDestinationViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new DealDestinationViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static DealDestinationViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return DealDestinationViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
