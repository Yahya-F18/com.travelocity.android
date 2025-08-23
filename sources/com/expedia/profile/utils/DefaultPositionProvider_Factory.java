package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DefaultPositionProvider_Factory implements InterfaceC86007c<DefaultPositionProvider> {

    public static final class InstanceHolder {
        private static final DefaultPositionProvider_Factory INSTANCE = new DefaultPositionProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultPositionProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultPositionProvider newInstance() {
        return new DefaultPositionProvider();
    }

    @Override // xt3.InterfaceC83974a
    public DefaultPositionProvider get() {
        return newInstance();
    }
}
