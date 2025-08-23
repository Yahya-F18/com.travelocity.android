package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGDSPlainTextTransformer_Factory implements InterfaceC86007c<EGDSPlainTextTransformer> {

    public static final class InstanceHolder {
        private static final EGDSPlainTextTransformer_Factory INSTANCE = new EGDSPlainTextTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static EGDSPlainTextTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGDSPlainTextTransformer newInstance() {
        return new EGDSPlainTextTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public EGDSPlainTextTransformer get() {
        return newInstance();
    }
}
