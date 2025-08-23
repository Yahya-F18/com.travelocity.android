package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebaseModule_ProvideLoggingProviderFactory implements InterfaceC86007c<LoggingProvider> {
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> crashlyticsLoggerProvider;

    public FirebaseModule_ProvideLoggingProviderFactory(InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a) {
        this.crashlyticsLoggerProvider = interfaceC83974a;
    }

    public static FirebaseModule_ProvideLoggingProviderFactory create(InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a) {
        return new FirebaseModule_ProvideLoggingProviderFactory(interfaceC83974a);
    }

    public static LoggingProvider provideLoggingProvider(FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return (LoggingProvider) C86010f.m270122e(FirebaseModule.INSTANCE.provideLoggingProvider(firebaseCrashlyticsLogger));
    }

    @Override // xt3.InterfaceC83974a
    public LoggingProvider get() {
        return provideLoggingProvider(this.crashlyticsLoggerProvider.get());
    }
}
