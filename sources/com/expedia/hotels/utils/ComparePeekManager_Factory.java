package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ComparePeekManager_Factory implements InterfaceC86007c<ComparePeekManager> {
    private final InterfaceC83974a<PersistenceProvider> propertyComparePersistenceProvider;

    public ComparePeekManager_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.propertyComparePersistenceProvider = interfaceC83974a;
    }

    public static ComparePeekManager_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new ComparePeekManager_Factory(interfaceC83974a);
    }

    public static ComparePeekManager newInstance(PersistenceProvider persistenceProvider) {
        return new ComparePeekManager(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ComparePeekManager get() {
        return newInstance(this.propertyComparePersistenceProvider.get());
    }
}
