package com.expedia.bookings.notification.notificationtest;

import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationMockTriggerUtil_Factory implements InterfaceC86007c<NotificationMockTriggerUtil> {
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<MockNotificationSFService> serviceSFProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public NotificationMockTriggerUtil_Factory(InterfaceC83974a<MockNotificationSFService> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        this.serviceSFProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.mainCoroutineDispatcherProvider = interfaceC83974a3;
        this.ioCoroutineDispatcherProvider = interfaceC83974a4;
    }

    public static NotificationMockTriggerUtil_Factory create(InterfaceC83974a<MockNotificationSFService> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        return new NotificationMockTriggerUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static NotificationMockTriggerUtil newInstance(MockNotificationSFService mockNotificationSFService, IBaseUserStateManager iBaseUserStateManager, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02) {
        return new NotificationMockTriggerUtil(mockNotificationSFService, iBaseUserStateManager, abstractC84087k0, abstractC84087k02);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationMockTriggerUtil get() {
        return newInstance(this.serviceSFProvider.get(), this.userStateManagerProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
