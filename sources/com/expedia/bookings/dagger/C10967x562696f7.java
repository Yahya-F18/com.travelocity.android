package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking;
import com.expedia.bookings.itin.tracking.ItinBranchTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideItinBranchTracking$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10967x562696f7 implements InterfaceC86007c<PurchaseTracking> {
    private final InterfaceC83974a<ItinBranchTracking> branchTrackingProvider;
    private final ItinTrackingModule module;

    public C10967x562696f7(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinBranchTracking> interfaceC83974a) {
        this.module = itinTrackingModule;
        this.branchTrackingProvider = interfaceC83974a;
    }

    public static C10967x562696f7 create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinBranchTracking> interfaceC83974a) {
        return new C10967x562696f7(itinTrackingModule, interfaceC83974a);
    }

    public static PurchaseTracking provideItinBranchTracking$project_travelocityRelease(ItinTrackingModule itinTrackingModule, ItinBranchTracking itinBranchTracking) {
        return (PurchaseTracking) C86010f.m270122e(itinTrackingModule.provideItinBranchTracking$project_travelocityRelease(itinBranchTracking));
    }

    @Override // xt3.InterfaceC83974a
    public PurchaseTracking get() {
        return provideItinBranchTracking$project_travelocityRelease(this.module, this.branchTrackingProvider.get());
    }
}
