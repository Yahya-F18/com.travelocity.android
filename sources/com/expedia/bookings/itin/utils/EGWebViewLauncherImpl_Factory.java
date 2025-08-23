package com.expedia.bookings.itin.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EGWebViewLauncherImpl_Factory implements InterfaceC86007c<EGWebViewLauncherImpl> {

    public static final class InstanceHolder {
        private static final EGWebViewLauncherImpl_Factory INSTANCE = new EGWebViewLauncherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static EGWebViewLauncherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGWebViewLauncherImpl newInstance() {
        return new EGWebViewLauncherImpl();
    }

    @Override // xt3.InterfaceC83974a
    public EGWebViewLauncherImpl get() {
        return newInstance();
    }
}
