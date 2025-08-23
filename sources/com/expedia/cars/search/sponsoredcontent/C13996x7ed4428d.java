package com.expedia.cars.search.sponsoredcontent;

import com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C13996x7ed4428d implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.cars.search.sponsoredcontent.CarSponsoredContentViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C13996x7ed4428d INSTANCE = new C13996x7ed4428d();

        private InstanceHolder() {
        }
    }

    public static C13996x7ed4428d create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CarSponsoredContentViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
