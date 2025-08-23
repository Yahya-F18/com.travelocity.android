package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.TrackingInitializedRepo;
import com.expedia.bookings.utils.WaitForTrackingInitialized;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideIsTrackingInitializedFactory implements InterfaceC86007c<WaitForTrackingInitialized> {
    private final InterfaceC83974a<TrackingInitializedRepo> implProvider;

    public AppModule_ProvideIsTrackingInitializedFactory(InterfaceC83974a<TrackingInitializedRepo> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideIsTrackingInitializedFactory create(InterfaceC83974a<TrackingInitializedRepo> interfaceC83974a) {
        return new AppModule_ProvideIsTrackingInitializedFactory(interfaceC83974a);
    }

    public static WaitForTrackingInitialized provideIsTrackingInitialized(TrackingInitializedRepo trackingInitializedRepo) {
        return (WaitForTrackingInitialized) C86010f.m270122e(AppModule.INSTANCE.provideIsTrackingInitialized(trackingInitializedRepo));
    }

    @Override // xt3.InterfaceC83974a
    public WaitForTrackingInitialized get() {
        return provideIsTrackingInitialized(this.implProvider.get());
    }
}
