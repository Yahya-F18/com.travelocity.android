package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.navigation.LoginLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ActivityModule_ProvideLoginLauncherFactory implements InterfaceC86007c<LoginLauncher> {
    private final InterfaceC83974a<Context> contextProvider;
    private final ActivityModule module;

    public ActivityModule_ProvideLoginLauncherFactory(ActivityModule activityModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = activityModule;
        this.contextProvider = interfaceC83974a;
    }

    public static ActivityModule_ProvideLoginLauncherFactory create(ActivityModule activityModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new ActivityModule_ProvideLoginLauncherFactory(activityModule, interfaceC83974a);
    }

    public static LoginLauncher provideLoginLauncher(ActivityModule activityModule, Context context) {
        return (LoginLauncher) C86010f.m270122e(activityModule.provideLoginLauncher(context));
    }

    @Override // xt3.InterfaceC83974a
    public LoginLauncher get() {
        return provideLoginLauncher(this.module, this.contextProvider.get());
    }
}
