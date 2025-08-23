package com.expedia.bookings.notification;

import com.expedia.bookings.itin.tripstore.utils.NotificationTripObserverUtil;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class NotificationReceiver_MembersInjector implements InterfaceC53110b<NotificationReceiver> {
    private final InterfaceC83974a<NotificationBuilder> notificationBuilderProvider;
    private final InterfaceC83974a<INotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<NotificationTripObserverUtil> notificationTripObserverUtilProvider;
    private final InterfaceC83974a<NotifierProvider> notifierProvider;
    private final InterfaceC83974a<NotificationValidator> validatorProvider;

    public NotificationReceiver_MembersInjector(InterfaceC83974a<INotificationManager> interfaceC83974a, InterfaceC83974a<NotificationBuilder> interfaceC83974a2, InterfaceC83974a<NotifierProvider> interfaceC83974a3, InterfaceC83974a<NotificationValidator> interfaceC83974a4, InterfaceC83974a<NotificationTripObserverUtil> interfaceC83974a5) {
        this.notificationManagerProvider = interfaceC83974a;
        this.notificationBuilderProvider = interfaceC83974a2;
        this.notifierProvider = interfaceC83974a3;
        this.validatorProvider = interfaceC83974a4;
        this.notificationTripObserverUtilProvider = interfaceC83974a5;
    }

    public static InterfaceC53110b<NotificationReceiver> create(InterfaceC83974a<INotificationManager> interfaceC83974a, InterfaceC83974a<NotificationBuilder> interfaceC83974a2, InterfaceC83974a<NotifierProvider> interfaceC83974a3, InterfaceC83974a<NotificationValidator> interfaceC83974a4, InterfaceC83974a<NotificationTripObserverUtil> interfaceC83974a5) {
        return new NotificationReceiver_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static void injectNotificationBuilder(NotificationReceiver notificationReceiver, NotificationBuilder notificationBuilder) {
        notificationReceiver.notificationBuilder = notificationBuilder;
    }

    public static void injectNotificationManager(NotificationReceiver notificationReceiver, INotificationManager iNotificationManager) {
        notificationReceiver.notificationManager = iNotificationManager;
    }

    public static void injectNotificationTripObserverUtil(NotificationReceiver notificationReceiver, NotificationTripObserverUtil notificationTripObserverUtil) {
        notificationReceiver.notificationTripObserverUtil = notificationTripObserverUtil;
    }

    public static void injectNotifierProvider(NotificationReceiver notificationReceiver, NotifierProvider notifierProvider) {
        notificationReceiver.notifierProvider = notifierProvider;
    }

    public static void injectValidator(NotificationReceiver notificationReceiver, NotificationValidator notificationValidator) {
        notificationReceiver.validator = notificationValidator;
    }

    public void injectMembers(NotificationReceiver notificationReceiver) {
        injectNotificationManager(notificationReceiver, this.notificationManagerProvider.get());
        injectNotificationBuilder(notificationReceiver, this.notificationBuilderProvider.get());
        injectNotifierProvider(notificationReceiver, this.notifierProvider.get());
        injectValidator(notificationReceiver, this.validatorProvider.get());
        injectNotificationTripObserverUtil(notificationReceiver, this.notificationTripObserverUtilProvider.get());
    }
}
