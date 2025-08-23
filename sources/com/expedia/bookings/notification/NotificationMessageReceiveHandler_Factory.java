package com.expedia.bookings.notification;

import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.firebasepush.PushNotificationsByFirebase;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationMessageReceiveHandler_Factory implements InterfaceC86007c<NotificationMessageReceiveHandler> {
    private final InterfaceC83974a<EntryPointTracker> entryPointTrackerProvider;
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigurationProvider;
    private final InterfaceC83974a<INotificationUtils> notificationUtilsProvider;
    private final InterfaceC83974a<PushNotificationsByFirebase> pushNotificationsByFirebaseProvider;
    private final InterfaceC83974a<PushNotificationsBySalesforceSource> pushNotificationsBySalesforceSourceProvider;
    private final InterfaceC83974a<SalesforceNotificationValidator> salesforceNotificationValidatorProvider;

    public NotificationMessageReceiveHandler_Factory(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2, InterfaceC83974a<PushNotificationsByFirebase> interfaceC83974a3, InterfaceC83974a<INotificationUtils> interfaceC83974a4, InterfaceC83974a<SalesforceNotificationValidator> interfaceC83974a5, InterfaceC83974a<EntryPointTracker> interfaceC83974a6) {
        this.pushNotificationsBySalesforceSourceProvider = interfaceC83974a;
        this.featureConfigurationProvider = interfaceC83974a2;
        this.pushNotificationsByFirebaseProvider = interfaceC83974a3;
        this.notificationUtilsProvider = interfaceC83974a4;
        this.salesforceNotificationValidatorProvider = interfaceC83974a5;
        this.entryPointTrackerProvider = interfaceC83974a6;
    }

    public static NotificationMessageReceiveHandler_Factory create(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2, InterfaceC83974a<PushNotificationsByFirebase> interfaceC83974a3, InterfaceC83974a<INotificationUtils> interfaceC83974a4, InterfaceC83974a<SalesforceNotificationValidator> interfaceC83974a5, InterfaceC83974a<EntryPointTracker> interfaceC83974a6) {
        return new NotificationMessageReceiveHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static NotificationMessageReceiveHandler newInstance(PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, PushNotificationsByFirebase pushNotificationsByFirebase, INotificationUtils iNotificationUtils, SalesforceNotificationValidator salesforceNotificationValidator, EntryPointTracker entryPointTracker) {
        return new NotificationMessageReceiveHandler(pushNotificationsBySalesforceSource, baseFeatureConfigurationInterface, pushNotificationsByFirebase, iNotificationUtils, salesforceNotificationValidator, entryPointTracker);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationMessageReceiveHandler get() {
        return newInstance(this.pushNotificationsBySalesforceSourceProvider.get(), this.featureConfigurationProvider.get(), this.pushNotificationsByFirebaseProvider.get(), this.notificationUtilsProvider.get(), this.salesforceNotificationValidatorProvider.get(), this.entryPointTrackerProvider.get());
    }
}
