package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportFormActionTransformer_Factory implements InterfaceC86007c<PassportFormActionTransformer> {

    public static final class InstanceHolder {
        private static final PassportFormActionTransformer_Factory INSTANCE = new PassportFormActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static PassportFormActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PassportFormActionTransformer newInstance() {
        return new PassportFormActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public PassportFormActionTransformer get() {
        return newInstance();
    }
}
