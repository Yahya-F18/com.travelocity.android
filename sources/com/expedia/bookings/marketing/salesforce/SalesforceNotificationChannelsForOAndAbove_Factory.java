package com.expedia.bookings.marketing.salesforce;

import android.app.NotificationManager;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SalesforceNotificationChannelsForOAndAbove_Factory implements InterfaceC86007c<SalesforceNotificationChannelsForOAndAbove> {
    private final InterfaceC83974a<NotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SalesforceNotificationChannelsForOAndAbove_Factory(InterfaceC83974a<NotificationManager> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.notificationManagerProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static SalesforceNotificationChannelsForOAndAbove_Factory create(InterfaceC83974a<NotificationManager> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new SalesforceNotificationChannelsForOAndAbove_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SalesforceNotificationChannelsForOAndAbove newInstance(NotificationManager notificationManager, StringSource stringSource) {
        return new SalesforceNotificationChannelsForOAndAbove(notificationManager, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceNotificationChannelsForOAndAbove get() {
        return newInstance(this.notificationManagerProvider.get(), this.stringSourceProvider.get());
    }
}
