package com.expedia.analytics.tracking.uisPrime;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UUIDProviderImpl_Factory implements InterfaceC86007c<UUIDProviderImpl> {

    public static final class InstanceHolder {
        private static final UUIDProviderImpl_Factory INSTANCE = new UUIDProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UUIDProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UUIDProviderImpl newInstance() {
        return new UUIDProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UUIDProviderImpl get() {
        return newInstance();
    }
}
