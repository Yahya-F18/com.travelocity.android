package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class IllustrationTransformer_Factory implements InterfaceC86007c<IllustrationTransformer> {

    public static final class InstanceHolder {
        private static final IllustrationTransformer_Factory INSTANCE = new IllustrationTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static IllustrationTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static IllustrationTransformer newInstance() {
        return new IllustrationTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public IllustrationTransformer get() {
        return newInstance();
    }
}
