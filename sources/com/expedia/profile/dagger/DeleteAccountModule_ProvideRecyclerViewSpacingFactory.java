package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvideRecyclerViewSpacingFactory implements InterfaceC86007c<Integer> {
    private final DeleteAccountModule module;
    private final InterfaceC83974a<IFetchResources> resourcesSourceProvider;

    public DeleteAccountModule_ProvideRecyclerViewSpacingFactory(DeleteAccountModule deleteAccountModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.resourcesSourceProvider = interfaceC83974a;
    }

    public static DeleteAccountModule_ProvideRecyclerViewSpacingFactory create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new DeleteAccountModule_ProvideRecyclerViewSpacingFactory(deleteAccountModule, interfaceC83974a);
    }

    public static int provideRecyclerViewSpacing(DeleteAccountModule deleteAccountModule, IFetchResources iFetchResources) {
        return deleteAccountModule.provideRecyclerViewSpacing(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideRecyclerViewSpacing(this.module, this.resourcesSourceProvider.get()));
    }
}
