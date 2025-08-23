package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ReloadActionTransformer_Factory implements InterfaceC86007c<ReloadActionTransformer> {

    public static final class InstanceHolder {
        private static final ReloadActionTransformer_Factory INSTANCE = new ReloadActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ReloadActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReloadActionTransformer newInstance() {
        return new ReloadActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public ReloadActionTransformer get() {
        return newInstance();
    }
}
