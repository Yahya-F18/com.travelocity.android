package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountAndSignOutActionTransformer_Factory implements InterfaceC86007c<DeleteAccountAndSignOutActionTransformer> {

    public static final class InstanceHolder {
        private static final DeleteAccountAndSignOutActionTransformer_Factory INSTANCE = new DeleteAccountAndSignOutActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DeleteAccountAndSignOutActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DeleteAccountAndSignOutActionTransformer newInstance() {
        return new DeleteAccountAndSignOutActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public DeleteAccountAndSignOutActionTransformer get() {
        return newInstance();
    }
}
