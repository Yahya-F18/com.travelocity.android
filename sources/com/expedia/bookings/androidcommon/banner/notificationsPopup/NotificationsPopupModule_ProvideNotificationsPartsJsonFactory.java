package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NotificationsPopupModule_ProvideNotificationsPartsJsonFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<NotificationsPopupActivity> activityProvider;
    private final NotificationsPopupModule module;

    public NotificationsPopupModule_ProvideNotificationsPartsJsonFactory(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<NotificationsPopupActivity> interfaceC83974a) {
        this.module = notificationsPopupModule;
        this.activityProvider = interfaceC83974a;
    }

    public static NotificationsPopupModule_ProvideNotificationsPartsJsonFactory create(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<NotificationsPopupActivity> interfaceC83974a) {
        return new NotificationsPopupModule_ProvideNotificationsPartsJsonFactory(notificationsPopupModule, interfaceC83974a);
    }

    public static String provideNotificationsPartsJson(NotificationsPopupModule notificationsPopupModule, NotificationsPopupActivity notificationsPopupActivity) {
        return notificationsPopupModule.provideNotificationsPartsJson(notificationsPopupActivity);
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideNotificationsPartsJson(this.module, this.activityProvider.get());
    }
}
