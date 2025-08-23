package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationViewItineraryRouter_Factory implements InterfaceC86007c<ItinConfirmationViewItineraryRouter> {
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;

    public ItinConfirmationViewItineraryRouter_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.itinIdentifierProvider = interfaceC83974a2;
        this.navUtilsProvider = interfaceC83974a3;
    }

    public static ItinConfirmationViewItineraryRouter_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a3) {
        return new ItinConfirmationViewItineraryRouter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ItinConfirmationViewItineraryRouter newInstance(ItinConfirmationRepository itinConfirmationRepository, ItinIdentifier itinIdentifier, INavUtilsWrapper iNavUtilsWrapper) {
        return new ItinConfirmationViewItineraryRouter(itinConfirmationRepository, itinIdentifier, iNavUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationViewItineraryRouter get() {
        return newInstance(this.repositoryProvider.get(), this.itinIdentifierProvider.get(), this.navUtilsProvider.get());
    }
}
