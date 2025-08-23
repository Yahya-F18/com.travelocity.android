package com.expedia.cars.search;

import com.expedia.cars.search.CarSearchResultsViewModelImpl_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C13942x8fc34fd3 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C13942x8fc34fd3 INSTANCE = new C13942x8fc34fd3();

        private InstanceHolder() {
        }
    }

    public static C13942x8fc34fd3 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CarSearchResultsViewModelImpl_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
