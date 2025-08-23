package com.expedia.cars.detail;

import com.expedia.cars.detail.CarDetailViewModelImpl_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDetailViewModelImpl_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final CarDetailViewModelImpl_HiltModules_KeyModule_ProvideFactory INSTANCE = new CarDetailViewModelImpl_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static CarDetailViewModelImpl_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CarDetailViewModelImpl_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
