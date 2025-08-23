package com.expedia.bookings.dagger;

import com.expedia.bookings.services.telemetry.TelemetryFeatureCheck;
import com.expedia.bookings.telemetry.TelemetryFeatureCheckImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideTelemetryFeatureCheckFactory implements InterfaceC86007c<TelemetryFeatureCheck> {
    private final InterfaceC83974a<TelemetryFeatureCheckImpl> implProvider;

    public NetworkModule_ProvideTelemetryFeatureCheckFactory(InterfaceC83974a<TelemetryFeatureCheckImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideTelemetryFeatureCheckFactory create(InterfaceC83974a<TelemetryFeatureCheckImpl> interfaceC83974a) {
        return new NetworkModule_ProvideTelemetryFeatureCheckFactory(interfaceC83974a);
    }

    public static TelemetryFeatureCheck provideTelemetryFeatureCheck(TelemetryFeatureCheckImpl telemetryFeatureCheckImpl) {
        return (TelemetryFeatureCheck) C86010f.m270122e(NetworkModule.INSTANCE.provideTelemetryFeatureCheck(telemetryFeatureCheckImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TelemetryFeatureCheck get() {
        return provideTelemetryFeatureCheck(this.implProvider.get());
    }
}
