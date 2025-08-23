package com.expedia.shopping.flights.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_Companion_ProvideNotificationManagerCompatFactory implements InterfaceC86007c<NotificationManagerCompatSource> {
    private final InterfaceC83974a<Context> contextProvider;

    public FlightModule_Companion_ProvideNotificationManagerCompatFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static FlightModule_Companion_ProvideNotificationManagerCompatFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new FlightModule_Companion_ProvideNotificationManagerCompatFactory(interfaceC83974a);
    }

    public static NotificationManagerCompatSource provideNotificationManagerCompat(Context context) {
        return (NotificationManagerCompatSource) C86010f.m270122e(FlightModule.INSTANCE.provideNotificationManagerCompat(context));
    }

    @Override // xt3.InterfaceC83974a
    public NotificationManagerCompatSource get() {
        return provideNotificationManagerCompat(this.contextProvider.get());
    }
}
