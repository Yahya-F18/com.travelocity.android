package com.expedia.bookings.androidcommon.cookiemanagement.util;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SetCookieHeaderBuilderImpl_Factory implements InterfaceC86007c<SetCookieHeaderBuilderImpl> {

    public static final class InstanceHolder {
        private static final SetCookieHeaderBuilderImpl_Factory INSTANCE = new SetCookieHeaderBuilderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SetCookieHeaderBuilderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SetCookieHeaderBuilderImpl newInstance() {
        return new SetCookieHeaderBuilderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SetCookieHeaderBuilderImpl get() {
        return newInstance();
    }
}
