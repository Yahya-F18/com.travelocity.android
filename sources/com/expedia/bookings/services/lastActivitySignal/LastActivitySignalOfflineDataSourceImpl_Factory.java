package com.expedia.bookings.services.lastActivitySignal;

import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LastActivitySignalOfflineDataSourceImpl_Factory implements InterfaceC86007c<LastActivitySignalOfflineDataSourceImpl> {
    private final InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> dataStoreProvider;

    public LastActivitySignalOfflineDataSourceImpl_Factory(InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a) {
        this.dataStoreProvider = interfaceC83974a;
    }

    public static LastActivitySignalOfflineDataSourceImpl_Factory create(InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a) {
        return new LastActivitySignalOfflineDataSourceImpl_Factory(interfaceC83974a);
    }

    public static LastActivitySignalOfflineDataSourceImpl newInstance(InterfaceC23924e<AbstractC31320d> interfaceC23924e) {
        return new LastActivitySignalOfflineDataSourceImpl(interfaceC23924e);
    }

    @Override // xt3.InterfaceC83974a
    public LastActivitySignalOfflineDataSourceImpl get() {
        return newInstance(this.dataStoreProvider.get());
    }
}
