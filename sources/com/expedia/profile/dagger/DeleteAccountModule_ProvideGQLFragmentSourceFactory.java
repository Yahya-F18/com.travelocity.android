package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.repo.DeleteAccountSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvideGQLFragmentSourceFactory implements InterfaceC86007c<GQLFragmentSubmitSource> {
    private final DeleteAccountModule module;
    private final InterfaceC83974a<DeleteAccountSource> sourceProvider;

    public DeleteAccountModule_ProvideGQLFragmentSourceFactory(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DeleteAccountSource> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static DeleteAccountModule_ProvideGQLFragmentSourceFactory create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DeleteAccountSource> interfaceC83974a) {
        return new DeleteAccountModule_ProvideGQLFragmentSourceFactory(deleteAccountModule, interfaceC83974a);
    }

    public static GQLFragmentSubmitSource provideGQLFragmentSource(DeleteAccountModule deleteAccountModule, DeleteAccountSource deleteAccountSource) {
        return (GQLFragmentSubmitSource) C86010f.m270122e(deleteAccountModule.provideGQLFragmentSource(deleteAccountSource));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentSubmitSource get() {
        return provideGQLFragmentSource(this.module, this.sourceProvider.get());
    }
}
