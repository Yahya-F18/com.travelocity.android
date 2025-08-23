package com.expedia.bookings.interceptors;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class Apollo4OperationHeaderInterceptor_Factory implements InterfaceC86007c<Apollo4OperationHeaderInterceptor> {

    public static final class InstanceHolder {
        private static final Apollo4OperationHeaderInterceptor_Factory INSTANCE = new Apollo4OperationHeaderInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static Apollo4OperationHeaderInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Apollo4OperationHeaderInterceptor newInstance() {
        return new Apollo4OperationHeaderInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public Apollo4OperationHeaderInterceptor get() {
        return newInstance();
    }
}
