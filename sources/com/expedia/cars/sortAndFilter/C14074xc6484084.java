package com.expedia.cars.sortAndFilter;

import com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C14074xc6484084 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C14074xc6484084 INSTANCE = new C14074xc6484084();

        private InstanceHolder() {
        }
    }

    public static C14074xc6484084 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CarsSortAndFilterSharedUIViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
