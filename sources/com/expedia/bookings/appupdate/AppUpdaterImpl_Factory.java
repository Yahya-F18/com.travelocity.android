package com.expedia.bookings.appupdate;

import android.content.SharedPreferences;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.google.android.play.core.appupdate.InterfaceC19118b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppUpdaterImpl_Factory implements InterfaceC86007c<AppUpdaterImpl> {
    private final InterfaceC83974a<AppUpdateEligibilityCheck> appUpdateEligibilityCheckProvider;
    private final InterfaceC83974a<InterfaceC19118b> appUpdateManagerProvider;
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public AppUpdaterImpl_Factory(InterfaceC83974a<InterfaceC19118b> interfaceC83974a, InterfaceC83974a<AppUpdateEligibilityCheck> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<SharedPreferences> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5) {
        this.appUpdateManagerProvider = interfaceC83974a;
        this.appUpdateEligibilityCheckProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
        this.sharedPreferencesProvider = interfaceC83974a4;
        this.appVersionProvider = interfaceC83974a5;
    }

    public static AppUpdaterImpl_Factory create(InterfaceC83974a<InterfaceC19118b> interfaceC83974a, InterfaceC83974a<AppUpdateEligibilityCheck> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<SharedPreferences> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5) {
        return new AppUpdaterImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AppUpdaterImpl newInstance(InterfaceC19118b interfaceC19118b, AppUpdateEligibilityCheck appUpdateEligibilityCheck, SystemEventLogger systemEventLogger, SharedPreferences sharedPreferences, String str) {
        return new AppUpdaterImpl(interfaceC19118b, appUpdateEligibilityCheck, systemEventLogger, sharedPreferences, str);
    }

    @Override // xt3.InterfaceC83974a
    public AppUpdaterImpl get() {
        return newInstance(this.appUpdateManagerProvider.get(), this.appUpdateEligibilityCheckProvider.get(), this.loggerProvider.get(), this.sharedPreferencesProvider.get(), this.appVersionProvider.get());
    }
}
