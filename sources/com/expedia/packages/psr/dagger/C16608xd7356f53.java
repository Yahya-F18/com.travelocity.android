package com.expedia.packages.psr.dagger;

import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideChangeFlightInteractionHandlerFactory */
/* loaded from: classes6.dex */
public final class C16608xd7356f53 implements InterfaceC86007c<ChangeFlightInteractionHandler> {
    private final InterfaceC83974a<ChangeFlightInteractionHandlerImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16608xd7356f53(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<ChangeFlightInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16608xd7356f53 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<ChangeFlightInteractionHandlerImpl> interfaceC83974a) {
        return new C16608xd7356f53(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static ChangeFlightInteractionHandler provideChangeFlightInteractionHandler(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, ChangeFlightInteractionHandlerImpl changeFlightInteractionHandlerImpl) {
        return (ChangeFlightInteractionHandler) C86010f.m270122e(packagesSearchResultsFragmentModule.provideChangeFlightInteractionHandler(changeFlightInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFlightInteractionHandler get() {
        return provideChangeFlightInteractionHandler(this.module, this.implProvider.get());
    }
}
