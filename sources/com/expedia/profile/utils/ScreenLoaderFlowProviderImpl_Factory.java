package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ScreenLoaderFlowProviderImpl_Factory implements InterfaceC86007c<ScreenLoaderFlowProviderImpl> {

    public static final class InstanceHolder {
        private static final ScreenLoaderFlowProviderImpl_Factory INSTANCE = new ScreenLoaderFlowProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ScreenLoaderFlowProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScreenLoaderFlowProviderImpl newInstance() {
        return new ScreenLoaderFlowProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ScreenLoaderFlowProviderImpl get() {
        return newInstance();
    }
}
