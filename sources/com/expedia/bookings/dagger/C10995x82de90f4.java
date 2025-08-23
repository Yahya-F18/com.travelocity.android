package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideSalesforceAttributePersistence$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10995x82de90f4 implements InterfaceC86007c<PersistenceProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final NotificationModule module;

    public C10995x82de90f4(NotificationModule notificationModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = notificationModule;
        this.contextProvider = interfaceC83974a;
    }

    public static C10995x82de90f4 create(NotificationModule notificationModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new C10995x82de90f4(notificationModule, interfaceC83974a);
    }

    public static PersistenceProvider provideSalesforceAttributePersistence$project_travelocityRelease(NotificationModule notificationModule, Context context) {
        return (PersistenceProvider) C86010f.m270122e(notificationModule.provideSalesforceAttributePersistence$project_travelocityRelease(context));
    }

    @Override // xt3.InterfaceC83974a
    public PersistenceProvider get() {
        return provideSalesforceAttributePersistence$project_travelocityRelease(this.module, this.contextProvider.get());
    }
}
