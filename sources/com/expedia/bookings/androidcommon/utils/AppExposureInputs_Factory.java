package com.expedia.bookings.androidcommon.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppExposureInputs_Factory implements InterfaceC86007c<AppExposureInputs> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public AppExposureInputs_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static AppExposureInputs_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new AppExposureInputs_Factory(interfaceC83974a);
    }

    public static AppExposureInputs newInstance(PersistenceProvider persistenceProvider) {
        return new AppExposureInputs(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AppExposureInputs get() {
        return newInstance(this.persistenceProvider.get());
    }
}
