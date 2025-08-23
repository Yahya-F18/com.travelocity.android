package com.expedia.profile.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvidePageNameFactory implements InterfaceC86007c<String> {
    private final DeleteAccountModule module;

    public DeleteAccountModule_ProvidePageNameFactory(DeleteAccountModule deleteAccountModule) {
        this.module = deleteAccountModule;
    }

    public static DeleteAccountModule_ProvidePageNameFactory create(DeleteAccountModule deleteAccountModule) {
        return new DeleteAccountModule_ProvidePageNameFactory(deleteAccountModule);
    }

    public static String providePageName(DeleteAccountModule deleteAccountModule) {
        return (String) C86010f.m270122e(deleteAccountModule.providePageName());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageName(this.module);
    }
}
