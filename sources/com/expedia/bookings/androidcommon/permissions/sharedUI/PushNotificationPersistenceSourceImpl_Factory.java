package com.expedia.bookings.androidcommon.permissions.sharedUI;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PushNotificationPersistenceSourceImpl_Factory implements InterfaceC86007c<PushNotificationPersistenceSourceImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public PushNotificationPersistenceSourceImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        this.persistenceProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
    }

    public static PushNotificationPersistenceSourceImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        return new PushNotificationPersistenceSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PushNotificationPersistenceSourceImpl newInstance(PersistenceProvider persistenceProvider, DateTimeSource dateTimeSource) {
        return new PushNotificationPersistenceSourceImpl(persistenceProvider, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationPersistenceSourceImpl get() {
        return newInstance(this.persistenceProvider.get(), this.dateTimeSourceProvider.get());
    }
}
