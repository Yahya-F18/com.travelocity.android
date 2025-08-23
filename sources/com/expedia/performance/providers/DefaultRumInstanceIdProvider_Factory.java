package com.expedia.performance.providers;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DefaultRumInstanceIdProvider_Factory implements InterfaceC86007c<DefaultRumInstanceIdProvider> {

    public static final class InstanceHolder {
        private static final DefaultRumInstanceIdProvider_Factory INSTANCE = new DefaultRumInstanceIdProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultRumInstanceIdProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultRumInstanceIdProvider newInstance() {
        return new DefaultRumInstanceIdProvider();
    }

    @Override // xt3.InterfaceC83974a
    public DefaultRumInstanceIdProvider get() {
        return newInstance();
    }
}
