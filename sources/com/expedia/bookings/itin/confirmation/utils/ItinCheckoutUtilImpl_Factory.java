package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.services.AcceptOrderService;
import com.expedia.bookings.services.TripFolderService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinCheckoutUtilImpl_Factory implements InterfaceC86007c<ItinCheckoutUtilImpl> {
    private final InterfaceC83974a<AcceptOrderService> acceptOrderServiceProvider;
    private final InterfaceC83974a<ItinFolderDetailsResponseStorageUtil> folderDetailsUtilProvider;
    private final InterfaceC83974a<ItinIdentifierGsonParserInterface> itinIdentifierGsonParserProvider;
    private final InterfaceC83974a<TripFolderService> tripFolderServiceProvider;

    public ItinCheckoutUtilImpl_Factory(InterfaceC83974a<TripFolderService> interfaceC83974a, InterfaceC83974a<AcceptOrderService> interfaceC83974a2, InterfaceC83974a<ItinFolderDetailsResponseStorageUtil> interfaceC83974a3, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a4) {
        this.tripFolderServiceProvider = interfaceC83974a;
        this.acceptOrderServiceProvider = interfaceC83974a2;
        this.folderDetailsUtilProvider = interfaceC83974a3;
        this.itinIdentifierGsonParserProvider = interfaceC83974a4;
    }

    public static ItinCheckoutUtilImpl_Factory create(InterfaceC83974a<TripFolderService> interfaceC83974a, InterfaceC83974a<AcceptOrderService> interfaceC83974a2, InterfaceC83974a<ItinFolderDetailsResponseStorageUtil> interfaceC83974a3, InterfaceC83974a<ItinIdentifierGsonParserInterface> interfaceC83974a4) {
        return new ItinCheckoutUtilImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ItinCheckoutUtilImpl newInstance(TripFolderService tripFolderService, AcceptOrderService acceptOrderService, ItinFolderDetailsResponseStorageUtil itinFolderDetailsResponseStorageUtil, ItinIdentifierGsonParserInterface itinIdentifierGsonParserInterface) {
        return new ItinCheckoutUtilImpl(tripFolderService, acceptOrderService, itinFolderDetailsResponseStorageUtil, itinIdentifierGsonParserInterface);
    }

    @Override // xt3.InterfaceC83974a
    public ItinCheckoutUtilImpl get() {
        return newInstance(this.tripFolderServiceProvider.get(), this.acceptOrderServiceProvider.get(), this.folderDetailsUtilProvider.get(), this.itinIdentifierGsonParserProvider.get());
    }
}
