package com.expedia.bookings.androidcommon.startup;

import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppLaunchTypeEvaluatorImpl_Factory implements InterfaceC86007c<AppLaunchTypeEvaluatorImpl> {
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public AppLaunchTypeEvaluatorImpl_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        this.appVersionProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
    }

    public static AppLaunchTypeEvaluatorImpl_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        return new AppLaunchTypeEvaluatorImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AppLaunchTypeEvaluatorImpl newInstance(String str, SharedPreferences sharedPreferences) {
        return new AppLaunchTypeEvaluatorImpl(str, sharedPreferences);
    }

    @Override // xt3.InterfaceC83974a
    public AppLaunchTypeEvaluatorImpl get() {
        return newInstance(this.appVersionProvider.get(), this.sharedPreferencesProvider.get());
    }
}
