package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.widgetManager.HotelInfoSiteWidgetManager;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideInfoSiteWidgetManagerFactory implements InterfaceC86007c<InfoSiteWidgetManager> {
    private final InterfaceC83974a<HotelInfoSiteWidgetManager> infoSiteWidgetManagerProvider;
    private final HotelModule module;

    public HotelModule_ProvideInfoSiteWidgetManagerFactory(HotelModule hotelModule, InterfaceC83974a<HotelInfoSiteWidgetManager> interfaceC83974a) {
        this.module = hotelModule;
        this.infoSiteWidgetManagerProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideInfoSiteWidgetManagerFactory create(HotelModule hotelModule, InterfaceC83974a<HotelInfoSiteWidgetManager> interfaceC83974a) {
        return new HotelModule_ProvideInfoSiteWidgetManagerFactory(hotelModule, interfaceC83974a);
    }

    public static InfoSiteWidgetManager provideInfoSiteWidgetManager(HotelModule hotelModule, HotelInfoSiteWidgetManager hotelInfoSiteWidgetManager) {
        return (InfoSiteWidgetManager) C86010f.m270122e(hotelModule.provideInfoSiteWidgetManager(hotelInfoSiteWidgetManager));
    }

    @Override // xt3.InterfaceC83974a
    public InfoSiteWidgetManager get() {
        return provideInfoSiteWidgetManager(this.module, this.infoSiteWidgetManagerProvider.get());
    }
}
