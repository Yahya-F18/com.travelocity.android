package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideTripFolderSubject$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10954xf4307468 implements InterfaceC86007c<C78331a<TripFolder>> {
    private final ItinScreenModule module;

    public C10954xf4307468(ItinScreenModule itinScreenModule) {
        this.module = itinScreenModule;
    }

    public static C10954xf4307468 create(ItinScreenModule itinScreenModule) {
        return new C10954xf4307468(itinScreenModule);
    }

    public static C78331a<TripFolder> provideTripFolderSubject$project_travelocityRelease(ItinScreenModule itinScreenModule) {
        return (C78331a) C86010f.m270122e(itinScreenModule.provideTripFolderSubject$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<TripFolder> get() {
        return provideTripFolderSubject$project_travelocityRelease(this.module);
    }
}
