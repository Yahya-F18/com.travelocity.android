package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.tracking.ItinConfirmationTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideItinConfirmationTracking$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10969x30c9b60a implements InterfaceC86007c<ItinConfirmationTracking> {
    private final ItinTrackingModule module;
    private final InterfaceC83974a<ItinConfirmationTrackingImpl> omnitureTrackingProvider;

    public C10969x30c9b60a(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinConfirmationTrackingImpl> interfaceC83974a) {
        this.module = itinTrackingModule;
        this.omnitureTrackingProvider = interfaceC83974a;
    }

    public static C10969x30c9b60a create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<ItinConfirmationTrackingImpl> interfaceC83974a) {
        return new C10969x30c9b60a(itinTrackingModule, interfaceC83974a);
    }

    public static ItinConfirmationTracking provideItinConfirmationTracking$project_travelocityRelease(ItinTrackingModule itinTrackingModule, ItinConfirmationTrackingImpl itinConfirmationTrackingImpl) {
        return (ItinConfirmationTracking) C86010f.m270122e(itinTrackingModule.provideItinConfirmationTracking$project_travelocityRelease(itinConfirmationTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationTracking get() {
        return provideItinConfirmationTracking$project_travelocityRelease(this.module, this.omnitureTrackingProvider.get());
    }
}
