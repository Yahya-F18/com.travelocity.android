package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.DipTracking;
import com.expedia.bookings.tracking.DipTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchModule_ProvideDipTrackingFactory implements InterfaceC86007c<DipTracking> {
    private final InterfaceC83974a<DipTrackingImpl> implProvider;
    private final LaunchModule module;

    public LaunchModule_ProvideDipTrackingFactory(LaunchModule launchModule, InterfaceC83974a<DipTrackingImpl> interfaceC83974a) {
        this.module = launchModule;
        this.implProvider = interfaceC83974a;
    }

    public static LaunchModule_ProvideDipTrackingFactory create(LaunchModule launchModule, InterfaceC83974a<DipTrackingImpl> interfaceC83974a) {
        return new LaunchModule_ProvideDipTrackingFactory(launchModule, interfaceC83974a);
    }

    public static DipTracking provideDipTracking(LaunchModule launchModule, DipTrackingImpl dipTrackingImpl) {
        return (DipTracking) C86010f.m270122e(launchModule.provideDipTracking(dipTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DipTracking get() {
        return provideDipTracking(this.module, this.implProvider.get());
    }
}
