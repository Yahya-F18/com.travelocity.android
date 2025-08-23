package com.expedia.bookings.growth.takeover;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TakeOverDataStoreImpl_Factory implements InterfaceC86007c<TakeOverDataStoreImpl> {
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TakeOverDataStoreImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.persistenceProvider = interfaceC83974a2;
        this.ioCoroutineDispatcherProvider = interfaceC83974a3;
    }

    public static TakeOverDataStoreImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        return new TakeOverDataStoreImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TakeOverDataStoreImpl newInstance(TnLEvaluator tnLEvaluator, PersistenceProvider persistenceProvider, AbstractC84087k0 abstractC84087k0) {
        return new TakeOverDataStoreImpl(tnLEvaluator, persistenceProvider, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public TakeOverDataStoreImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.persistenceProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
