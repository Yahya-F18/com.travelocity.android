package com.expedia.communications.p109vm;

import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.CommunicationCenterService;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import com.expedia.communications.util.CommunicationCenterChannel;
import com.expedia.communications.util.OptionalContextInputSource;
import com.expedia.communications.util.PushNotificationsEnableChecker;
import sz2.InterfaceC71247a;
import ur1.InterfaceC76256c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterViewModelImpl_Factory implements InterfaceC86007c<CommunicationCenterViewModelImpl> {
    private final InterfaceC83974a<InterfaceC76256c> actionHandlerProvider;
    private final InterfaceC83974a<CommunicationCenterAppContextSource> appContextSourceProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<PushNotificationPersistenceSource> ccPersistenceSourceProvider;
    private final InterfaceC83974a<CommunicationCenterChannel> channelProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> communicationCenterBucketingUtilProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> communicationCenterTrackingProvider;
    private final InterfaceC83974a<CommunicationCenterConversationActionHandler> conversationDetailActionHandlerImplProvider;
    private final InterfaceC83974a<InterfaceC71247a> notifPermissionHelperProvider;
    private final InterfaceC83974a<OptionalContextInputSource> optionalContextInputProvider;
    private final InterfaceC83974a<PushNotificationsEnableChecker> pushNotificationsEnableCheckerProvider;
    private final InterfaceC83974a<CommunicationCenterService> serviceProvider;

    public CommunicationCenterViewModelImpl_Factory(InterfaceC83974a<CommunicationCenterChannel> interfaceC83974a, InterfaceC83974a<InterfaceC76256c> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a4, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a5, InterfaceC83974a<InterfaceC71247a> interfaceC83974a6, InterfaceC83974a<OptionalContextInputSource> interfaceC83974a7, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a8, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a9, InterfaceC83974a<CommunicationCenterService> interfaceC83974a10, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a11, InterfaceC83974a<BrandNameSource> interfaceC83974a12) {
        this.channelProvider = interfaceC83974a;
        this.actionHandlerProvider = interfaceC83974a2;
        this.appContextSourceProvider = interfaceC83974a3;
        this.pushNotificationsEnableCheckerProvider = interfaceC83974a4;
        this.ccPersistenceSourceProvider = interfaceC83974a5;
        this.notifPermissionHelperProvider = interfaceC83974a6;
        this.optionalContextInputProvider = interfaceC83974a7;
        this.communicationCenterTrackingProvider = interfaceC83974a8;
        this.communicationCenterBucketingUtilProvider = interfaceC83974a9;
        this.serviceProvider = interfaceC83974a10;
        this.conversationDetailActionHandlerImplProvider = interfaceC83974a11;
        this.brandNameSourceProvider = interfaceC83974a12;
    }

    public static CommunicationCenterViewModelImpl_Factory create(InterfaceC83974a<CommunicationCenterChannel> interfaceC83974a, InterfaceC83974a<InterfaceC76256c> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a4, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a5, InterfaceC83974a<InterfaceC71247a> interfaceC83974a6, InterfaceC83974a<OptionalContextInputSource> interfaceC83974a7, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a8, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a9, InterfaceC83974a<CommunicationCenterService> interfaceC83974a10, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a11, InterfaceC83974a<BrandNameSource> interfaceC83974a12) {
        return new CommunicationCenterViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12);
    }

    public static CommunicationCenterViewModelImpl newInstance(CommunicationCenterChannel communicationCenterChannel, InterfaceC76256c interfaceC76256c, CommunicationCenterAppContextSource communicationCenterAppContextSource, PushNotificationsEnableChecker pushNotificationsEnableChecker, PushNotificationPersistenceSource pushNotificationPersistenceSource, InterfaceC71247a interfaceC71247a, OptionalContextInputSource optionalContextInputSource, CommunicationCenterTracking communicationCenterTracking, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, CommunicationCenterService communicationCenterService, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, BrandNameSource brandNameSource) {
        return new CommunicationCenterViewModelImpl(communicationCenterChannel, interfaceC76256c, communicationCenterAppContextSource, pushNotificationsEnableChecker, pushNotificationPersistenceSource, interfaceC71247a, optionalContextInputSource, communicationCenterTracking, communicationCenterBucketingUtil, communicationCenterService, communicationCenterConversationActionHandler, brandNameSource);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterViewModelImpl get() {
        return newInstance(this.channelProvider.get(), this.actionHandlerProvider.get(), this.appContextSourceProvider.get(), this.pushNotificationsEnableCheckerProvider.get(), this.ccPersistenceSourceProvider.get(), this.notifPermissionHelperProvider.get(), this.optionalContextInputProvider.get(), this.communicationCenterTrackingProvider.get(), this.communicationCenterBucketingUtilProvider.get(), this.serviceProvider.get(), this.conversationDetailActionHandlerImplProvider.get(), this.brandNameSourceProvider.get());
    }
}
