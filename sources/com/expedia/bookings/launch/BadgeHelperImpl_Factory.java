package com.expedia.bookings.launch;

import android.app.NotificationManager;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.util.SystemTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BadgeHelperImpl_Factory implements InterfaceC86007c<BadgeHelperImpl> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<NotificationChannelProvider> channelProvider;
    private final InterfaceC83974a<NotificationBuilderProvider> notificationBuilderProvider;
    private final InterfaceC83974a<NotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeSourceProvider;

    public BadgeHelperImpl_Factory(InterfaceC83974a<NotificationManager> interfaceC83974a, InterfaceC83974a<NotificationBuilderProvider> interfaceC83974a2, InterfaceC83974a<SystemTimeSource> interfaceC83974a3, InterfaceC83974a<NotificationChannelProvider> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<BrandNameSource> interfaceC83974a6, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a7) {
        this.notificationManagerProvider = interfaceC83974a;
        this.notificationBuilderProvider = interfaceC83974a2;
        this.systemTimeSourceProvider = interfaceC83974a3;
        this.channelProvider = interfaceC83974a4;
        this.stringSourceProvider = interfaceC83974a5;
        this.brandNameSourceProvider = interfaceC83974a6;
        this.bucketingUtilProvider = interfaceC83974a7;
    }

    public static BadgeHelperImpl_Factory create(InterfaceC83974a<NotificationManager> interfaceC83974a, InterfaceC83974a<NotificationBuilderProvider> interfaceC83974a2, InterfaceC83974a<SystemTimeSource> interfaceC83974a3, InterfaceC83974a<NotificationChannelProvider> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<BrandNameSource> interfaceC83974a6, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a7) {
        return new BadgeHelperImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static BadgeHelperImpl newInstance(NotificationManager notificationManager, NotificationBuilderProvider notificationBuilderProvider, SystemTimeSource systemTimeSource, NotificationChannelProvider notificationChannelProvider, StringSource stringSource, BrandNameSource brandNameSource, CommunicationCenterBucketingUtil communicationCenterBucketingUtil) {
        return new BadgeHelperImpl(notificationManager, notificationBuilderProvider, systemTimeSource, notificationChannelProvider, stringSource, brandNameSource, communicationCenterBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public BadgeHelperImpl get() {
        return newInstance(this.notificationManagerProvider.get(), this.notificationBuilderProvider.get(), this.systemTimeSourceProvider.get(), this.channelProvider.get(), this.stringSourceProvider.get(), this.brandNameSourceProvider.get(), this.bucketingUtilProvider.get());
    }
}
