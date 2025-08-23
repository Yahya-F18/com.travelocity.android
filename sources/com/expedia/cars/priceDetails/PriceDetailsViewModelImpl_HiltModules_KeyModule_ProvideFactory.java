package com.expedia.cars.priceDetails;

import com.expedia.cars.priceDetails.PriceDetailsViewModelImpl_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceDetailsViewModelImpl_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final PriceDetailsViewModelImpl_HiltModules_KeyModule_ProvideFactory INSTANCE = new PriceDetailsViewModelImpl_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static PriceDetailsViewModelImpl_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return PriceDetailsViewModelImpl_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
