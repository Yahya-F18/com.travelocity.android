package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookingservicing.common.di.BookingServicingModule_ProvideBookingServicingActionFactoryFactory */
/* loaded from: classes5.dex */
public final class C13049x3661296 implements InterfaceC86007c<BookingServicingActionFactory> {
    private final InterfaceC83974a<BookingServicingActionFactoryImpl> implProvider;

    public C13049x3661296(InterfaceC83974a<BookingServicingActionFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C13049x3661296 create(InterfaceC83974a<BookingServicingActionFactoryImpl> interfaceC83974a) {
        return new C13049x3661296(interfaceC83974a);
    }

    public static BookingServicingActionFactory provideBookingServicingActionFactory(BookingServicingActionFactoryImpl bookingServicingActionFactoryImpl) {
        return (BookingServicingActionFactory) C86010f.m270122e(BookingServicingModule.INSTANCE.provideBookingServicingActionFactory(bookingServicingActionFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BookingServicingActionFactory get() {
        return provideBookingServicingActionFactory(this.implProvider.get());
    }
}
