package com.expedia.cars.dropoff;

import com.expedia.cars.dropoff.DropOffSelectionViewModelImpl_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C13815x6f6b1b05 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C13815x6f6b1b05 INSTANCE = new C13815x6f6b1b05();

        private InstanceHolder() {
        }
    }

    public static C13815x6f6b1b05 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return DropOffSelectionViewModelImpl_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
