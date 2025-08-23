package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelProductTitleViewModelImpl_Factory implements InterfaceC86007c<HotelProductTitleViewModelImpl> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;

    public HotelProductTitleViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.itinIdentifierProvider = interfaceC83974a2;
        this.fetchResourcesProvider = interfaceC83974a3;
    }

    public static HotelProductTitleViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        return new HotelProductTitleViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelProductTitleViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, ItinIdentifier itinIdentifier, IFetchResources iFetchResources) {
        return new HotelProductTitleViewModelImpl(itinConfirmationRepository, itinIdentifier, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public HotelProductTitleViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.itinIdentifierProvider.get(), this.fetchResourcesProvider.get());
    }
}
