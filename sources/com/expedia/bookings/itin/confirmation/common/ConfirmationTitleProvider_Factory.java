package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ConfirmationTitleProvider_Factory implements InterfaceC86007c<ConfirmationTitleProvider> {
    private final InterfaceC83974a<ItinConfirmationType> itinConfirmationTypeProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ConfirmationTitleProvider_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationType> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.itinConfirmationTypeProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static ConfirmationTitleProvider_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationType> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new ConfirmationTitleProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ConfirmationTitleProvider newInstance(ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationType itinConfirmationType, StringSource stringSource) {
        return new ConfirmationTitleProvider(itinConfirmationRepository, itinConfirmationType, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ConfirmationTitleProvider get() {
        return newInstance(this.repositoryProvider.get(), this.itinConfirmationTypeProvider.get(), this.stringSourceProvider.get());
    }
}
