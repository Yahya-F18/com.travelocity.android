package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.dagger.SharedPreferencesModule_ProvideSplashScreenAnimationPreferencesFactory */
/* loaded from: classes3.dex */
public final class C10182x7dc31ce2 implements InterfaceC86007c<PersistenceProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public C10182x7dc31ce2(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static C10182x7dc31ce2 create(InterfaceC83974a<Context> interfaceC83974a) {
        return new C10182x7dc31ce2(interfaceC83974a);
    }

    public static PersistenceProvider provideSplashScreenAnimationPreferences(Context context) {
        return (PersistenceProvider) C86010f.m270122e(SharedPreferencesModule.INSTANCE.provideSplashScreenAnimationPreferences(context));
    }

    @Override // xt3.InterfaceC83974a
    public PersistenceProvider get() {
        return provideSplashScreenAnimationPreferences(this.contextProvider.get());
    }
}
