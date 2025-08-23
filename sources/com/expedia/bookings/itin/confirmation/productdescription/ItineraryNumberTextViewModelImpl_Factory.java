package com.expedia.bookings.itin.confirmation.productdescription;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItineraryNumberTextViewModelImpl_Factory implements InterfaceC86007c<ItineraryNumberTextViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ItineraryNumberTextViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.repositoryProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static ItineraryNumberTextViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new ItineraryNumberTextViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ItineraryNumberTextViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, StringSource stringSource) {
        return new ItineraryNumberTextViewModelImpl(itinConfirmationRepository, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ItineraryNumberTextViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.stringSourceProvider.get());
    }
}
