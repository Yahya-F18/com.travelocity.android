package com.expedia.bookings.featureconfig;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BuildConfigProviderImpl_Factory implements InterfaceC86007c<BuildConfigProviderImpl> {

    public static final class InstanceHolder {
        private static final BuildConfigProviderImpl_Factory INSTANCE = new BuildConfigProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static BuildConfigProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BuildConfigProviderImpl newInstance() {
        return new BuildConfigProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public BuildConfigProviderImpl get() {
        return newInstance();
    }
}
