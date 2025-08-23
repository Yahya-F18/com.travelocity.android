package com.expedia.bookings.dagger;

import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideRxJava3CallAdapterFactory$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10950xd2fe4ab3 implements InterfaceC86007c<RxJava3CallAdapterFactory> {
    private final ItinScreenModule module;

    public C10950xd2fe4ab3(ItinScreenModule itinScreenModule) {
        this.module = itinScreenModule;
    }

    public static C10950xd2fe4ab3 create(ItinScreenModule itinScreenModule) {
        return new C10950xd2fe4ab3(itinScreenModule);
    }

    public static RxJava3CallAdapterFactory provideRxJava3CallAdapterFactory$project_travelocityRelease(ItinScreenModule itinScreenModule) {
        return (RxJava3CallAdapterFactory) C86010f.m270122e(itinScreenModule.provideRxJava3CallAdapterFactory$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public RxJava3CallAdapterFactory get() {
        return provideRxJava3CallAdapterFactory$project_travelocityRelease(this.module);
    }
}
