package com.expedia.bookings.itin.tracking;

import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.legacy.branch.BranchTracking;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.egTrueValue.EGTrueValueService;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinBranchTracking_Factory implements InterfaceC86007c<ItinBranchTracking> {
    private final InterfaceC83974a<BranchEventSource> branchEventSourceProvider;
    private final InterfaceC83974a<BranchTracking> branchTrackingProvider;
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<EGTrueValueService> egTrueValueServiceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public ItinBranchTracking_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BranchTracking> interfaceC83974a2, InterfaceC83974a<BranchEventSource> interfaceC83974a3, InterfaceC83974a<EGTrueValueService> interfaceC83974a4, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a5) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.branchTrackingProvider = interfaceC83974a2;
        this.branchEventSourceProvider = interfaceC83974a3;
        this.egTrueValueServiceProvider = interfaceC83974a4;
        this.coroutineScopeProvider = interfaceC83974a5;
    }

    public static ItinBranchTracking_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BranchTracking> interfaceC83974a2, InterfaceC83974a<BranchEventSource> interfaceC83974a3, InterfaceC83974a<EGTrueValueService> interfaceC83974a4, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a5) {
        return new ItinBranchTracking_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ItinBranchTracking newInstance(PointOfSaleSource pointOfSaleSource, BranchTracking branchTracking, BranchEventSource branchEventSource, EGTrueValueService eGTrueValueService, InterfaceC84103o0 interfaceC84103o0) {
        return new ItinBranchTracking(pointOfSaleSource, branchTracking, branchEventSource, eGTrueValueService, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public ItinBranchTracking get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.branchTrackingProvider.get(), this.branchEventSourceProvider.get(), this.egTrueValueServiceProvider.get(), this.coroutineScopeProvider.get());
    }
}
