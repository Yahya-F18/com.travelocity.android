package com.expedia.bookings.androidcommon.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DeeplinkTraceIdProviderImpl_Factory implements InterfaceC86007c<DeeplinkTraceIdProviderImpl> {
    private final InterfaceC83974a<PersistenceProvider> deeplinkTraceIdPersistenceProvider;

    public DeeplinkTraceIdProviderImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.deeplinkTraceIdPersistenceProvider = interfaceC83974a;
    }

    public static DeeplinkTraceIdProviderImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new DeeplinkTraceIdProviderImpl_Factory(interfaceC83974a);
    }

    public static DeeplinkTraceIdProviderImpl newInstance(PersistenceProvider persistenceProvider) {
        return new DeeplinkTraceIdProviderImpl(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public DeeplinkTraceIdProviderImpl get() {
        return newInstance(this.deeplinkTraceIdPersistenceProvider.get());
    }
}
