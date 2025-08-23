package com.expedia.bookings.dagger;

import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.hotels.utils.HotelSearchManager;
import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelSearchManagerFactory implements InterfaceC86007c<HotelSearchManager> {
    private final HotelModule module;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;

    public HotelModule_ProvideHotelSearchManagerFactory(HotelModule hotelModule, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2) {
        this.module = hotelModule;
        this.notificationSpinnerServiceProvider = interfaceC83974a;
        this.notificationOptionalContextSubjectProvider = interfaceC83974a2;
    }

    public static HotelModule_ProvideHotelSearchManagerFactory create(HotelModule hotelModule, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2) {
        return new HotelModule_ProvideHotelSearchManagerFactory(hotelModule, interfaceC83974a, interfaceC83974a2);
    }

    public static HotelSearchManager provideHotelSearchManager(HotelModule hotelModule, NotificationSpinnerService notificationSpinnerService, C78331a<NotificationOptionalContextInput> c78331a) {
        return (HotelSearchManager) C86010f.m270122e(hotelModule.provideHotelSearchManager(notificationSpinnerService, c78331a));
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchManager get() {
        return provideHotelSearchManager(this.module, this.notificationSpinnerServiceProvider.get(), this.notificationOptionalContextSubjectProvider.get());
    }
}
