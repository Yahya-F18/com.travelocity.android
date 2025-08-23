package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.data.Itin;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinSubject$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10940xcfbb02eb implements InterfaceC86007c<C78331a<Itin>> {
    private final ItinScreenModule module;

    public C10940xcfbb02eb(ItinScreenModule itinScreenModule) {
        this.module = itinScreenModule;
    }

    public static C10940xcfbb02eb create(ItinScreenModule itinScreenModule) {
        return new C10940xcfbb02eb(itinScreenModule);
    }

    public static C78331a<Itin> provideItinSubject$project_travelocityRelease(ItinScreenModule itinScreenModule) {
        return (C78331a) C86010f.m270122e(itinScreenModule.provideItinSubject$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<Itin> get() {
        return provideItinSubject$project_travelocityRelease(this.module);
    }
}
