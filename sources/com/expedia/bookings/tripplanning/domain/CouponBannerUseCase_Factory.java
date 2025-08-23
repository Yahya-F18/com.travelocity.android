package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.launch.coupon.CouponCardDataItemFactory;
import com.expedia.bookings.repo.CouponActiveStateRepo;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CouponBannerUseCase_Factory implements InterfaceC86007c<CouponBannerUseCase> {
    private final InterfaceC83974a<CouponActiveStateRepo> couponActiveStateRepoProvider;
    private final InterfaceC83974a<CouponCardDataItemFactory> couponCardDataItemFactoryProvider;
    private final InterfaceC83974a<AbstractC80857y> mainThreadProvider;

    public CouponBannerUseCase_Factory(InterfaceC83974a<CouponActiveStateRepo> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<CouponCardDataItemFactory> interfaceC83974a3) {
        this.couponActiveStateRepoProvider = interfaceC83974a;
        this.mainThreadProvider = interfaceC83974a2;
        this.couponCardDataItemFactoryProvider = interfaceC83974a3;
    }

    public static CouponBannerUseCase_Factory create(InterfaceC83974a<CouponActiveStateRepo> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<CouponCardDataItemFactory> interfaceC83974a3) {
        return new CouponBannerUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CouponBannerUseCase newInstance(CouponActiveStateRepo couponActiveStateRepo, AbstractC80857y abstractC80857y, CouponCardDataItemFactory couponCardDataItemFactory) {
        return new CouponBannerUseCase(couponActiveStateRepo, abstractC80857y, couponCardDataItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public CouponBannerUseCase get() {
        return newInstance(this.couponActiveStateRepoProvider.get(), this.mainThreadProvider.get(), this.couponCardDataItemFactoryProvider.get());
    }
}
