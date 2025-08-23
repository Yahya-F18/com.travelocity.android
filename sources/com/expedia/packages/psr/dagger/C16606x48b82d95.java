package com.expedia.packages.psr.dagger;

import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideChangeFareInteractionHandlerFactory */
/* loaded from: classes6.dex */
public final class C16606x48b82d95 implements InterfaceC86007c<ChangeFareInteractionHandler> {
    private final InterfaceC83974a<ChangeFareInteractionHandlerImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16606x48b82d95(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<ChangeFareInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16606x48b82d95 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<ChangeFareInteractionHandlerImpl> interfaceC83974a) {
        return new C16606x48b82d95(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static ChangeFareInteractionHandler provideChangeFareInteractionHandler(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, ChangeFareInteractionHandlerImpl changeFareInteractionHandlerImpl) {
        return (ChangeFareInteractionHandler) C86010f.m270122e(packagesSearchResultsFragmentModule.provideChangeFareInteractionHandler(changeFareInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFareInteractionHandler get() {
        return provideChangeFareInteractionHandler(this.module, this.implProvider.get());
    }
}
