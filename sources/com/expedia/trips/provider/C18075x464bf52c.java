package com.expedia.trips.provider;

import com.expedia.trips.provider.TripsBuildConfigProviderViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.provider.TripsBuildConfigProviderViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C18075x464bf52c implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.trips.provider.TripsBuildConfigProviderViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C18075x464bf52c INSTANCE = new C18075x464bf52c();

        private InstanceHolder() {
        }
    }

    public static C18075x464bf52c create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripsBuildConfigProviderViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
