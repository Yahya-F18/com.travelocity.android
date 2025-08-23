package com.expedia.analytics.legacy.branch.data;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchToCGPMapper_Factory implements InterfaceC86007c<BranchToCGPMapper> {

    public static final class InstanceHolder {
        private static final BranchToCGPMapper_Factory INSTANCE = new BranchToCGPMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static BranchToCGPMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BranchToCGPMapper newInstance() {
        return new BranchToCGPMapper();
    }

    @Override // xt3.InterfaceC83974a
    public BranchToCGPMapper get() {
        return newInstance();
    }
}
