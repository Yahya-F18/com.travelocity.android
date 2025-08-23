package com.expedia.bookings.androidcommon.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BexApiExposureInputsImpl_Factory implements InterfaceC86007c<BexApiExposureInputsImpl> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public BexApiExposureInputsImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static BexApiExposureInputsImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new BexApiExposureInputsImpl_Factory(interfaceC83974a);
    }

    public static BexApiExposureInputsImpl newInstance(PersistenceProvider persistenceProvider) {
        return new BexApiExposureInputsImpl(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public BexApiExposureInputsImpl get() {
        return newInstance(this.persistenceProvider.get());
    }
}
