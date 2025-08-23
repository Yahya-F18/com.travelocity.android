package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.coupon.CouponCardDataItemFactory;
import com.expedia.bookings.launch.coupon.CouponCardDataItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesCouponCardViewModelFactoryFactory implements InterfaceC86007c<CouponCardDataItemFactory> {
    private final InterfaceC83974a<CouponCardDataItemFactoryImpl> implProvider;

    public AppModule_ProvidesCouponCardViewModelFactoryFactory(InterfaceC83974a<CouponCardDataItemFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesCouponCardViewModelFactoryFactory create(InterfaceC83974a<CouponCardDataItemFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvidesCouponCardViewModelFactoryFactory(interfaceC83974a);
    }

    public static CouponCardDataItemFactory providesCouponCardViewModelFactory(CouponCardDataItemFactoryImpl couponCardDataItemFactoryImpl) {
        return (CouponCardDataItemFactory) C86010f.m270122e(AppModule.INSTANCE.providesCouponCardViewModelFactory(couponCardDataItemFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CouponCardDataItemFactory get() {
        return providesCouponCardViewModelFactory(this.implProvider.get());
    }
}
