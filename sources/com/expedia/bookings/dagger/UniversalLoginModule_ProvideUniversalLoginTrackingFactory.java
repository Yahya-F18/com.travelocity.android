package com.expedia.bookings.dagger;

import com.expedia.util.UniversalLoginExposureTracking;
import com.expedia.util.UniversalLoginExposureTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideUniversalLoginTrackingFactory implements InterfaceC86007c<UniversalLoginExposureTracking> {
    private final InterfaceC83974a<UniversalLoginExposureTrackingImpl> implProvider;
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideUniversalLoginTrackingFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<UniversalLoginExposureTrackingImpl> interfaceC83974a) {
        this.module = universalLoginModule;
        this.implProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideUniversalLoginTrackingFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<UniversalLoginExposureTrackingImpl> interfaceC83974a) {
        return new UniversalLoginModule_ProvideUniversalLoginTrackingFactory(universalLoginModule, interfaceC83974a);
    }

    public static UniversalLoginExposureTracking provideUniversalLoginTracking(UniversalLoginModule universalLoginModule, UniversalLoginExposureTrackingImpl universalLoginExposureTrackingImpl) {
        return (UniversalLoginExposureTracking) C86010f.m270122e(universalLoginModule.provideUniversalLoginTracking(universalLoginExposureTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginExposureTracking get() {
        return provideUniversalLoginTracking(this.module, this.implProvider.get());
    }
}
