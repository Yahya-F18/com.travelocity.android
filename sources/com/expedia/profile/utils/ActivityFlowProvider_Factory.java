package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ActivityFlowProvider_Factory implements InterfaceC86007c<ActivityFlowProvider> {

    public static final class InstanceHolder {
        private static final ActivityFlowProvider_Factory INSTANCE = new ActivityFlowProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static ActivityFlowProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ActivityFlowProvider newInstance() {
        return new ActivityFlowProvider();
    }

    @Override // xt3.InterfaceC83974a
    public ActivityFlowProvider get() {
        return newInstance();
    }
}
