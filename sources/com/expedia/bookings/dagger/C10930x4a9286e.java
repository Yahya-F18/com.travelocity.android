package com.expedia.bookings.dagger;

import kotlin.Unit;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideInvalidDataSubject$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10930x4a9286e implements InterfaceC86007c<C78332b<Unit>> {
    private final ItinScreenModule module;

    public C10930x4a9286e(ItinScreenModule itinScreenModule) {
        this.module = itinScreenModule;
    }

    public static C10930x4a9286e create(ItinScreenModule itinScreenModule) {
        return new C10930x4a9286e(itinScreenModule);
    }

    public static C78332b<Unit> provideInvalidDataSubject$project_travelocityRelease(ItinScreenModule itinScreenModule) {
        return (C78332b) C86010f.m270122e(itinScreenModule.provideInvalidDataSubject$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Unit> get() {
        return provideInvalidDataSubject$project_travelocityRelease(this.module);
    }
}
