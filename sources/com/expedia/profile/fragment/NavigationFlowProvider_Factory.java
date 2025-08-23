package com.expedia.profile.fragment;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NavigationFlowProvider_Factory implements InterfaceC86007c<NavigationFlowProvider> {

    public static final class InstanceHolder {
        private static final NavigationFlowProvider_Factory INSTANCE = new NavigationFlowProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static NavigationFlowProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NavigationFlowProvider newInstance() {
        return new NavigationFlowProvider();
    }

    @Override // xt3.InterfaceC83974a
    public NavigationFlowProvider get() {
        return newInstance();
    }
}
