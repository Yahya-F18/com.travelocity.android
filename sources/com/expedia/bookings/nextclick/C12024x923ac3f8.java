package com.expedia.bookings.nextclick;

import com.expedia.bookings.nextclick.NextClickExperienceViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.nextclick.NextClickExperienceViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes4.dex */
public final class C12024x923ac3f8 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.bookings.nextclick.NextClickExperienceViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C12024x923ac3f8 INSTANCE = new C12024x923ac3f8();

        private InstanceHolder() {
        }
    }

    public static C12024x923ac3f8 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return NextClickExperienceViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
