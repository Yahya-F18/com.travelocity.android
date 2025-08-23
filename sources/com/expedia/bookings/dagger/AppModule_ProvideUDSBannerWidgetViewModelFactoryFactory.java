package com.expedia.bookings.dagger;

import bg.InlineNotification;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import com.google.gson.C19427e;
import kotlin.jvm.functions.Function1;
import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUDSBannerWidgetViewModelFactoryFactory implements InterfaceC86007c<Function1<InlineNotification, UDSBannerWidgetViewModel>> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;
    private final InterfaceC83974a<ShoppingCustomerNotificationTracking> notificationTrackingProvider;

    public AppModule_ProvideUDSBannerWidgetViewModelFactoryFactory(InterfaceC83974a<ShoppingCustomerNotificationTracking> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a3, InterfaceC83974a<C19427e> interfaceC83974a4) {
        this.notificationTrackingProvider = interfaceC83974a;
        this.notificationOptionalContextSubjectProvider = interfaceC83974a2;
        this.notificationSpinnerServiceProvider = interfaceC83974a3;
        this.gsonProvider = interfaceC83974a4;
    }

    public static AppModule_ProvideUDSBannerWidgetViewModelFactoryFactory create(InterfaceC83974a<ShoppingCustomerNotificationTracking> interfaceC83974a, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a2, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a3, InterfaceC83974a<C19427e> interfaceC83974a4) {
        return new AppModule_ProvideUDSBannerWidgetViewModelFactoryFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static Function1<InlineNotification, UDSBannerWidgetViewModel> provideUDSBannerWidgetViewModelFactory(ShoppingCustomerNotificationTracking shoppingCustomerNotificationTracking, C78331a<NotificationOptionalContextInput> c78331a, NotificationSpinnerService notificationSpinnerService, C19427e c19427e) {
        return (Function1) C86010f.m270122e(AppModule.INSTANCE.provideUDSBannerWidgetViewModelFactory(shoppingCustomerNotificationTracking, c78331a, notificationSpinnerService, c19427e));
    }

    @Override // xt3.InterfaceC83974a
    public Function1<InlineNotification, UDSBannerWidgetViewModel> get() {
        return provideUDSBannerWidgetViewModelFactory(this.notificationTrackingProvider.get(), this.notificationOptionalContextSubjectProvider.get(), this.notificationSpinnerServiceProvider.get(), this.gsonProvider.get());
    }
}
