package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TSAModule_ProvideRecyclerViewSpacingFactory implements InterfaceC86007c<Integer> {
    private final TSAModule module;
    private final InterfaceC83974a<IFetchResources> resourcesSourceProvider;

    public TSAModule_ProvideRecyclerViewSpacingFactory(TSAModule tSAModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = tSAModule;
        this.resourcesSourceProvider = interfaceC83974a;
    }

    public static TSAModule_ProvideRecyclerViewSpacingFactory create(TSAModule tSAModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new TSAModule_ProvideRecyclerViewSpacingFactory(tSAModule, interfaceC83974a);
    }

    public static int provideRecyclerViewSpacing(TSAModule tSAModule, IFetchResources iFetchResources) {
        return tSAModule.provideRecyclerViewSpacing(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideRecyclerViewSpacing(this.module, this.resourcesSourceProvider.get()));
    }
}
