package com.expedia.bookingservicing.shared.p104vm;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingVm_Factory implements InterfaceC86007c<BookingServicingVm> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public BookingServicingVm_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static BookingServicingVm_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new BookingServicingVm_Factory(interfaceC83974a);
    }

    public static BookingServicingVm newInstance(TnLEvaluator tnLEvaluator) {
        return new BookingServicingVm(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public BookingServicingVm get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
