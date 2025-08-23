package com.expedia.profile.personalinfo;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGCItemsFlowProvider_Factory implements InterfaceC86007c<EGCItemsFlowProvider> {

    public static final class InstanceHolder {
        private static final EGCItemsFlowProvider_Factory INSTANCE = new EGCItemsFlowProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static EGCItemsFlowProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGCItemsFlowProvider newInstance() {
        return new EGCItemsFlowProvider();
    }

    @Override // xt3.InterfaceC83974a
    public EGCItemsFlowProvider get() {
        return newInstance();
    }
}
