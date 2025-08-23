package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinLauncherImpl;
import com.expedia.bookings.utils.navigation.ItinLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideItinLauncherFactory implements InterfaceC86007c<ItinLauncher> {
    private final InterfaceC83974a<ItinLauncherImpl> implProvider;
    private final TripModule module;

    public TripModule_ProvideItinLauncherFactory(TripModule tripModule, InterfaceC83974a<ItinLauncherImpl> interfaceC83974a) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripModule_ProvideItinLauncherFactory create(TripModule tripModule, InterfaceC83974a<ItinLauncherImpl> interfaceC83974a) {
        return new TripModule_ProvideItinLauncherFactory(tripModule, interfaceC83974a);
    }

    public static ItinLauncher provideItinLauncher(TripModule tripModule, ItinLauncherImpl itinLauncherImpl) {
        return (ItinLauncher) C86010f.m270122e(tripModule.provideItinLauncher(itinLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinLauncher get() {
        return provideItinLauncher(this.module, this.implProvider.get());
    }
}
