package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvideRecyclerViewSpacingFactory implements InterfaceC86007c<Integer> {
    private final PassportModule module;
    private final InterfaceC83974a<IFetchResources> resourcesSourceProvider;

    public PassportModule_ProvideRecyclerViewSpacingFactory(PassportModule passportModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = passportModule;
        this.resourcesSourceProvider = interfaceC83974a;
    }

    public static PassportModule_ProvideRecyclerViewSpacingFactory create(PassportModule passportModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new PassportModule_ProvideRecyclerViewSpacingFactory(passportModule, interfaceC83974a);
    }

    public static int provideRecyclerViewSpacing(PassportModule passportModule, IFetchResources iFetchResources) {
        return passportModule.provideRecyclerViewSpacing(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideRecyclerViewSpacing(this.module, this.resourcesSourceProvider.get()));
    }
}
