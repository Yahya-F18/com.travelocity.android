package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinOmnitureUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideItinOmnitureUtilsFactory implements InterfaceC86007c<ItinOmnitureUtils> {
    private final TripModule module;

    public TripModule_ProvideItinOmnitureUtilsFactory(TripModule tripModule) {
        this.module = tripModule;
    }

    public static TripModule_ProvideItinOmnitureUtilsFactory create(TripModule tripModule) {
        return new TripModule_ProvideItinOmnitureUtilsFactory(tripModule);
    }

    public static ItinOmnitureUtils provideItinOmnitureUtils(TripModule tripModule) {
        return (ItinOmnitureUtils) C86010f.m270122e(tripModule.provideItinOmnitureUtils());
    }

    @Override // xt3.InterfaceC83974a
    public ItinOmnitureUtils get() {
        return provideItinOmnitureUtils(this.module);
    }
}
