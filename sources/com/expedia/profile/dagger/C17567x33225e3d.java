package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.GQLActionTransformer;
import com.expedia.profile.transformer.action.DeleteAccountActionTransformer;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.profile.dagger.DeleteAccountModule_ProvideDeleteAccountFormActionTransformerFactory */
/* loaded from: classes6.dex */
public final class C17567x33225e3d implements InterfaceC86007c<GQLActionTransformer> {
    private final InterfaceC83974a<DeleteAccountActionTransformer> implProvider;
    private final DeleteAccountModule module;

    public C17567x33225e3d(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DeleteAccountActionTransformer> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.implProvider = interfaceC83974a;
    }

    public static C17567x33225e3d create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<DeleteAccountActionTransformer> interfaceC83974a) {
        return new C17567x33225e3d(deleteAccountModule, interfaceC83974a);
    }

    public static GQLActionTransformer provideDeleteAccountFormActionTransformer(DeleteAccountModule deleteAccountModule, DeleteAccountActionTransformer deleteAccountActionTransformer) {
        return (GQLActionTransformer) C86010f.m270122e(deleteAccountModule.provideDeleteAccountFormActionTransformer(deleteAccountActionTransformer));
    }

    @Override // xt3.InterfaceC83974a
    public GQLActionTransformer get() {
        return provideDeleteAccountFormActionTransformer(this.module, this.implProvider.get());
    }
}
