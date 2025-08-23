package com.expedia.bookings.dagger;

import com.expedia.bookings.features.FeatureSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideEnableUISPrimeEventsForNativeConfirmation$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10965xda8b2abd implements InterfaceC86007c<Boolean> {
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final ItinTrackingModule module;

    public C10965xda8b2abd(ItinTrackingModule itinTrackingModule, InterfaceC83974a<FeatureSource> interfaceC83974a) {
        this.module = itinTrackingModule;
        this.featureSourceProvider = interfaceC83974a;
    }

    public static C10965xda8b2abd create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<FeatureSource> interfaceC83974a) {
        return new C10965xda8b2abd(itinTrackingModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(this.module.m40779xbc096019(this.featureSourceProvider.get()));
    }
}
