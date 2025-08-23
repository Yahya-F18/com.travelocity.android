package com.expedia.bookings.utils.inflater;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGLayoutInflaterImpl_Factory implements InterfaceC86007c<EGLayoutInflaterImpl> {

    public static final class InstanceHolder {
        private static final EGLayoutInflaterImpl_Factory INSTANCE = new EGLayoutInflaterImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static EGLayoutInflaterImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGLayoutInflaterImpl newInstance() {
        return new EGLayoutInflaterImpl();
    }

    @Override // xt3.InterfaceC83974a
    public EGLayoutInflaterImpl get() {
        return newInstance();
    }
}
