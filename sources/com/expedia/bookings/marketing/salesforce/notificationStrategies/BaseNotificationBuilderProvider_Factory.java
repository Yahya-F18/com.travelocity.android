package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.marketing.salesforce.SalesforceContentIntentBuilder;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BaseNotificationBuilderProvider_Factory implements InterfaceC86007c<BaseNotificationBuilderProvider> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<SalesforceContentIntentBuilder> contentIntentBuilderProvider;
    private final InterfaceC83974a<NotificationManagerWrapper> notificationManagerWrapperProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public BaseNotificationBuilderProvider_Factory(InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<NotificationManagerWrapper> interfaceC83974a3, InterfaceC83974a<SalesforceContentIntentBuilder> interfaceC83974a4) {
        this.bucketingUtilProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.notificationManagerWrapperProvider = interfaceC83974a3;
        this.contentIntentBuilderProvider = interfaceC83974a4;
    }

    public static BaseNotificationBuilderProvider_Factory create(InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<NotificationManagerWrapper> interfaceC83974a3, InterfaceC83974a<SalesforceContentIntentBuilder> interfaceC83974a4) {
        return new BaseNotificationBuilderProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static BaseNotificationBuilderProvider newInstance(CommunicationCenterBucketingUtil communicationCenterBucketingUtil, StringSource stringSource, NotificationManagerWrapper notificationManagerWrapper, SalesforceContentIntentBuilder salesforceContentIntentBuilder) {
        return new BaseNotificationBuilderProvider(communicationCenterBucketingUtil, stringSource, notificationManagerWrapper, salesforceContentIntentBuilder);
    }

    @Override // xt3.InterfaceC83974a
    public BaseNotificationBuilderProvider get() {
        return newInstance(this.bucketingUtilProvider.get(), this.stringSourceProvider.get(), this.notificationManagerWrapperProvider.get(), this.contentIntentBuilderProvider.get());
    }
}
