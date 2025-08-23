package com.expedia.bookings.dagger.tags;

import com.expedia.hotels.utils.HotelPDPBannerHelper;
import com.expedia.hotels.utils.HotelPDPBannerHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_HotelPdpBannerProviderFactory implements InterfaceC86007c<HotelPDPBannerHelper> {
    private final InterfaceC83974a<HotelPDPBannerHelperImpl> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_HotelPdpBannerProviderFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<HotelPDPBannerHelperImpl> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_HotelPdpBannerProviderFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<HotelPDPBannerHelperImpl> interfaceC83974a) {
        return new ScreenShotDetectorModule_HotelPdpBannerProviderFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static HotelPDPBannerHelper hotelPdpBannerProvider(ScreenShotDetectorModule screenShotDetectorModule, HotelPDPBannerHelperImpl hotelPDPBannerHelperImpl) {
        return (HotelPDPBannerHelper) C86010f.m270122e(screenShotDetectorModule.hotelPdpBannerProvider(hotelPDPBannerHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public HotelPDPBannerHelper get() {
        return hotelPdpBannerProvider(this.module, this.implProvider.get());
    }
}
