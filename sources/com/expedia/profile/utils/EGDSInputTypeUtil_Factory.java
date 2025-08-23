package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGDSInputTypeUtil_Factory implements InterfaceC86007c<EGDSInputTypeUtil> {

    public static final class InstanceHolder {
        private static final EGDSInputTypeUtil_Factory INSTANCE = new EGDSInputTypeUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static EGDSInputTypeUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGDSInputTypeUtil newInstance() {
        return new EGDSInputTypeUtil();
    }

    @Override // xt3.InterfaceC83974a
    public EGDSInputTypeUtil get() {
        return newInstance();
    }
}
