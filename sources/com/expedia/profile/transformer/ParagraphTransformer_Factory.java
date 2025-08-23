package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ParagraphTransformer_Factory implements InterfaceC86007c<ParagraphTransformer> {

    public static final class InstanceHolder {
        private static final ParagraphTransformer_Factory INSTANCE = new ParagraphTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ParagraphTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ParagraphTransformer newInstance() {
        return new ParagraphTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public ParagraphTransformer get() {
        return newInstance();
    }
}
