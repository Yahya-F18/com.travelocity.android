package com.expedia.bookings.storefront.messagingcard;

import com.expedia.bookings.data.couponcredits.SDUICouponAndCredits;
import com.expedia.bookings.services.EGRepo;
import com.expedia.bookings.storefront.coupon.CouponCardItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CouponCardItemProviderImpl_Factory implements InterfaceC86007c<CouponCardItemProviderImpl> {
    private final InterfaceC83974a<EGRepo<String, SDUICouponAndCredits>> couponAndCreditsRepoProvider;
    private final InterfaceC83974a<CouponCardItemFactory> couponCardItemFactoryProvider;

    public CouponCardItemProviderImpl_Factory(InterfaceC83974a<EGRepo<String, SDUICouponAndCredits>> interfaceC83974a, InterfaceC83974a<CouponCardItemFactory> interfaceC83974a2) {
        this.couponAndCreditsRepoProvider = interfaceC83974a;
        this.couponCardItemFactoryProvider = interfaceC83974a2;
    }

    public static CouponCardItemProviderImpl_Factory create(InterfaceC83974a<EGRepo<String, SDUICouponAndCredits>> interfaceC83974a, InterfaceC83974a<CouponCardItemFactory> interfaceC83974a2) {
        return new CouponCardItemProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CouponCardItemProviderImpl newInstance(EGRepo<String, SDUICouponAndCredits> eGRepo, CouponCardItemFactory couponCardItemFactory) {
        return new CouponCardItemProviderImpl(eGRepo, couponCardItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public CouponCardItemProviderImpl get() {
        return newInstance(this.couponAndCreditsRepoProvider.get(), this.couponCardItemFactoryProvider.get());
    }
}
