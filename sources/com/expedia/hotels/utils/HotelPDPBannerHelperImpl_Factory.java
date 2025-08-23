package com.expedia.hotels.utils;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelPDPBannerHelperImpl_Factory implements InterfaceC86007c<HotelPDPBannerHelperImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public HotelPDPBannerHelperImpl_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.buildConfigProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static HotelPDPBannerHelperImpl_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new HotelPDPBannerHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static HotelPDPBannerHelperImpl newInstance(BuildConfigProvider buildConfigProvider, TnLEvaluator tnLEvaluator) {
        return new HotelPDPBannerHelperImpl(buildConfigProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public HotelPDPBannerHelperImpl get() {
        return newInstance(this.buildConfigProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
