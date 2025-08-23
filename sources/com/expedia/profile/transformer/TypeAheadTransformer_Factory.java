package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TypeAheadTransformer_Factory implements InterfaceC86007c<TypeAheadTransformer> {

    public static final class InstanceHolder {
        private static final TypeAheadTransformer_Factory INSTANCE = new TypeAheadTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static TypeAheadTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TypeAheadTransformer newInstance() {
        return new TypeAheadTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public TypeAheadTransformer get() {
        return newInstance();
    }
}
