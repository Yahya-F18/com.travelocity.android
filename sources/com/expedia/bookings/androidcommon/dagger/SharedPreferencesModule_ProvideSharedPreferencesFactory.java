package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SharedPreferencesModule_ProvideSharedPreferencesFactory implements InterfaceC86007c<SharedPreferences> {
    private final InterfaceC83974a<Context> contextProvider;

    public SharedPreferencesModule_ProvideSharedPreferencesFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SharedPreferencesModule_ProvideSharedPreferencesFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SharedPreferencesModule_ProvideSharedPreferencesFactory(interfaceC83974a);
    }

    public static SharedPreferences provideSharedPreferences(Context context) {
        return (SharedPreferences) C86010f.m270122e(SharedPreferencesModule.INSTANCE.provideSharedPreferences(context));
    }

    @Override // xt3.InterfaceC83974a
    public SharedPreferences get() {
        return provideSharedPreferences(this.contextProvider.get());
    }
}
