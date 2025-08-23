package com.expedia.bookings.hotel;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelInfositeSharePreviewHelperImpl_Factory implements InterfaceC86007c<HotelInfositeSharePreviewHelperImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public HotelInfositeSharePreviewHelperImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.brandNameProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static HotelInfositeSharePreviewHelperImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new HotelInfositeSharePreviewHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static HotelInfositeSharePreviewHelperImpl newInstance(BrandNameProvider brandNameProvider, TnLEvaluator tnLEvaluator) {
        return new HotelInfositeSharePreviewHelperImpl(brandNameProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public HotelInfositeSharePreviewHelperImpl get() {
        return newInstance(this.brandNameProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
