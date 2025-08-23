package com.expedia.bookingservicing.common.p100di;

import com.expedia.bookingservicing.search.reshop.tracking.SearchScreenTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingModule_ProvideSearchScreenTrackingFactory implements InterfaceC86007c<SearchScreenTracking> {
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;

    public BookingServicingModule_ProvideSearchScreenTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.bexTrackingProvider = interfaceC83974a;
    }

    public static BookingServicingModule_ProvideSearchScreenTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BookingServicingModule_ProvideSearchScreenTrackingFactory(interfaceC83974a);
    }

    public static SearchScreenTracking provideSearchScreenTracking(InterfaceC74590v interfaceC74590v) {
        return (SearchScreenTracking) C86010f.m270122e(BookingServicingModule.INSTANCE.provideSearchScreenTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public SearchScreenTracking get() {
        return provideSearchScreenTracking(this.bexTrackingProvider.get());
    }
}
