package com.expedia.bookings.dagger;

import com.expedia.bookings.data.abacus.AbacusResponse;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.HotelModule_ProvideAbacusResponse$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10808x29dc3c9d implements InterfaceC86007c<AbacusResponse> {
    private final HotelModule module;

    public C10808x29dc3c9d(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static C10808x29dc3c9d create(HotelModule hotelModule) {
        return new C10808x29dc3c9d(hotelModule);
    }

    public static AbacusResponse provideAbacusResponse$project_travelocityRelease(HotelModule hotelModule) {
        return (AbacusResponse) C86010f.m270122e(hotelModule.provideAbacusResponse$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public AbacusResponse get() {
        return provideAbacusResponse$project_travelocityRelease(this.module);
    }
}
