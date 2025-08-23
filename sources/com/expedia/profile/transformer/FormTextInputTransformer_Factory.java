package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FormTextInputTransformer_Factory implements InterfaceC86007c<FormTextInputTransformer> {

    public static final class InstanceHolder {
        private static final FormTextInputTransformer_Factory INSTANCE = new FormTextInputTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static FormTextInputTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FormTextInputTransformer newInstance() {
        return new FormTextInputTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public FormTextInputTransformer get() {
        return newInstance();
    }
}
