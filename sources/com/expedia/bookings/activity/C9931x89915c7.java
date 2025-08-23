package com.expedia.bookings.activity;

import com.expedia.bookings.activity.TravelerChatActivityViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.activity.TravelerChatActivityViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes3.dex */
public final class C9931x89915c7 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.bookings.activity.TravelerChatActivityViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C9931x89915c7 INSTANCE = new C9931x89915c7();

        private InstanceHolder() {
        }
    }

    public static C9931x89915c7 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TravelerChatActivityViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
