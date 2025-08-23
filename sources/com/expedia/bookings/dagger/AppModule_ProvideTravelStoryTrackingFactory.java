package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.TravelStoryTracking;
import com.expedia.bookings.tracking.TravelStoryTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTravelStoryTrackingFactory implements InterfaceC86007c<TravelStoryTracking> {
    private final InterfaceC83974a<TravelStoryTrackingImpl> implProvider;

    public AppModule_ProvideTravelStoryTrackingFactory(InterfaceC83974a<TravelStoryTrackingImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTravelStoryTrackingFactory create(InterfaceC83974a<TravelStoryTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideTravelStoryTrackingFactory(interfaceC83974a);
    }

    public static TravelStoryTracking provideTravelStoryTracking(TravelStoryTrackingImpl travelStoryTrackingImpl) {
        return (TravelStoryTracking) C86010f.m270122e(AppModule.INSTANCE.provideTravelStoryTracking(travelStoryTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelStoryTracking get() {
        return provideTravelStoryTracking(this.implProvider.get());
    }
}
