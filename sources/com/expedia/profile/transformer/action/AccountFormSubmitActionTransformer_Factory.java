package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AccountFormSubmitActionTransformer_Factory implements InterfaceC86007c<AccountFormSubmitActionTransformer> {

    public static final class InstanceHolder {
        private static final AccountFormSubmitActionTransformer_Factory INSTANCE = new AccountFormSubmitActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static AccountFormSubmitActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AccountFormSubmitActionTransformer newInstance() {
        return new AccountFormSubmitActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public AccountFormSubmitActionTransformer get() {
        return newInstance();
    }
}
