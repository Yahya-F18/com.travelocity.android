package com.expedia.bookings.notification;

import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.marketing.carnival.PushDeeplinkCreator;
import com.expedia.bookings.services.ClientLogServices;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.NotificationTrackingUtils;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationSettingsAndTrackingUtils_Factory implements InterfaceC86007c<NotificationSettingsAndTrackingUtils> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<ClientLogServices> clientLogServicesProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> communicationCenterTrackingProvider;
    private final InterfaceC83974a<PushNotificationPersistenceSource> ncPersistenceSourceProvider;
    private final InterfaceC83974a<NotificationTrackingUtils> notificationTrackingUtilsProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<PushDeeplinkCreator> pushDeeplinkCreatorProvider;
    private final InterfaceC83974a<PushNotificationsBySalesforceSource> pushNotificationsBySalesforceSourceProvider;
    private final InterfaceC83974a<StorageSource> storageSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public NotificationSettingsAndTrackingUtils_Factory(InterfaceC83974a<StorageSource> interfaceC83974a, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a4, InterfaceC83974a<NotificationTrackingUtils> interfaceC83974a5, InterfaceC83974a<PushDeeplinkCreator> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<ClientLogServices> interfaceC83974a8, InterfaceC83974a<PointOfSaleSource> interfaceC83974a9, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a12) {
        this.storageSourceProvider = interfaceC83974a;
        this.permissionsCheckSourceProvider = interfaceC83974a2;
        this.bucketingUtilProvider = interfaceC83974a3;
        this.ncPersistenceSourceProvider = interfaceC83974a4;
        this.notificationTrackingUtilsProvider = interfaceC83974a5;
        this.pushDeeplinkCreatorProvider = interfaceC83974a6;
        this.stringSourceProvider = interfaceC83974a7;
        this.clientLogServicesProvider = interfaceC83974a8;
        this.posSourceProvider = interfaceC83974a9;
        this.communicationCenterTrackingProvider = interfaceC83974a10;
        this.tnLEvaluatorProvider = interfaceC83974a11;
        this.pushNotificationsBySalesforceSourceProvider = interfaceC83974a12;
    }

    public static NotificationSettingsAndTrackingUtils_Factory create(InterfaceC83974a<StorageSource> interfaceC83974a, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a4, InterfaceC83974a<NotificationTrackingUtils> interfaceC83974a5, InterfaceC83974a<PushDeeplinkCreator> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<ClientLogServices> interfaceC83974a8, InterfaceC83974a<PointOfSaleSource> interfaceC83974a9, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11, InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a12) {
        return new NotificationSettingsAndTrackingUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12);
    }

    public static NotificationSettingsAndTrackingUtils newInstance(StorageSource storageSource, PermissionsCheckSource permissionsCheckSource, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, PushNotificationPersistenceSource pushNotificationPersistenceSource, NotificationTrackingUtils notificationTrackingUtils, PushDeeplinkCreator pushDeeplinkCreator, StringSource stringSource, ClientLogServices clientLogServices, PointOfSaleSource pointOfSaleSource, CommunicationCenterTracking communicationCenterTracking, TnLEvaluator tnLEvaluator, PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource) {
        return new NotificationSettingsAndTrackingUtils(storageSource, permissionsCheckSource, communicationCenterBucketingUtil, pushNotificationPersistenceSource, notificationTrackingUtils, pushDeeplinkCreator, stringSource, clientLogServices, pointOfSaleSource, communicationCenterTracking, tnLEvaluator, pushNotificationsBySalesforceSource);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationSettingsAndTrackingUtils get() {
        return newInstance(this.storageSourceProvider.get(), this.permissionsCheckSourceProvider.get(), this.bucketingUtilProvider.get(), this.ncPersistenceSourceProvider.get(), this.notificationTrackingUtilsProvider.get(), this.pushDeeplinkCreatorProvider.get(), this.stringSourceProvider.get(), this.clientLogServicesProvider.get(), this.posSourceProvider.get(), this.communicationCenterTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.pushNotificationsBySalesforceSourceProvider.get());
    }
}
