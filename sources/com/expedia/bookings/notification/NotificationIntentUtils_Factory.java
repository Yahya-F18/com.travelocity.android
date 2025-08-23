package com.expedia.bookings.notification;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationIntentUtils_Factory implements InterfaceC86007c<NotificationIntentUtils> {
    private final InterfaceC83974a<Context> contextProvider;

    public NotificationIntentUtils_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static NotificationIntentUtils_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new NotificationIntentUtils_Factory(interfaceC83974a);
    }

    public static NotificationIntentUtils newInstance(Context context) {
        return new NotificationIntentUtils(context);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationIntentUtils get() {
        return newInstance(this.contextProvider.get());
    }
}
