package com.expedia.profile.navigation;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNavigationEventProducerImpl_Factory implements InterfaceC86007c<ProfileNavigationEventProducerImpl> {

    public static final class InstanceHolder {
        private static final ProfileNavigationEventProducerImpl_Factory INSTANCE = new ProfileNavigationEventProducerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ProfileNavigationEventProducerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProfileNavigationEventProducerImpl newInstance() {
        return new ProfileNavigationEventProducerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ProfileNavigationEventProducerImpl get() {
        return newInstance();
    }
}
