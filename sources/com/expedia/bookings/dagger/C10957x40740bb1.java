package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.overlay.TripsLoadingOverlayLauncher;
import com.expedia.bookings.itin.common.overlay.TripsLoadingOverlayLauncherImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideTripsLoadingOverlayLauncher$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10957x40740bb1 implements InterfaceC86007c<TripsLoadingOverlayLauncher> {
    private final InterfaceC83974a<TripsLoadingOverlayLauncherImpl> launcherProvider;
    private final ItinScreenModule module;

    public C10957x40740bb1(ItinScreenModule itinScreenModule, InterfaceC83974a<TripsLoadingOverlayLauncherImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.launcherProvider = interfaceC83974a;
    }

    public static C10957x40740bb1 create(ItinScreenModule itinScreenModule, InterfaceC83974a<TripsLoadingOverlayLauncherImpl> interfaceC83974a) {
        return new C10957x40740bb1(itinScreenModule, interfaceC83974a);
    }

    public static TripsLoadingOverlayLauncher provideTripsLoadingOverlayLauncher$project_travelocityRelease(ItinScreenModule itinScreenModule, TripsLoadingOverlayLauncherImpl tripsLoadingOverlayLauncherImpl) {
        return (TripsLoadingOverlayLauncher) C86010f.m270122e(itinScreenModule.provideTripsLoadingOverlayLauncher$project_travelocityRelease(tripsLoadingOverlayLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsLoadingOverlayLauncher get() {
        return provideTripsLoadingOverlayLauncher$project_travelocityRelease(this.module, this.launcherProvider.get());
    }
}
