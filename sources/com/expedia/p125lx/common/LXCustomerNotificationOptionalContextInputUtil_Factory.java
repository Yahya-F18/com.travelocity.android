package com.expedia.p125lx.common;

import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXCustomerNotificationOptionalContextInputUtil_Factory implements InterfaceC86007c<LXCustomerNotificationOptionalContextInputUtil> {

    public static final class InstanceHolder {
        private static final LXCustomerNotificationOptionalContextInputUtil_Factory INSTANCE = new LXCustomerNotificationOptionalContextInputUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static LXCustomerNotificationOptionalContextInputUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXCustomerNotificationOptionalContextInputUtil newInstance() {
        return new LXCustomerNotificationOptionalContextInputUtil();
    }

    @Override // xt3.InterfaceC83974a
    public LXCustomerNotificationOptionalContextInputUtil get() {
        return newInstance();
    }
}
