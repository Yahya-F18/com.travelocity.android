package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.GQLActionTransformer;
import com.expedia.profile.transformer.action.DeleteAccountAndSignOutActionTransformer;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.profile.dagger.DeleteAccountModule_ProvideDeleteAccountAndSignOutActionTransformerTransformerFactory */
/* loaded from: classes6.dex */
public final class C17566xd6b366a8 implements InterfaceC86007c<GQLActionTransformer> {
    private final InterfaceC83974a<DeleteAccountAndSignOutActionTransformer> implProvider;
    private final DeleteAccountModule module;

    public C17566xd6b366a8(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DeleteAccountAndSignOutActionTransformer> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.implProvider = interfaceC83974a;
    }

    public static C17566xd6b366a8 create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DeleteAccountAndSignOutActionTransformer> interfaceC83974a) {
        return new C17566xd6b366a8(deleteAccountModule, interfaceC83974a);
    }

    public static GQLActionTransformer provideDeleteAccountAndSignOutActionTransformerTransformer(DeleteAccountModule deleteAccountModule, DeleteAccountAndSignOutActionTransformer deleteAccountAndSignOutActionTransformer) {
        return (GQLActionTransformer) C86010f.m270122e(deleteAccountModule.provideDeleteAccountAndSignOutActionTransformerTransformer(deleteAccountAndSignOutActionTransformer));
    }

    @Override // xt3.InterfaceC83974a
    public GQLActionTransformer get() {
        return provideDeleteAccountAndSignOutActionTransformerTransformer(this.module, this.implProvider.get());
    }
}
