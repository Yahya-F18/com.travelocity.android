package com.expedia.bookings.dagger;

import com.expedia.bookings.firebasepush.PushNotificationsByFirebase;
import com.expedia.bookings.firebasepush.PushNotificationsByFirebaseProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvidePushNotificationsByFirebaseProvider$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10991x85a6e81d implements InterfaceC86007c<PushNotificationsByFirebase> {
    private final InterfaceC83974a<PushNotificationsByFirebaseProvider> implProvider;
    private final NotificationModule module;

    public C10991x85a6e81d(NotificationModule notificationModule, InterfaceC83974a<PushNotificationsByFirebaseProvider> interfaceC83974a) {
        this.module = notificationModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10991x85a6e81d create(NotificationModule notificationModule, InterfaceC83974a<PushNotificationsByFirebaseProvider> interfaceC83974a) {
        return new C10991x85a6e81d(notificationModule, interfaceC83974a);
    }

    /* renamed from: providePushNotificationsByFirebaseProvider$project_travelocityRelease */
    public static PushNotificationsByFirebase m40799x4ba07335(NotificationModule notificationModule, PushNotificationsByFirebaseProvider pushNotificationsByFirebaseProvider) {
        return (PushNotificationsByFirebase) C86010f.m270122e(notificationModule.m40794x4ba07335(pushNotificationsByFirebaseProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsByFirebase get() {
        return m40799x4ba07335(this.module, this.implProvider.get());
    }
}
