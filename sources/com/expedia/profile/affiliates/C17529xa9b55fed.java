package com.expedia.profile.affiliates;

import com.expedia.profile.affiliates.AffiliateAccountDashboardViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.profile.affiliates.AffiliateAccountDashboardViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C17529xa9b55fed implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.profile.affiliates.AffiliateAccountDashboardViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17529xa9b55fed INSTANCE = new C17529xa9b55fed();

        private InstanceHolder() {
        }
    }

    public static C17529xa9b55fed create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return AffiliateAccountDashboardViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
