package com.expedia.profile.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UPContextModule_ProvideUniversalProfileNotificationFactory implements InterfaceC86007c<NotificationManagerCompatProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final UPContextModule module;

    public UPContextModule_ProvideUniversalProfileNotificationFactory(UPContextModule uPContextModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = uPContextModule;
        this.contextProvider = interfaceC83974a;
    }

    public static UPContextModule_ProvideUniversalProfileNotificationFactory create(UPContextModule uPContextModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new UPContextModule_ProvideUniversalProfileNotificationFactory(uPContextModule, interfaceC83974a);
    }

    public static NotificationManagerCompatProvider provideUniversalProfileNotification(UPContextModule uPContextModule, Context context) {
        return (NotificationManagerCompatProvider) C86010f.m270122e(uPContextModule.provideUniversalProfileNotification(context));
    }

    @Override // xt3.InterfaceC83974a
    public NotificationManagerCompatProvider get() {
        return provideUniversalProfileNotification(this.module, this.contextProvider.get());
    }
}
