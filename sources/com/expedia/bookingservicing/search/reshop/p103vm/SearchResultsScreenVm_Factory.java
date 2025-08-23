package com.expedia.bookingservicing.search.reshop.p103vm;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import com.expedia.bookingservicing.search.reshop.tracking.SearchScreenTracking;
import gm1.C30346c;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SearchResultsScreenVm_Factory implements InterfaceC86007c<SearchResultsScreenVm> {
    private final InterfaceC83974a<BookingServicingActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<C30346c> bookingServicingFlightSortAndFilterUseCaseProvider;
    private final InterfaceC83974a<BookingServicingKeyComponents> bookingServicingKeyComponentsProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<SearchScreenTracking> trackingProvider;

    public SearchResultsScreenVm_Factory(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<SearchScreenTracking> interfaceC83974a2, InterfaceC83974a<C30346c> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a6) {
        this.actionFactoryProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
        this.bookingServicingFlightSortAndFilterUseCaseProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.rumTrackerProvider = interfaceC83974a5;
        this.bookingServicingKeyComponentsProvider = interfaceC83974a6;
    }

    public static SearchResultsScreenVm_Factory create(InterfaceC83974a<BookingServicingActionFactory> interfaceC83974a, InterfaceC83974a<SearchScreenTracking> interfaceC83974a2, InterfaceC83974a<C30346c> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<BookingServicingKeyComponents> interfaceC83974a6) {
        return new SearchResultsScreenVm_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static SearchResultsScreenVm newInstance(BookingServicingActionFactory bookingServicingActionFactory, SearchScreenTracking searchScreenTracking, C30346c c30346c, TnLEvaluator tnLEvaluator, InterfaceC72640c0 interfaceC72640c0, BookingServicingKeyComponents bookingServicingKeyComponents) {
        return new SearchResultsScreenVm(bookingServicingActionFactory, searchScreenTracking, c30346c, tnLEvaluator, interfaceC72640c0, bookingServicingKeyComponents);
    }

    @Override // xt3.InterfaceC83974a
    public SearchResultsScreenVm get() {
        return newInstance(this.actionFactoryProvider.get(), this.trackingProvider.get(), this.bookingServicingFlightSortAndFilterUseCaseProvider.get(), this.tnLEvaluatorProvider.get(), this.rumTrackerProvider.get(), this.bookingServicingKeyComponentsProvider.get());
    }
}
