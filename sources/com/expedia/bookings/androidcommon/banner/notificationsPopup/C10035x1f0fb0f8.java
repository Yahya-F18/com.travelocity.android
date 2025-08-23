package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import kotlin.jvm.functions.Function5;
import om.CustomerNotificationPhrase;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupModule_ProvideNotificationsPopupTravelAlertViewModelFactoryFactory */
/* loaded from: classes3.dex */
public final class C10035x1f0fb0f8 implements InterfaceC86007c<Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel>> {
    private final InterfaceC83974a<NotificationsPopupActivity> activityProvider;
    private final NotificationsPopupModule module;
    private final InterfaceC83974a<ShoppingCustomerNotificationTracking> trackingProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public C10035x1f0fb0f8(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<ShoppingCustomerNotificationTracking> interfaceC83974a2, InterfaceC83974a<NotificationsPopupActivity> interfaceC83974a3) {
        this.module = notificationsPopupModule;
        this.webViewLauncherProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
        this.activityProvider = interfaceC83974a3;
    }

    public static C10035x1f0fb0f8 create(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<ShoppingCustomerNotificationTracking> interfaceC83974a2, InterfaceC83974a<NotificationsPopupActivity> interfaceC83974a3) {
        return new C10035x1f0fb0f8(notificationsPopupModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel> provideNotificationsPopupTravelAlertViewModelFactory(NotificationsPopupModule notificationsPopupModule, EGWebViewLauncher eGWebViewLauncher, ShoppingCustomerNotificationTracking shoppingCustomerNotificationTracking, NotificationsPopupActivity notificationsPopupActivity) {
        return (Function5) C86010f.m270122e(notificationsPopupModule.provideNotificationsPopupTravelAlertViewModelFactory(eGWebViewLauncher, shoppingCustomerNotificationTracking, notificationsPopupActivity));
    }

    @Override // xt3.InterfaceC83974a
    public Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel> get() {
        return provideNotificationsPopupTravelAlertViewModelFactory(this.module, this.webViewLauncherProvider.get(), this.trackingProvider.get(), this.activityProvider.get());
    }
}
