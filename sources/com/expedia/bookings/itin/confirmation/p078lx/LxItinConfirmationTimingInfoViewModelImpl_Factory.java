package com.expedia.bookings.itin.confirmation.p078lx;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.utils.DateRangeUtils;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LxItinConfirmationTimingInfoViewModelImpl_Factory implements InterfaceC86007c<LxItinConfirmationTimingInfoViewModelImpl> {
    private final InterfaceC83974a<DateRangeUtils> dateRangeUtilsProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LxItinConfirmationTimingInfoViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<DateRangeUtils> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.dateRangeUtilsProvider = interfaceC83974a3;
    }

    public static LxItinConfirmationTimingInfoViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<DateRangeUtils> interfaceC83974a3) {
        return new LxItinConfirmationTimingInfoViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LxItinConfirmationTimingInfoViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, StringSource stringSource, DateRangeUtils dateRangeUtils) {
        return new LxItinConfirmationTimingInfoViewModelImpl(itinConfirmationRepository, stringSource, dateRangeUtils);
    }

    @Override // xt3.InterfaceC83974a
    public LxItinConfirmationTimingInfoViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.stringSourceProvider.get(), this.dateRangeUtilsProvider.get());
    }
}
