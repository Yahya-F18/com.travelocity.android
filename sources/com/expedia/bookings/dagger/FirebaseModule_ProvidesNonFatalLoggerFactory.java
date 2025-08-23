package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebaseModule_ProvidesNonFatalLoggerFactory implements InterfaceC86007c<NonFatalLogger> {
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> crashlyticsLoggerProvider;
    private final InterfaceC83974a<CrashlyticsUtils> crashlyticsUtilsProvider;

    public FirebaseModule_ProvidesNonFatalLoggerFactory(InterfaceC83974a<CrashlyticsUtils> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        this.crashlyticsUtilsProvider = interfaceC83974a;
        this.crashlyticsLoggerProvider = interfaceC83974a2;
    }

    public static FirebaseModule_ProvidesNonFatalLoggerFactory create(InterfaceC83974a<CrashlyticsUtils> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        return new FirebaseModule_ProvidesNonFatalLoggerFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static NonFatalLogger providesNonFatalLogger(CrashlyticsUtils crashlyticsUtils, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return (NonFatalLogger) C86010f.m270122e(FirebaseModule.INSTANCE.providesNonFatalLogger(crashlyticsUtils, firebaseCrashlyticsLogger));
    }

    @Override // xt3.InterfaceC83974a
    public NonFatalLogger get() {
        return providesNonFatalLogger(this.crashlyticsUtilsProvider.get(), this.crashlyticsLoggerProvider.get());
    }
}
