package com.expedia.bookings.hotel.infosite.dagger;

import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.hotel.infosite.dagger.PriceBreakDownTrackingModule_ProvideHotelsTrackingConstantsFactory */
/* loaded from: classes4.dex */
public final class C11320x62df4cce implements InterfaceC86007c<HotelsSharedTrackingConstants> {
    private final PriceBreakDownTrackingModule module;

    public C11320x62df4cce(PriceBreakDownTrackingModule priceBreakDownTrackingModule) {
        this.module = priceBreakDownTrackingModule;
    }

    public static C11320x62df4cce create(PriceBreakDownTrackingModule priceBreakDownTrackingModule) {
        return new C11320x62df4cce(priceBreakDownTrackingModule);
    }

    public static HotelsSharedTrackingConstants provideHotelsTrackingConstants(PriceBreakDownTrackingModule priceBreakDownTrackingModule) {
        return (HotelsSharedTrackingConstants) C86010f.m270122e(priceBreakDownTrackingModule.provideHotelsTrackingConstants());
    }

    @Override // xt3.InterfaceC83974a
    public HotelsSharedTrackingConstants get() {
        return provideHotelsTrackingConstants(this.module);
    }
}
