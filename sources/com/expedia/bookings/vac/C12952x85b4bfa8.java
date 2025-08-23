package com.expedia.bookings.vac;

import com.expedia.bookings.vac.TripCollaborationActivityViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.vac.TripCollaborationActivityViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C12952x85b4bfa8 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.bookings.vac.TripCollaborationActivityViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C12952x85b4bfa8 INSTANCE = new C12952x85b4bfa8();

        private InstanceHolder() {
        }
    }

    public static C12952x85b4bfa8 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripCollaborationActivityViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
