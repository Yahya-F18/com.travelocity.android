package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FormSubmitActionTransformer_Factory implements InterfaceC86007c<FormSubmitActionTransformer> {

    public static final class InstanceHolder {
        private static final FormSubmitActionTransformer_Factory INSTANCE = new FormSubmitActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static FormSubmitActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FormSubmitActionTransformer newInstance() {
        return new FormSubmitActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public FormSubmitActionTransformer get() {
        return newInstance();
    }
}
