package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ITripTextUtil;
import com.expedia.bookings.itin.utils.TripTextUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideTripTextUtil$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10956xc7dd5417 implements InterfaceC86007c<ITripTextUtil> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<TripTextUtil> utilProvider;

    public C10956xc7dd5417(ItinScreenModule itinScreenModule, InterfaceC83974a<TripTextUtil> interfaceC83974a) {
        this.module = itinScreenModule;
        this.utilProvider = interfaceC83974a;
    }

    public static C10956xc7dd5417 create(ItinScreenModule itinScreenModule, InterfaceC83974a<TripTextUtil> interfaceC83974a) {
        return new C10956xc7dd5417(itinScreenModule, interfaceC83974a);
    }

    public static ITripTextUtil provideTripTextUtil$project_travelocityRelease(ItinScreenModule itinScreenModule, TripTextUtil tripTextUtil) {
        return (ITripTextUtil) C86010f.m270122e(itinScreenModule.provideTripTextUtil$project_travelocityRelease(tripTextUtil));
    }

    @Override // xt3.InterfaceC83974a
    public ITripTextUtil get() {
        return provideTripTextUtil$project_travelocityRelease(this.module, this.utilProvider.get());
    }
}
