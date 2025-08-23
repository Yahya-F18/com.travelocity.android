package com.expedia.bookings.dagger;

import retrofit2.converter.gson.GsonConverterFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideGsonConverterFactory$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10925x7cb2dcf8 implements InterfaceC86007c<GsonConverterFactory> {
    private final ItinScreenModule module;

    public C10925x7cb2dcf8(ItinScreenModule itinScreenModule) {
        this.module = itinScreenModule;
    }

    public static C10925x7cb2dcf8 create(ItinScreenModule itinScreenModule) {
        return new C10925x7cb2dcf8(itinScreenModule);
    }

    public static GsonConverterFactory provideGsonConverterFactory$project_travelocityRelease(ItinScreenModule itinScreenModule) {
        return (GsonConverterFactory) C86010f.m270122e(itinScreenModule.provideGsonConverterFactory$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public GsonConverterFactory get() {
        return provideGsonConverterFactory$project_travelocityRelease(this.module);
    }
}
