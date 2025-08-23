package com.expedia.bookings.dagger;

import po3.C60766e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.FirebaseModule_ProvideFirebasePerformance$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10802x5bb34c0d implements InterfaceC86007c<C60766e> {

    /* compiled from: FirebaseModule_ProvideFirebasePerformance$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.bookings.dagger.FirebaseModule_ProvideFirebasePerformance$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10802x5bb34c0d INSTANCE = new C10802x5bb34c0d();

        private InstanceHolder() {
        }
    }

    public static C10802x5bb34c0d create() {
        return InstanceHolder.INSTANCE;
    }

    public static C60766e provideFirebasePerformance$project_travelocityRelease() {
        return (C60766e) C86010f.m270122e(FirebaseModule.INSTANCE.provideFirebasePerformance$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public C60766e get() {
        return provideFirebasePerformance$project_travelocityRelease();
    }
}
