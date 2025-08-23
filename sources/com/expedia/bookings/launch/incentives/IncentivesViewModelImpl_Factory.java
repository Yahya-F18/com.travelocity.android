package com.expedia.bookings.launch.incentives;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class IncentivesViewModelImpl_Factory implements InterfaceC86007c<IncentivesViewModelImpl> {
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public IncentivesViewModelImpl_Factory(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4) {
        this.signInLauncherProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
        this.rumTrackableProvider = interfaceC83974a4;
    }

    public static IncentivesViewModelImpl_Factory create(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4) {
        return new IncentivesViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static IncentivesViewModelImpl newInstance(SignInLauncher signInLauncher, SharedPreferences sharedPreferences, SystemEventLogger systemEventLogger, InterfaceC72640c0 interfaceC72640c0) {
        return new IncentivesViewModelImpl(signInLauncher, sharedPreferences, systemEventLogger, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public IncentivesViewModelImpl get() {
        return newInstance(this.signInLauncherProvider.get(), this.sharedPreferencesProvider.get(), this.systemEventLoggerProvider.get(), this.rumTrackableProvider.get());
    }
}
