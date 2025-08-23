package com.expedia.bookings.itin.confirmation.insuranceoptionality;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinOptionalityViewModelImpl_Factory implements InterfaceC86007c<ItinOptionalityViewModelImpl> {
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ItinOptionalityViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.posInfoProvider = interfaceC83974a3;
    }

    public static ItinOptionalityViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3) {
        return new ItinOptionalityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ItinOptionalityViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, StringSource stringSource, IPOSInfoProvider iPOSInfoProvider) {
        return new ItinOptionalityViewModelImpl(itinConfirmationRepository, stringSource, iPOSInfoProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ItinOptionalityViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.stringSourceProvider.get(), this.posInfoProvider.get());
    }
}
