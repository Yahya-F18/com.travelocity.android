package com.expedia.trips.provider;

import com.expedia.trips.provider.TripsTemplateProviderViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.provider.TripsTemplateProviderViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C18092x34a50272 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.trips.provider.TripsTemplateProviderViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C18092x34a50272 INSTANCE = new C18092x34a50272();

        private InstanceHolder() {
        }
    }

    public static C18092x34a50272 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripsTemplateProviderViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
