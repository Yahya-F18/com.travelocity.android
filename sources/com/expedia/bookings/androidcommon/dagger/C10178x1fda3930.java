package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.google.android.gms.location.FusedLocationProviderClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.dagger.GooglePlayServicesModule_ProvidesFusedLocationProviderClientFactory */
/* loaded from: classes3.dex */
public final class C10178x1fda3930 implements InterfaceC86007c<FusedLocationProviderClient> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;

    public C10178x1fda3930(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
    }

    public static C10178x1fda3930 create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        return new C10178x1fda3930(interfaceC83974a, interfaceC83974a2);
    }

    public static FusedLocationProviderClient providesFusedLocationProviderClient(Context context, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return GooglePlayServicesModule.INSTANCE.providesFusedLocationProviderClient(context, firebaseCrashlyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FusedLocationProviderClient get() {
        return providesFusedLocationProviderClient(this.contextProvider.get(), this.loggerProvider.get());
    }
}
