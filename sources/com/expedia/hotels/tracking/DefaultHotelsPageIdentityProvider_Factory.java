package com.expedia.hotels.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DefaultHotelsPageIdentityProvider_Factory implements InterfaceC86007c<DefaultHotelsPageIdentityProvider> {

    public static final class InstanceHolder {
        private static final DefaultHotelsPageIdentityProvider_Factory INSTANCE = new DefaultHotelsPageIdentityProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultHotelsPageIdentityProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultHotelsPageIdentityProvider newInstance() {
        return new DefaultHotelsPageIdentityProvider();
    }

    @Override // xt3.InterfaceC83974a
    public DefaultHotelsPageIdentityProvider get() {
        return newInstance();
    }
}
