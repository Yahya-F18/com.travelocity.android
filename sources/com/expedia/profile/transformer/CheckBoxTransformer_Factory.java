package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CheckBoxTransformer_Factory implements InterfaceC86007c<CheckBoxTransformer> {

    public static final class InstanceHolder {
        private static final CheckBoxTransformer_Factory INSTANCE = new CheckBoxTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static CheckBoxTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CheckBoxTransformer newInstance() {
        return new CheckBoxTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public CheckBoxTransformer get() {
        return newInstance();
    }
}
