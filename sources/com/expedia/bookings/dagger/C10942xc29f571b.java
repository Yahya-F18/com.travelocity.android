package com.expedia.bookings.dagger;

import androidx.view.C4103j0;
import com.expedia.bookings.itin.tripstore.data.Itin;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideMutableLiveDataItin$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10942xc29f571b implements InterfaceC86007c<C4103j0<Itin>> {
    private final ItinScreenModule module;

    public C10942xc29f571b(ItinScreenModule itinScreenModule) {
        this.module = itinScreenModule;
    }

    public static C10942xc29f571b create(ItinScreenModule itinScreenModule) {
        return new C10942xc29f571b(itinScreenModule);
    }

    public static C4103j0<Itin> provideMutableLiveDataItin$project_travelocityRelease(ItinScreenModule itinScreenModule) {
        return (C4103j0) C86010f.m270122e(itinScreenModule.provideMutableLiveDataItin$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public C4103j0<Itin> get() {
        return provideMutableLiveDataItin$project_travelocityRelease(this.module);
    }
}
