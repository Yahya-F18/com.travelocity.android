package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.NotifyTrackingInitialized;
import com.expedia.bookings.utils.TrackingInitializedRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideNotifyTrackingInitializedFactory implements InterfaceC86007c<NotifyTrackingInitialized> {
    private final InterfaceC83974a<TrackingInitializedRepo> implProvider;

    public AppModule_ProvideNotifyTrackingInitializedFactory(InterfaceC83974a<TrackingInitializedRepo> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideNotifyTrackingInitializedFactory create(InterfaceC83974a<TrackingInitializedRepo> interfaceC83974a) {
        return new AppModule_ProvideNotifyTrackingInitializedFactory(interfaceC83974a);
    }

    public static NotifyTrackingInitialized provideNotifyTrackingInitialized(TrackingInitializedRepo trackingInitializedRepo) {
        return (NotifyTrackingInitialized) C86010f.m270122e(AppModule.INSTANCE.provideNotifyTrackingInitialized(trackingInitializedRepo));
    }

    @Override // xt3.InterfaceC83974a
    public NotifyTrackingInitialized get() {
        return provideNotifyTrackingInitialized(this.implProvider.get());
    }
}
