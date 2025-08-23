package com.expedia.bookings.firebasepush;

import android.app.NotificationManager;
import android.content.Context;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.NotificationChannelProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PushNotificationsByFirebaseProvider_Factory implements InterfaceC86007c<PushNotificationsByFirebaseProvider> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<NotificationChannelProvider> channelProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<NotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<Integer> sdkVersionProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PushNotificationsByFirebaseProvider_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<NotificationManager> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<Integer> interfaceC83974a4, InterfaceC83974a<NotificationChannelProvider> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6) {
        this.contextProvider = interfaceC83974a;
        this.notificationManagerProvider = interfaceC83974a2;
        this.brandNameSourceProvider = interfaceC83974a3;
        this.sdkVersionProvider = interfaceC83974a4;
        this.channelProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
    }

    public static PushNotificationsByFirebaseProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<NotificationManager> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<Integer> interfaceC83974a4, InterfaceC83974a<NotificationChannelProvider> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6) {
        return new PushNotificationsByFirebaseProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static PushNotificationsByFirebaseProvider newInstance(Context context, NotificationManager notificationManager, BrandNameSource brandNameSource, int i14, NotificationChannelProvider notificationChannelProvider, StringSource stringSource) {
        return new PushNotificationsByFirebaseProvider(context, notificationManager, brandNameSource, i14, notificationChannelProvider, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsByFirebaseProvider get() {
        return newInstance(this.contextProvider.get(), this.notificationManagerProvider.get(), this.brandNameSourceProvider.get(), this.sdkVersionProvider.get().intValue(), this.channelProvider.get(), this.stringSourceProvider.get());
    }
}
