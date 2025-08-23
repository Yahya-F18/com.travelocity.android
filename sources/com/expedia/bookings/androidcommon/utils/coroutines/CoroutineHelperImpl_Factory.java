package com.expedia.bookings.androidcommon.utils.coroutines;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CoroutineHelperImpl_Factory implements InterfaceC86007c<CoroutineHelperImpl> {

    public static final class InstanceHolder {
        private static final CoroutineHelperImpl_Factory INSTANCE = new CoroutineHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CoroutineHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CoroutineHelperImpl newInstance() {
        return new CoroutineHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CoroutineHelperImpl get() {
        return newInstance();
    }
}
