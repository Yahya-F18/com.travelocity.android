package com.expedia.trips.template;

import androidx.view.C4135s0;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsTemplateFragmentViewModel_Factory implements InterfaceC86007c<TripsTemplateFragmentViewModel> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<DeepLinkActionHandler> deeplinkHandlerProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;

    public TripsTemplateFragmentViewModel_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a3) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.deeplinkHandlerProvider = interfaceC83974a3;
    }

    public static TripsTemplateFragmentViewModel_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a3) {
        return new TripsTemplateFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTemplateFragmentViewModel newInstance(C4135s0 c4135s0, BuildConfigProvider buildConfigProvider, DeepLinkActionHandler deepLinkActionHandler) {
        return new TripsTemplateFragmentViewModel(c4135s0, buildConfigProvider, deepLinkActionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTemplateFragmentViewModel get() {
        return newInstance(this.savedStateHandleProvider.get(), this.buildConfigProvider.get(), this.deeplinkHandlerProvider.get());
    }
}
