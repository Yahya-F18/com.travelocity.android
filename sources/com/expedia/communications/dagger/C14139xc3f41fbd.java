package com.expedia.communications.dagger;

import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvidesPushNotificationPersistenceSourceFactory */
/* loaded from: classes5.dex */
public final class C14139xc3f41fbd implements InterfaceC86007c<PushNotificationPersistenceSource> {
    private final InterfaceC83974a<PushNotificationPersistenceSourceImpl> implProvider;
    private final CommunicationsModule module;

    public C14139xc3f41fbd(CommunicationsModule communicationsModule, InterfaceC83974a<PushNotificationPersistenceSourceImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14139xc3f41fbd create(CommunicationsModule communicationsModule, InterfaceC83974a<PushNotificationPersistenceSourceImpl> interfaceC83974a) {
        return new C14139xc3f41fbd(communicationsModule, interfaceC83974a);
    }

    public static PushNotificationPersistenceSource providesPushNotificationPersistenceSource(CommunicationsModule communicationsModule, PushNotificationPersistenceSourceImpl pushNotificationPersistenceSourceImpl) {
        return (PushNotificationPersistenceSource) C86010f.m270122e(communicationsModule.providesPushNotificationPersistenceSource(pushNotificationPersistenceSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationPersistenceSource get() {
        return providesPushNotificationPersistenceSource(this.module, this.implProvider.get());
    }
}
