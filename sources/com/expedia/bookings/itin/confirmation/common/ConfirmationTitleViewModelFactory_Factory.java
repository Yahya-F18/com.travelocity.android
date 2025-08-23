package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ConfirmationTitleViewModelFactory_Factory implements InterfaceC86007c<ConfirmationTitleViewModelFactory> {
    private final InterfaceC83974a<ProductTitleViewModel> bundleTitleViewModelProvider;
    private final InterfaceC83974a<ConfirmationTitleProvider> confirmationTitleProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<ItinConfirmationType> itinConfirmationTypeProvider;

    public ConfirmationTitleViewModelFactory_Factory(InterfaceC83974a<ProductTitleViewModel> interfaceC83974a, InterfaceC83974a<ConfirmationTitleProvider> interfaceC83974a2, InterfaceC83974a<ItinConfirmationType> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4) {
        this.bundleTitleViewModelProvider = interfaceC83974a;
        this.confirmationTitleProvider = interfaceC83974a2;
        this.itinConfirmationTypeProvider = interfaceC83974a3;
        this.fetchResourcesProvider = interfaceC83974a4;
    }

    public static ConfirmationTitleViewModelFactory_Factory create(InterfaceC83974a<ProductTitleViewModel> interfaceC83974a, InterfaceC83974a<ConfirmationTitleProvider> interfaceC83974a2, InterfaceC83974a<ItinConfirmationType> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4) {
        return new ConfirmationTitleViewModelFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ConfirmationTitleViewModelFactory newInstance(ProductTitleViewModel productTitleViewModel, ConfirmationTitleProvider confirmationTitleProvider, ItinConfirmationType itinConfirmationType, IFetchResources iFetchResources) {
        return new ConfirmationTitleViewModelFactory(productTitleViewModel, confirmationTitleProvider, itinConfirmationType, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public ConfirmationTitleViewModelFactory get() {
        return newInstance(this.bundleTitleViewModelProvider.get(), this.confirmationTitleProvider.get(), this.itinConfirmationTypeProvider.get(), this.fetchResourcesProvider.get());
    }
}
