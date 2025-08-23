package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SelectInputFieldTransformer_Factory implements InterfaceC86007c<SelectInputFieldTransformer> {

    public static final class InstanceHolder {
        private static final SelectInputFieldTransformer_Factory INSTANCE = new SelectInputFieldTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static SelectInputFieldTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SelectInputFieldTransformer newInstance() {
        return new SelectInputFieldTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public SelectInputFieldTransformer get() {
        return newInstance();
    }
}
