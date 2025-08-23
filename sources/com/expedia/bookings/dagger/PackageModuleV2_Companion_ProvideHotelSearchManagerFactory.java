package com.expedia.bookings.dagger;

import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.hotels.utils.HotelSearchManager;
import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvideHotelSearchManagerFactory implements InterfaceC86007c<HotelSearchManager> {
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> customerNotificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;

    public PackageModuleV2_Companion_ProvideHotelSearchManagerFactory(InterfaceC83974a<NotificationSpinnerService> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2) {
        this.notificationSpinnerServiceProvider = interfaceC83974a;
        this.customerNotificationOptionalContextSubjectProvider = interfaceC83974a2;
    }

    public static PackageModuleV2_Companion_ProvideHotelSearchManagerFactory create(InterfaceC83974a<NotificationSpinnerService> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2) {
        return new PackageModuleV2_Companion_ProvideHotelSearchManagerFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static HotelSearchManager provideHotelSearchManager(NotificationSpinnerService notificationSpinnerService, C78331a<NotificationOptionalContextInput> c78331a) {
        return (HotelSearchManager) C86010f.m270122e(PackageModuleV2.INSTANCE.provideHotelSearchManager(notificationSpinnerService, c78331a));
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchManager get() {
        return provideHotelSearchManager(this.notificationSpinnerServiceProvider.get(), this.customerNotificationOptionalContextSubjectProvider.get());
    }
}
