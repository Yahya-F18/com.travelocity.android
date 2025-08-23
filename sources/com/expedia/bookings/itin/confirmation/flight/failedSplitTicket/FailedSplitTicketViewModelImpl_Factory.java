package com.expedia.bookings.itin.confirmation.flight.failedSplitTicket;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FailedSplitTicketViewModelImpl_Factory implements InterfaceC86007c<FailedSplitTicketViewModelImpl> {
    private final InterfaceC83974a<DeepLinkHandlerUtil> deepLinkHandlerUtilProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public FailedSplitTicketViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a2, InterfaceC83974a<UriProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4) {
        this.repositoryProvider = interfaceC83974a;
        this.deepLinkHandlerUtilProvider = interfaceC83974a2;
        this.uriProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
    }

    public static FailedSplitTicketViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a2, InterfaceC83974a<UriProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4) {
        return new FailedSplitTicketViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FailedSplitTicketViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, DeepLinkHandlerUtil deepLinkHandlerUtil, UriProvider uriProvider, StringSource stringSource) {
        return new FailedSplitTicketViewModelImpl(itinConfirmationRepository, deepLinkHandlerUtil, uriProvider, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public FailedSplitTicketViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.deepLinkHandlerUtilProvider.get(), this.uriProvider.get(), this.stringSourceProvider.get());
    }
}
