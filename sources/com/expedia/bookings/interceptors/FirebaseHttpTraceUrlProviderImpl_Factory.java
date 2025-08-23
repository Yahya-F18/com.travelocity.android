package com.expedia.bookings.interceptors;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebaseHttpTraceUrlProviderImpl_Factory implements InterfaceC86007c<FirebaseHttpTraceUrlProviderImpl> {

    public static final class InstanceHolder {
        private static final FirebaseHttpTraceUrlProviderImpl_Factory INSTANCE = new FirebaseHttpTraceUrlProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static FirebaseHttpTraceUrlProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FirebaseHttpTraceUrlProviderImpl newInstance() {
        return new FirebaseHttpTraceUrlProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public FirebaseHttpTraceUrlProviderImpl get() {
        return newInstance();
    }
}
