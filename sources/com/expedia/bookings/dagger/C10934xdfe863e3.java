package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinOmnitureUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinOmnitureUtils$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10934xdfe863e3 implements InterfaceC86007c<ItinOmnitureUtils> {
    private final ItinScreenModule module;

    public C10934xdfe863e3(ItinScreenModule itinScreenModule) {
        this.module = itinScreenModule;
    }

    public static C10934xdfe863e3 create(ItinScreenModule itinScreenModule) {
        return new C10934xdfe863e3(itinScreenModule);
    }

    public static ItinOmnitureUtils provideItinOmnitureUtils$project_travelocityRelease(ItinScreenModule itinScreenModule) {
        return (ItinOmnitureUtils) C86010f.m270122e(itinScreenModule.provideItinOmnitureUtils$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public ItinOmnitureUtils get() {
        return provideItinOmnitureUtils$project_travelocityRelease(this.module);
    }
}
