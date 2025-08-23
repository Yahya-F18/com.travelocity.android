package com.expedia.bookings.dagger;

import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.notification.NotificationTokenChangeHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.FirebaseModule_ProvideNotificationTokenChangeHandler$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10804xd5f3f87a implements InterfaceC86007c<NotificationTokenChangeHandler> {
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;

    public C10804xd5f3f87a(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a) {
        this.firebaseTokenKeeperProvider = interfaceC83974a;
    }

    public static C10804xd5f3f87a create(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a) {
        return new C10804xd5f3f87a(interfaceC83974a);
    }

    public static NotificationTokenChangeHandler provideNotificationTokenChangeHandler$project_travelocityRelease(FirebaseTokenKeeper firebaseTokenKeeper) {
        return (NotificationTokenChangeHandler) C86010f.m270122e(FirebaseModule.INSTANCE.provideNotificationTokenChangeHandler$project_travelocityRelease(firebaseTokenKeeper));
    }

    @Override // xt3.InterfaceC83974a
    public NotificationTokenChangeHandler get() {
        return provideNotificationTokenChangeHandler$project_travelocityRelease(this.firebaseTokenKeeperProvider.get());
    }
}
