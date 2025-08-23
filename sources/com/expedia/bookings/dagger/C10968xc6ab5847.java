package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking;
import com.expedia.bookings.itin.tracking.ItinCarnivalTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideItinCarnivalTracking$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10968xc6ab5847 implements InterfaceC86007c<PurchaseTracking> {
    private final InterfaceC83974a<ItinCarnivalTracking> carnivalTrackingProvider;
    private final ItinTrackingModule module;

    public C10968xc6ab5847(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinCarnivalTracking> interfaceC83974a) {
        this.module = itinTrackingModule;
        this.carnivalTrackingProvider = interfaceC83974a;
    }

    public static C10968xc6ab5847 create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinCarnivalTracking> interfaceC83974a) {
        return new C10968xc6ab5847(itinTrackingModule, interfaceC83974a);
    }

    public static PurchaseTracking provideItinCarnivalTracking$project_travelocityRelease(ItinTrackingModule itinTrackingModule, ItinCarnivalTracking itinCarnivalTracking) {
        return (PurchaseTracking) C86010f.m270122e(itinTrackingModule.provideItinCarnivalTracking$project_travelocityRelease(itinCarnivalTracking));
    }

    @Override // xt3.InterfaceC83974a
    public PurchaseTracking get() {
        return provideItinCarnivalTracking$project_travelocityRelease(this.module, this.carnivalTrackingProvider.get());
    }
}
