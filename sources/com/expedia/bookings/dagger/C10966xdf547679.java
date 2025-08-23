package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking;
import com.expedia.bookings.itin.tracking.ItinAppsFlyerTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideItinAppsFlyerTracking$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10966xdf547679 implements InterfaceC86007c<PurchaseTracking> {
    private final InterfaceC83974a<ItinAppsFlyerTracking> appsFlyerTrackingProvider;
    private final ItinTrackingModule module;

    public C10966xdf547679(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinAppsFlyerTracking> interfaceC83974a) {
        this.module = itinTrackingModule;
        this.appsFlyerTrackingProvider = interfaceC83974a;
    }

    public static C10966xdf547679 create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinAppsFlyerTracking> interfaceC83974a) {
        return new C10966xdf547679(itinTrackingModule, interfaceC83974a);
    }

    public static PurchaseTracking provideItinAppsFlyerTracking$project_travelocityRelease(ItinTrackingModule itinTrackingModule, ItinAppsFlyerTracking itinAppsFlyerTracking) {
        return (PurchaseTracking) C86010f.m270122e(itinTrackingModule.provideItinAppsFlyerTracking$project_travelocityRelease(itinAppsFlyerTracking));
    }

    @Override // xt3.InterfaceC83974a
    public PurchaseTracking get() {
        return provideItinAppsFlyerTracking$project_travelocityRelease(this.module, this.appsFlyerTrackingProvider.get());
    }
}
