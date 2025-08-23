package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGDSPlainTextToEGCTransformer_Factory implements InterfaceC86007c<EGDSPlainTextToEGCTransformer> {

    public static final class InstanceHolder {
        private static final EGDSPlainTextToEGCTransformer_Factory INSTANCE = new EGDSPlainTextToEGCTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static EGDSPlainTextToEGCTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGDSPlainTextToEGCTransformer newInstance() {
        return new EGDSPlainTextToEGCTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public EGDSPlainTextToEGCTransformer get() {
        return newInstance();
    }
}
