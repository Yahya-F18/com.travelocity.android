package com.expedia.bookings.dagger;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebaseModule_ProvideFireBaseAnalyticsFactory implements InterfaceC86007c<FirebaseAnalytics> {
    private final InterfaceC83974a<Context> contextProvider;

    public FirebaseModule_ProvideFireBaseAnalyticsFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static FirebaseModule_ProvideFireBaseAnalyticsFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new FirebaseModule_ProvideFireBaseAnalyticsFactory(interfaceC83974a);
    }

    public static FirebaseAnalytics provideFireBaseAnalytics(Context context) {
        return (FirebaseAnalytics) C86010f.m270122e(FirebaseModule.INSTANCE.provideFireBaseAnalytics(context));
    }

    @Override // xt3.InterfaceC83974a
    public FirebaseAnalytics get() {
        return provideFireBaseAnalytics(this.contextProvider.get());
    }
}
