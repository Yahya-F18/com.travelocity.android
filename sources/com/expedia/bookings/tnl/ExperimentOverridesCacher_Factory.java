package com.expedia.bookings.tnl;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ExperimentOverridesCacher_Factory implements InterfaceC86007c<ExperimentOverridesCacher> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public ExperimentOverridesCacher_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        this.persistenceProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
    }

    public static ExperimentOverridesCacher_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        return new ExperimentOverridesCacher_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ExperimentOverridesCacher newInstance(PersistenceProvider persistenceProvider, C19427e c19427e) {
        return new ExperimentOverridesCacher(persistenceProvider, c19427e);
    }

    @Override // xt3.InterfaceC83974a
    public ExperimentOverridesCacher get() {
        return newInstance(this.persistenceProvider.get(), this.gsonProvider.get());
    }
}
