package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RadioButtonGroupTransformer_Factory implements InterfaceC86007c<RadioButtonGroupTransformer> {

    public static final class InstanceHolder {
        private static final RadioButtonGroupTransformer_Factory INSTANCE = new RadioButtonGroupTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static RadioButtonGroupTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RadioButtonGroupTransformer newInstance() {
        return new RadioButtonGroupTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public RadioButtonGroupTransformer get() {
        return newInstance();
    }
}
