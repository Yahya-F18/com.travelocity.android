package com.expedia.analytics.legacy.branch;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchEventProvider_Factory implements InterfaceC86007c<BranchEventProvider> {

    public static final class InstanceHolder {
        private static final BranchEventProvider_Factory INSTANCE = new BranchEventProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static BranchEventProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BranchEventProvider newInstance() {
        return new BranchEventProvider();
    }

    @Override // xt3.InterfaceC83974a
    public BranchEventProvider get() {
        return newInstance();
    }
}
