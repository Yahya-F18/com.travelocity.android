package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking;
import com.expedia.bookings.itin.tracking.ItinFacebookTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideItinFacebookTracking$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10970x8e7f99db implements InterfaceC86007c<PurchaseTracking> {
    private final InterfaceC83974a<ItinFacebookTracking> facebookTrackingProvider;
    private final ItinTrackingModule module;

    public C10970x8e7f99db(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinFacebookTracking> interfaceC83974a) {
        this.module = itinTrackingModule;
        this.facebookTrackingProvider = interfaceC83974a;
    }

    public static C10970x8e7f99db create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinFacebookTracking> interfaceC83974a) {
        return new C10970x8e7f99db(itinTrackingModule, interfaceC83974a);
    }

    public static PurchaseTracking provideItinFacebookTracking$project_travelocityRelease(ItinTrackingModule itinTrackingModule, ItinFacebookTracking itinFacebookTracking) {
        return (PurchaseTracking) C86010f.m270122e(itinTrackingModule.provideItinFacebookTracking$project_travelocityRelease(itinFacebookTracking));
    }

    @Override // xt3.InterfaceC83974a
    public PurchaseTracking get() {
        return provideItinFacebookTracking$project_travelocityRelease(this.module, this.facebookTrackingProvider.get());
    }
}
