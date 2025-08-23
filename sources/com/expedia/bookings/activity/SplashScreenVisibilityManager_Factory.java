package com.expedia.bookings.activity;

import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SplashScreenVisibilityManager_Factory implements InterfaceC86007c<SplashScreenVisibilityManager> {
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public SplashScreenVisibilityManager_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        this.appVersionProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
    }

    public static SplashScreenVisibilityManager_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        return new SplashScreenVisibilityManager_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SplashScreenVisibilityManager newInstance(String str, SharedPreferences sharedPreferences) {
        return new SplashScreenVisibilityManager(str, sharedPreferences);
    }

    @Override // xt3.InterfaceC83974a
    public SplashScreenVisibilityManager get() {
        return newInstance(this.appVersionProvider.get(), this.sharedPreferencesProvider.get());
    }
}
