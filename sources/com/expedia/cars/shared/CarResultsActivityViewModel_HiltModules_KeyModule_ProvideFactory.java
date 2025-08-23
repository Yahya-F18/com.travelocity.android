package com.expedia.cars.shared;

import com.expedia.cars.shared.CarResultsActivityViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarResultsActivityViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final CarResultsActivityViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new CarResultsActivityViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static CarResultsActivityViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CarResultsActivityViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
