package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideAccountPageUrl$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10905x54762936 implements InterfaceC86007c<String> {
    private final InterfaceC83974a<PointOfSaleSource> accountPageUrlProvider;
    private final ItinScreenModule module;

    public C10905x54762936(ItinScreenModule itinScreenModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        this.module = itinScreenModule;
        this.accountPageUrlProvider = interfaceC83974a;
    }

    public static C10905x54762936 create(ItinScreenModule itinScreenModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        return new C10905x54762936(itinScreenModule, interfaceC83974a);
    }

    public static String provideAccountPageUrl$project_travelocityRelease(ItinScreenModule itinScreenModule, PointOfSaleSource pointOfSaleSource) {
        return (String) C86010f.m270122e(itinScreenModule.provideAccountPageUrl$project_travelocityRelease(pointOfSaleSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideAccountPageUrl$project_travelocityRelease(this.module, this.accountPageUrlProvider.get());
    }
}
