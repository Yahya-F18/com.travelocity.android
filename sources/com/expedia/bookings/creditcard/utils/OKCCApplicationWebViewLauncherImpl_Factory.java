package com.expedia.bookings.creditcard.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OKCCApplicationWebViewLauncherImpl_Factory implements InterfaceC86007c<OKCCApplicationWebViewLauncherImpl> {

    public static final class InstanceHolder {
        private static final OKCCApplicationWebViewLauncherImpl_Factory INSTANCE = new OKCCApplicationWebViewLauncherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OKCCApplicationWebViewLauncherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OKCCApplicationWebViewLauncherImpl newInstance() {
        return new OKCCApplicationWebViewLauncherImpl();
    }

    @Override // xt3.InterfaceC83974a
    public OKCCApplicationWebViewLauncherImpl get() {
        return newInstance();
    }
}
