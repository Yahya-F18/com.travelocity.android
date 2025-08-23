package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import com.google.gson.C19427e;
import om.CustomerNotification;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NotificationsPopupModule_ProvideNotificationPartsFactory implements InterfaceC86007c<CustomerNotification> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<String> jsonProvider;
    private final NotificationsPopupModule module;

    public NotificationsPopupModule_ProvideNotificationPartsFactory(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2) {
        this.module = notificationsPopupModule;
        this.gsonProvider = interfaceC83974a;
        this.jsonProvider = interfaceC83974a2;
    }

    public static NotificationsPopupModule_ProvideNotificationPartsFactory create(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2) {
        return new NotificationsPopupModule_ProvideNotificationPartsFactory(notificationsPopupModule, interfaceC83974a, interfaceC83974a2);
    }

    public static CustomerNotification provideNotificationParts(NotificationsPopupModule notificationsPopupModule, C19427e c19427e, String str) {
        return (CustomerNotification) C86010f.m270122e(notificationsPopupModule.provideNotificationParts(c19427e, str));
    }

    @Override // xt3.InterfaceC83974a
    public CustomerNotification get() {
        return provideNotificationParts(this.module, this.gsonProvider.get(), this.jsonProvider.get());
    }
}
