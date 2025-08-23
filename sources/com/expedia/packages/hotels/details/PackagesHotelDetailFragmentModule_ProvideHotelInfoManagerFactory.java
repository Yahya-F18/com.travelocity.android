package com.expedia.packages.hotels.details;

import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.hotels.utils.HotelInfoManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelDetailFragmentModule_ProvideHotelInfoManagerFactory implements InterfaceC86007c<HotelInfoManager> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<IHotelServices> hotelServicesProvider;
    private final PackagesHotelDetailFragmentModule module;
    private final InterfaceC83974a<UISPrimeMergeInterceptor> uisPrimeMergeTraceIdInterceptorProvider;

    public PackagesHotelDetailFragmentModule_ProvideHotelInfoManagerFactory(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<IHotelServices> interfaceC83974a, InterfaceC83974a<UISPrimeMergeInterceptor> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.module = packagesHotelDetailFragmentModule;
        this.hotelServicesProvider = interfaceC83974a;
        this.uisPrimeMergeTraceIdInterceptorProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static PackagesHotelDetailFragmentModule_ProvideHotelInfoManagerFactory create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<IHotelServices> interfaceC83974a, InterfaceC83974a<UISPrimeMergeInterceptor> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new PackagesHotelDetailFragmentModule_ProvideHotelInfoManagerFactory(packagesHotelDetailFragmentModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelInfoManager provideHotelInfoManager(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, IHotelServices iHotelServices, UISPrimeMergeInterceptor uISPrimeMergeInterceptor, BexApiContextInputProvider bexApiContextInputProvider) {
        return (HotelInfoManager) C86010f.m270122e(packagesHotelDetailFragmentModule.provideHotelInfoManager(iHotelServices, uISPrimeMergeInterceptor, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public HotelInfoManager get() {
        return provideHotelInfoManager(this.module, this.hotelServicesProvider.get(), this.uisPrimeMergeTraceIdInterceptorProvider.get(), this.contextInputProvider.get());
    }
}
