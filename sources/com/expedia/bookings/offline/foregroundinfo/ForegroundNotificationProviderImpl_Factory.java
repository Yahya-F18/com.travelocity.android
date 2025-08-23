package com.expedia.bookings.offline.foregroundinfo;

import android.app.NotificationManager;
import android.content.Context;
import com.expedia.bookings.launch.NotificationChannelProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ForegroundNotificationProviderImpl_Factory implements InterfaceC86007c<ForegroundNotificationProviderImpl> {
    private final InterfaceC83974a<Context> appContextProvider;
    private final InterfaceC83974a<NotificationChannelProvider> channelProvider;
    private final InterfaceC83974a<NotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<Integer> sdkVersionProvider;

    public ForegroundNotificationProviderImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<NotificationChannelProvider> interfaceC83974a2, InterfaceC83974a<NotificationManager> interfaceC83974a3, InterfaceC83974a<Integer> interfaceC83974a4) {
        this.appContextProvider = interfaceC83974a;
        this.channelProvider = interfaceC83974a2;
        this.notificationManagerProvider = interfaceC83974a3;
        this.sdkVersionProvider = interfaceC83974a4;
    }

    public static ForegroundNotificationProviderImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<NotificationChannelProvider> interfaceC83974a2, InterfaceC83974a<NotificationManager> interfaceC83974a3, InterfaceC83974a<Integer> interfaceC83974a4) {
        return new ForegroundNotificationProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ForegroundNotificationProviderImpl newInstance(Context context, NotificationChannelProvider notificationChannelProvider, NotificationManager notificationManager, int i14) {
        return new ForegroundNotificationProviderImpl(context, notificationChannelProvider, notificationManager, i14);
    }

    @Override // xt3.InterfaceC83974a
    public ForegroundNotificationProviderImpl get() {
        return newInstance(this.appContextProvider.get(), this.channelProvider.get(), this.notificationManagerProvider.get(), this.sdkVersionProvider.get().intValue());
    }
}
