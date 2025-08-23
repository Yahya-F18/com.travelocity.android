package com.expedia.profile.dagger;

import com.expedia.profile.utils.DefaultPositionProvider;
import com.expedia.profile.utils.PositionProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvidePositionProviderFactory implements InterfaceC86007c<PositionProvider> {
    private final InterfaceC83974a<DefaultPositionProvider> implProvider;
    private final DeleteAccountModule module;

    public DeleteAccountModule_ProvidePositionProviderFactory(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.implProvider = interfaceC83974a;
    }

    public static DeleteAccountModule_ProvidePositionProviderFactory create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        return new DeleteAccountModule_ProvidePositionProviderFactory(deleteAccountModule, interfaceC83974a);
    }

    public static PositionProvider providePositionProvider(DeleteAccountModule deleteAccountModule, DefaultPositionProvider defaultPositionProvider) {
        return (PositionProvider) C86010f.m270122e(deleteAccountModule.providePositionProvider(defaultPositionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PositionProvider get() {
        return providePositionProvider(this.module, this.implProvider.get());
    }
}
