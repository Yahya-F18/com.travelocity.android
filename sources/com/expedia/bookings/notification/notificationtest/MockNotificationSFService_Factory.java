package com.expedia.bookings.notification.notificationtest;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MockNotificationSFService_Factory implements InterfaceC86007c<MockNotificationSFService> {
    private final InterfaceC83974a<NotificationInterceptorSF> interceptorProvider;

    public MockNotificationSFService_Factory(InterfaceC83974a<NotificationInterceptorSF> interfaceC83974a) {
        this.interceptorProvider = interfaceC83974a;
    }

    public static MockNotificationSFService_Factory create(InterfaceC83974a<NotificationInterceptorSF> interfaceC83974a) {
        return new MockNotificationSFService_Factory(interfaceC83974a);
    }

    public static MockNotificationSFService newInstance(NotificationInterceptorSF notificationInterceptorSF) {
        return new MockNotificationSFService(notificationInterceptorSF);
    }

    @Override // xt3.InterfaceC83974a
    public MockNotificationSFService get() {
        return newInstance(this.interceptorProvider.get());
    }
}
