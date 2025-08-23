package com.expedia.bookings.dagger;

import com.expedia.bookings.activity.SatelliteRemoteFeatureResolver;
import com.expedia.bookings.features.FeatureSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideFeatureSourceFactory implements InterfaceC86007c<FeatureSource> {
    private final InterfaceC83974a<SatelliteRemoteFeatureResolver> implProvider;

    public AppModule_ProvideFeatureSourceFactory(InterfaceC83974a<SatelliteRemoteFeatureResolver> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideFeatureSourceFactory create(InterfaceC83974a<SatelliteRemoteFeatureResolver> interfaceC83974a) {
        return new AppModule_ProvideFeatureSourceFactory(interfaceC83974a);
    }

    public static FeatureSource provideFeatureSource(SatelliteRemoteFeatureResolver satelliteRemoteFeatureResolver) {
        return (FeatureSource) C86010f.m270122e(AppModule.INSTANCE.provideFeatureSource(satelliteRemoteFeatureResolver));
    }

    @Override // xt3.InterfaceC83974a
    public FeatureSource get() {
        return provideFeatureSource(this.implProvider.get());
    }
}
