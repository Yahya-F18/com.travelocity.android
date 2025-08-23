package com.expedia.communications.util;

import android.app.Application;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PushNotificationsEnableCheckerImpl_Factory implements InterfaceC86007c<PushNotificationsEnableCheckerImpl> {
    private final InterfaceC83974a<Application> applicationProvider;

    public PushNotificationsEnableCheckerImpl_Factory(InterfaceC83974a<Application> interfaceC83974a) {
        this.applicationProvider = interfaceC83974a;
    }

    public static PushNotificationsEnableCheckerImpl_Factory create(InterfaceC83974a<Application> interfaceC83974a) {
        return new PushNotificationsEnableCheckerImpl_Factory(interfaceC83974a);
    }

    public static PushNotificationsEnableCheckerImpl newInstance(Application application) {
        return new PushNotificationsEnableCheckerImpl(application);
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsEnableCheckerImpl get() {
        return newInstance(this.applicationProvider.get());
    }
}
