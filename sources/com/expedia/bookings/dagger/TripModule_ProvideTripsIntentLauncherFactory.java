package com.expedia.bookings.dagger;

import com.expedia.bookings.navigation.TripsIntentLauncher;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideTripsIntentLauncherFactory implements InterfaceC86007c<TripsIntentLauncher> {
    private final TripModule module;

    public TripModule_ProvideTripsIntentLauncherFactory(TripModule tripModule) {
        this.module = tripModule;
    }

    public static TripModule_ProvideTripsIntentLauncherFactory create(TripModule tripModule) {
        return new TripModule_ProvideTripsIntentLauncherFactory(tripModule);
    }

    public static TripsIntentLauncher provideTripsIntentLauncher(TripModule tripModule) {
        return (TripsIntentLauncher) C86010f.m270122e(tripModule.provideTripsIntentLauncher());
    }

    @Override // xt3.InterfaceC83974a
    public TripsIntentLauncher get() {
        return provideTripsIntentLauncher(this.module);
    }
}
