package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvideRecyclerViewSpacingFactory implements InterfaceC86007c<Integer> {
    private final FFMModule module;
    private final InterfaceC83974a<IFetchResources> resourcesSourceProvider;

    public FFMModule_ProvideRecyclerViewSpacingFactory(FFMModule fFMModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = fFMModule;
        this.resourcesSourceProvider = interfaceC83974a;
    }

    public static FFMModule_ProvideRecyclerViewSpacingFactory create(FFMModule fFMModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new FFMModule_ProvideRecyclerViewSpacingFactory(fFMModule, interfaceC83974a);
    }

    public static int provideRecyclerViewSpacing(FFMModule fFMModule, IFetchResources iFetchResources) {
        return fFMModule.provideRecyclerViewSpacing(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideRecyclerViewSpacing(this.module, this.resourcesSourceProvider.get()));
    }
}
