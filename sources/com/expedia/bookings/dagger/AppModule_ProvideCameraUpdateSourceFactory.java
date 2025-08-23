package com.expedia.bookings.dagger;

import com.expedia.hotels.utils.CameraUpdateSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideCameraUpdateSourceFactory implements InterfaceC86007c<CameraUpdateSource> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideCameraUpdateSourceFactory INSTANCE = new AppModule_ProvideCameraUpdateSourceFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideCameraUpdateSourceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CameraUpdateSource provideCameraUpdateSource() {
        return (CameraUpdateSource) C86010f.m270122e(AppModule.INSTANCE.provideCameraUpdateSource());
    }

    @Override // xt3.InterfaceC83974a
    public CameraUpdateSource get() {
        return provideCameraUpdateSource();
    }
}
