package com.expedia.bookings.launch.geosoftprompt;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GeoSoftPromptFlags_Factory implements InterfaceC86007c<GeoSoftPromptFlags> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public GeoSoftPromptFlags_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static GeoSoftPromptFlags_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new GeoSoftPromptFlags_Factory(interfaceC83974a);
    }

    public static GeoSoftPromptFlags newInstance(PersistenceProvider persistenceProvider) {
        return new GeoSoftPromptFlags(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public GeoSoftPromptFlags get() {
        return newInstance(this.persistenceProvider.get());
    }
}
