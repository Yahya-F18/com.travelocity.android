package com.expedia.bookings.dagger;

import com.google.firebase.messaging.FirebaseMessaging;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.FirebaseModule_ProvideFirebaseMessaging$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10801x60f58ee1 implements InterfaceC86007c<FirebaseMessaging> {

    /* compiled from: FirebaseModule_ProvideFirebaseMessaging$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.bookings.dagger.FirebaseModule_ProvideFirebaseMessaging$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10801x60f58ee1 INSTANCE = new C10801x60f58ee1();

        private InstanceHolder() {
        }
    }

    public static C10801x60f58ee1 create() {
        return InstanceHolder.INSTANCE;
    }

    public static FirebaseMessaging provideFirebaseMessaging$project_travelocityRelease() {
        return (FirebaseMessaging) C86010f.m270122e(FirebaseModule.INSTANCE.provideFirebaseMessaging$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public FirebaseMessaging get() {
        return provideFirebaseMessaging$project_travelocityRelease();
    }
}
