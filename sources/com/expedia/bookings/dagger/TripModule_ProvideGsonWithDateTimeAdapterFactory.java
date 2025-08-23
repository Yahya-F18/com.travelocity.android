package com.expedia.bookings.dagger;

import com.google.gson.C19427e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideGsonWithDateTimeAdapterFactory implements InterfaceC86007c<C19427e> {
    private final TripModule module;

    public TripModule_ProvideGsonWithDateTimeAdapterFactory(TripModule tripModule) {
        this.module = tripModule;
    }

    public static TripModule_ProvideGsonWithDateTimeAdapterFactory create(TripModule tripModule) {
        return new TripModule_ProvideGsonWithDateTimeAdapterFactory(tripModule);
    }

    public static C19427e provideGsonWithDateTimeAdapter(TripModule tripModule) {
        return (C19427e) C86010f.m270122e(tripModule.provideGsonWithDateTimeAdapter());
    }

    @Override // xt3.InterfaceC83974a
    public C19427e get() {
        return provideGsonWithDateTimeAdapter(this.module);
    }
}
