package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.ItinPageUsableTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideItinPageUsableTrackingFactory implements InterfaceC86007c<ItinPageUsableTracking> {
    private final TripModule module;

    public TripModule_ProvideItinPageUsableTrackingFactory(TripModule tripModule) {
        this.module = tripModule;
    }

    public static TripModule_ProvideItinPageUsableTrackingFactory create(TripModule tripModule) {
        return new TripModule_ProvideItinPageUsableTrackingFactory(tripModule);
    }

    public static ItinPageUsableTracking provideItinPageUsableTracking(TripModule tripModule) {
        return (ItinPageUsableTracking) C86010f.m270122e(tripModule.provideItinPageUsableTracking());
    }

    @Override // xt3.InterfaceC83974a
    public ItinPageUsableTracking get() {
        return provideItinPageUsableTracking(this.module);
    }
}
