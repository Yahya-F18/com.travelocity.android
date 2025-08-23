package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.LaunchScreenTracking;
import com.expedia.bookings.launch.LaunchScreenTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchModule_ProvideLaunchScreenTrackingFactory implements InterfaceC86007c<LaunchScreenTracking> {
    private final InterfaceC83974a<LaunchScreenTrackingImpl> implProvider;
    private final LaunchModule module;

    public LaunchModule_ProvideLaunchScreenTrackingFactory(LaunchModule launchModule, InterfaceC83974a<LaunchScreenTrackingImpl> interfaceC83974a) {
        this.module = launchModule;
        this.implProvider = interfaceC83974a;
    }

    public static LaunchModule_ProvideLaunchScreenTrackingFactory create(LaunchModule launchModule, InterfaceC83974a<LaunchScreenTrackingImpl> interfaceC83974a) {
        return new LaunchModule_ProvideLaunchScreenTrackingFactory(launchModule, interfaceC83974a);
    }

    public static LaunchScreenTracking provideLaunchScreenTracking(LaunchModule launchModule, LaunchScreenTrackingImpl launchScreenTrackingImpl) {
        return (LaunchScreenTracking) C86010f.m270122e(launchModule.provideLaunchScreenTracking(launchScreenTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LaunchScreenTracking get() {
        return provideLaunchScreenTracking(this.module, this.implProvider.get());
    }
}
