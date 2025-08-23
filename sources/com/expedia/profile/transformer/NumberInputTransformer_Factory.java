package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NumberInputTransformer_Factory implements InterfaceC86007c<NumberInputTransformer> {

    public static final class InstanceHolder {
        private static final NumberInputTransformer_Factory INSTANCE = new NumberInputTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static NumberInputTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NumberInputTransformer newInstance() {
        return new NumberInputTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public NumberInputTransformer get() {
        return newInstance();
    }
}
