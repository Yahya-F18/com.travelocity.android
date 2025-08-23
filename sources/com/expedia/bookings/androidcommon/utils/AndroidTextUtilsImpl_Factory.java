package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidTextUtilsImpl_Factory implements InterfaceC86007c<AndroidTextUtilsImpl> {

    public static final class InstanceHolder {
        private static final AndroidTextUtilsImpl_Factory INSTANCE = new AndroidTextUtilsImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static AndroidTextUtilsImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AndroidTextUtilsImpl newInstance() {
        return new AndroidTextUtilsImpl();
    }

    @Override // xt3.InterfaceC83974a
    public AndroidTextUtilsImpl get() {
        return newInstance();
    }
}
