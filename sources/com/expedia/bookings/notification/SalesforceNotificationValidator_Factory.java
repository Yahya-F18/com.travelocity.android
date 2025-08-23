package com.expedia.bookings.notification;

import android.content.Context;
import com.expedia.appstatus.AppStatusProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SalesforceNotificationValidator_Factory implements InterfaceC86007c<SalesforceNotificationValidator> {
    private final InterfaceC83974a<AppStatusProvider> appStatusProvider;
    private final InterfaceC83974a<Context> contextProvider;

    public SalesforceNotificationValidator_Factory(InterfaceC83974a<AppStatusProvider> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        this.appStatusProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static SalesforceNotificationValidator_Factory create(InterfaceC83974a<AppStatusProvider> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        return new SalesforceNotificationValidator_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SalesforceNotificationValidator newInstance(AppStatusProvider appStatusProvider, Context context) {
        return new SalesforceNotificationValidator(appStatusProvider, context);
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceNotificationValidator get() {
        return newInstance(this.appStatusProvider.get(), this.contextProvider.get());
    }
}
