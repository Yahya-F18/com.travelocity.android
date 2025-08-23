package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.facebook.FacebookEvents;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideFacebookEventsFactory implements InterfaceC86007c<FacebookEvents> {
    private final TripModule module;

    public TripModule_ProvideFacebookEventsFactory(TripModule tripModule) {
        this.module = tripModule;
    }

    public static TripModule_ProvideFacebookEventsFactory create(TripModule tripModule) {
        return new TripModule_ProvideFacebookEventsFactory(tripModule);
    }

    public static FacebookEvents provideFacebookEvents(TripModule tripModule) {
        return (FacebookEvents) C86010f.m270122e(tripModule.provideFacebookEvents());
    }

    @Override // xt3.InterfaceC83974a
    public FacebookEvents get() {
        return provideFacebookEvents(this.module);
    }
}
