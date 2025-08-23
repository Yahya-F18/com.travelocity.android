package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel;
import kotlin.jvm.functions.Function5;
import om.CustomerNotification;
import om.CustomerNotificationPhrase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NotificationsPopupActivityViewModel_Factory implements InterfaceC86007c<NotificationsPopupActivityViewModel> {
    private final InterfaceC83974a<CustomerNotification> notificationPartsProvider;
    private final InterfaceC83974a<Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel>> travelAlertViewModelFactoryProvider;

    public NotificationsPopupActivityViewModel_Factory(InterfaceC83974a<CustomerNotification> interfaceC83974a, InterfaceC83974a<Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel>> interfaceC83974a2) {
        this.notificationPartsProvider = interfaceC83974a;
        this.travelAlertViewModelFactoryProvider = interfaceC83974a2;
    }

    public static NotificationsPopupActivityViewModel_Factory create(InterfaceC83974a<CustomerNotification> interfaceC83974a, InterfaceC83974a<Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel>> interfaceC83974a2) {
        return new NotificationsPopupActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static NotificationsPopupActivityViewModel newInstance(CustomerNotification customerNotification, Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel> function5) {
        return new NotificationsPopupActivityViewModel(customerNotification, function5);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationsPopupActivityViewModel get() {
        return newInstance(this.notificationPartsProvider.get(), this.travelAlertViewModelFactoryProvider.get());
    }
}
