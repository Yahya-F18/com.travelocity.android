package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountActionTransformer_Factory implements InterfaceC86007c<DeleteAccountActionTransformer> {

    public static final class InstanceHolder {
        private static final DeleteAccountActionTransformer_Factory INSTANCE = new DeleteAccountActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DeleteAccountActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DeleteAccountActionTransformer newInstance() {
        return new DeleteAccountActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public DeleteAccountActionTransformer get() {
        return newInstance();
    }
}
