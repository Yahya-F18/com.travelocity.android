package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SelectInputTransformer_Factory implements InterfaceC86007c<SelectInputTransformer> {

    public static final class InstanceHolder {
        private static final SelectInputTransformer_Factory INSTANCE = new SelectInputTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static SelectInputTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SelectInputTransformer newInstance() {
        return new SelectInputTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public SelectInputTransformer get() {
        return newInstance();
    }
}
