package com.expedia.bookingservicing.search.reshop.view;

import a62.AbstractC0300e;
import a62.FlightListingLoadedFlightSearch;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cm1.EnumC8388a;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.search.reshop.p103vm.FlightSearchListingsVm;
import com.expedia.bookingservicing.search.reshop.p103vm.ReshopDetailsAndFaresVm;
import com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import dm1.BookingServicingFsrViewAdtData;
import e52.C24080m0;
import e62.AbstractC24247a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import p714wr.FlightsDetailsAndFaresPresentation;
import p760y0.SnapshotStateMap;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$SearchResultsScreenContent$5$2$1 implements Function4<EnumC8388a, BookingServicingFsrViewAdtData, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ ContextInput $context;
    final /* synthetic */ FlightSearchListingsVm $flightSearchListingsVm;
    final /* synthetic */ BookingServicingSearchInputs $input;
    final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;
    final /* synthetic */ ReshopDetailsAndFaresVm $reshopDetailsAndFaresVm;
    final /* synthetic */ LazyListState $scrollState;
    final /* synthetic */ SearchResultsScreenVm $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsScreenKt$SearchResultsScreenContent$5$2$1(BookingServicingSearchInputs bookingServicingSearchInputs, FlightSearchListingsVm flightSearchListingsVm, LazyListState lazyListState, Function1<? super BookingServicingAction, Unit> function1, ReshopDetailsAndFaresVm reshopDetailsAndFaresVm, SearchResultsScreenVm searchResultsScreenVm, ContextInput contextInput) {
        this.$input = bookingServicingSearchInputs;
        this.$flightSearchListingsVm = flightSearchListingsVm;
        this.$scrollState = lazyListState;
        this.$onAction = function1;
        this.$reshopDetailsAndFaresVm = reshopDetailsAndFaresVm;
        this.$viewModel = searchResultsScreenVm;
        this.$context = contextInput;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(final FlightSearchListingsVm flightSearchListingsVm, final BookingServicingSearchInputs bookingServicingSearchInputs, final Function1 function1, final SearchResultsScreenVm searchResultsScreenVm, final ContextInput contextInput, ReshopDetailsAndFaresVm reshopDetailsAndFaresVm, SnapshotStateMap snapshotStateMap, AbstractC24247a action) {
        FlightListingLoadedFlightSearch data;
        Map<String, FlightsDetailsAndFaresPresentation> mapM848b;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC24247a.d) {
            AbstractC0300e abstractC0300e = flightSearchListingsVm.getLoadedQueryResponse().getValue().get(Integer.valueOf(bookingServicingSearchInputs.getLegNumber()));
            if (abstractC0300e != null && (data = abstractC0300e.getData()) != null && (mapM848b = data.m848b()) != null && (flightsDetailsAndFaresPresentation = mapM848b.get(((AbstractC24247a.d) action).getData())) != null) {
                DetailsAndFaresViewModel.setPresentationData$default(reshopDetailsAndFaresVm, flightsDetailsAndFaresPresentation, bookingServicingSearchInputs.getLegNumber(), false, 0, null, null, false, 124, null);
                C24080m0.f85030a.m70970c(DetailsAndFaresExtensionsKt.getDialogIdString$default(flightsDetailsAndFaresPresentation, false, 1, null), snapshotStateMap);
            }
        } else if (action instanceof AbstractC24247a.b) {
            function1.invoke(new BookingServicingAction.NavBackAction(null));
        } else if (action instanceof AbstractC24247a.a) {
            searchResultsScreenVm.retrySearch(bookingServicingSearchInputs, contextInput, flightSearchListingsVm, false, new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchResultsScreenKt$SearchResultsScreenContent$5$2$1.invoke$lambda$6$lambda$5$lambda$2(function1);
                }
            });
        } else if (action instanceof AbstractC24247a.c.FlightsAction) {
            SearchResultsScreenKt.handleNoListingAction(((AbstractC24247a.c.FlightsAction) action).getAction(), new Function1() { // from class: com.expedia.bookingservicing.search.reshop.view.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SearchResultsScreenKt$SearchResultsScreenContent$5$2$1.invoke$lambda$6$lambda$5$lambda$4(searchResultsScreenVm, bookingServicingSearchInputs, contextInput, flightSearchListingsVm, function1, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$2(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(SearchResultsScreenVm searchResultsScreenVm, BookingServicingSearchInputs bookingServicingSearchInputs, ContextInput contextInput, FlightSearchListingsVm flightSearchListingsVm, final Function1 function1, boolean z14) {
        searchResultsScreenVm.retrySearch(bookingServicingSearchInputs, contextInput, flightSearchListingsVm, z14, new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchResultsScreenKt$SearchResultsScreenContent$5$2$1.invoke$lambda$6$lambda$5$lambda$4$lambda$3(function1);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(EnumC8388a enumC8388a, BookingServicingFsrViewAdtData bookingServicingFsrViewAdtData, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(enumC8388a, bookingServicingFsrViewAdtData, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(EnumC8388a searchType, BookingServicingFsrViewAdtData bookingServicingFsrViewAdtData, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048a.mo12268t(searchType) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048a.mo12268t(bookingServicingFsrViewAdtData) : interfaceC3048a.mo12203Q(bookingServicingFsrViewAdtData) ? 32 : 16;
        }
        if ((i15 & 147) == 146 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-278111496, i15, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenContent.<anonymous>.<anonymous>.<anonymous> (SearchResultsScreen.kt:263)");
        }
        if (searchType == EnumC8388a.f42844d) {
            interfaceC3048a.mo12271u(1086875351);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C24080m0.f85030a.m70969b();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
            interfaceC3048a.mo12262r();
            int legNumber = this.$input.getLegNumber();
            FlightSearchListingsVm flightSearchListingsVm = this.$flightSearchListingsVm;
            BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
            LazyListState lazyListState = this.$scrollState;
            Function1<BookingServicingAction, Unit> function1 = this.$onAction;
            interfaceC3048a.mo12271u(1086896846);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$flightSearchListingsVm) | interfaceC3048a.mo12203Q(this.$input) | interfaceC3048a.mo12203Q(this.$reshopDetailsAndFaresVm) | interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12203Q(this.$context);
            final FlightSearchListingsVm flightSearchListingsVm2 = this.$flightSearchListingsVm;
            final BookingServicingSearchInputs bookingServicingSearchInputs2 = this.$input;
            final Function1<BookingServicingAction, Unit> function12 = this.$onAction;
            final SearchResultsScreenVm searchResultsScreenVm = this.$viewModel;
            final ContextInput contextInput = this.$context;
            final ReshopDetailsAndFaresVm reshopDetailsAndFaresVm = this.$reshopDetailsAndFaresVm;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                Function1 function13 = new Function1() { // from class: com.expedia.bookingservicing.search.reshop.view.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsScreenKt$SearchResultsScreenContent$5$2$1.invoke$lambda$6$lambda$5(flightSearchListingsVm2, bookingServicingSearchInputs2, function12, searchResultsScreenVm, contextInput, reshopDetailsAndFaresVm, snapshotStateMap, (AbstractC24247a) obj);
                    }
                };
                interfaceC3048a.mo12187I(function13);
                objMo12199O2 = function13;
            }
            interfaceC3048a.mo12262r();
            SearchResultsScreenKt.ReshopSearchFlightContent(flightSearchListingsVm, legNumber, snapshotStateMap, bookingServicingSearchInputs, bookingServicingFsrViewAdtData, lazyListState, function1, (Function1) objMo12199O2, this.$reshopDetailsAndFaresVm, null, interfaceC3048a, (BookingServicingFsrViewAdtData.f77502c << 12) | 384 | ((i15 << 9) & 57344), 512);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
