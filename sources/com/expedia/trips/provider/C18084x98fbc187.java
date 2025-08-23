package com.expedia.trips.provider;

import com.expedia.trips.provider.TripsTemplateLoadingStateProviderViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.provider.TripsTemplateLoadingStateProviderViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C18084x98fbc187 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.trips.provider.TripsTemplateLoadingStateProviderViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C18084x98fbc187 INSTANCE = new C18084x98fbc187();

        private InstanceHolder() {
        }
    }

    public static C18084x98fbc187 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripsTemplateLoadingStateProviderViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
