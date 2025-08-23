package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AnchoredViewsFlowProvider_Factory implements InterfaceC86007c<AnchoredViewsFlowProvider> {

    public static final class InstanceHolder {
        private static final AnchoredViewsFlowProvider_Factory INSTANCE = new AnchoredViewsFlowProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static AnchoredViewsFlowProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnchoredViewsFlowProvider newInstance() {
        return new AnchoredViewsFlowProvider();
    }

    @Override // xt3.InterfaceC83974a
    public AnchoredViewsFlowProvider get() {
        return newInstance();
    }
}
