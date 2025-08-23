package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.data.TripProducts;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideUrlAnchor$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10960xbee103f3 implements InterfaceC86007c<String> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<TripProducts> productProvider;

    public C10960xbee103f3(ItinScreenModule itinScreenModule, InterfaceC83974a<TripProducts> interfaceC83974a) {
        this.module = itinScreenModule;
        this.productProvider = interfaceC83974a;
    }

    public static C10960xbee103f3 create(ItinScreenModule itinScreenModule, InterfaceC83974a<TripProducts> interfaceC83974a) {
        return new C10960xbee103f3(itinScreenModule, interfaceC83974a);
    }

    public static String provideUrlAnchor$project_travelocityRelease(ItinScreenModule itinScreenModule, TripProducts tripProducts) {
        return (String) C86010f.m270122e(itinScreenModule.provideUrlAnchor$project_travelocityRelease(tripProducts));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideUrlAnchor$project_travelocityRelease(this.module, this.productProvider.get());
    }
}
