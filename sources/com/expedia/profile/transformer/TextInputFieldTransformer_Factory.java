package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TextInputFieldTransformer_Factory implements InterfaceC86007c<TextInputFieldTransformer> {

    public static final class InstanceHolder {
        private static final TextInputFieldTransformer_Factory INSTANCE = new TextInputFieldTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static TextInputFieldTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TextInputFieldTransformer newInstance() {
        return new TextInputFieldTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public TextInputFieldTransformer get() {
        return newInstance();
    }
}
