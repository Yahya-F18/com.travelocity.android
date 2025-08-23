package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebaseModule_ProvideFirebaseCrashlyticsLoggerFactory implements InterfaceC86007c<FirebaseCrashlyticsLogger> {

    public static final class InstanceHolder {
        private static final FirebaseModule_ProvideFirebaseCrashlyticsLoggerFactory INSTANCE = new FirebaseModule_ProvideFirebaseCrashlyticsLoggerFactory();

        private InstanceHolder() {
        }
    }

    public static FirebaseModule_ProvideFirebaseCrashlyticsLoggerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FirebaseCrashlyticsLogger provideFirebaseCrashlyticsLogger() {
        return (FirebaseCrashlyticsLogger) C86010f.m270122e(FirebaseModule.INSTANCE.provideFirebaseCrashlyticsLogger());
    }

    @Override // xt3.InterfaceC83974a
    public FirebaseCrashlyticsLogger get() {
        return provideFirebaseCrashlyticsLogger();
    }
}
