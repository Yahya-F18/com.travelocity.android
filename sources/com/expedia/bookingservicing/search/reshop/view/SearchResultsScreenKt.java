package com.expedia.bookingservicing.search.reshop.view;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2747h1;
import androidx.compose.material.C2821u2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.common.util.ExtensionsKt;
import com.expedia.bookingservicing.common.views.BookingServicingBexToolbarData;
import com.expedia.bookingservicing.common.views.BookingServicingBexToolbarKt;
import com.expedia.bookingservicing.common.views.SortAndFilterButtonKt;
import com.expedia.bookingservicing.search.reshop.p103vm.FlightSearchListingsVm;
import com.expedia.bookingservicing.search.reshop.p103vm.ReshopDetailsAndFaresVm;
import com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm;
import com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.C14424R;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import dm1.BookingServicingFsrViewAdtData;
import dm1.BookingServicingSearchQueryContent;
import dm1.C22448n;
import e62.AbstractC24249c;
import gm1.BookingServicingFlightSortAndFilterInputs;
import h62.FlightListingsQueryInputs;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma.AbstractC46506w0;
import md0.BookingServicingFlightSearchCriteriaInput;
import md0.BookingServicingSearchCriteriaInput;
import md0.BookingServicingStrategyInput;
import md0.BooleanValueInput;
import md0.ContextInput;
import md0.DateValueInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.NumberValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.qz0;
import md0.ud1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p061cj.AndroidBookingServicingFlightsSortAndFilterQuery;
import p415lq.FlightsAction;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import p723x0.C81225c;
import p760y0.SnapshotStateMap;
import p813zj.ShoppingSortAndFilters;
import p813zj.UiFloatingActionButton;
import re.BookingServicingClientActionFragment;
import re.BookingServicingSearchResponseFragment;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import ul1.C75956s;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import zq2.C88367q2;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\u001aK\u0010\f\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0085\u0001\u0010\u001e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102#\u0010\u0016\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00020\u0000H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aC\u0010 \u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b \u0010!\u001a\u008d\u0001\u00100\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\b2\n\u0010%\u001a\u00060#j\u0002`$2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00170&2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010/\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b0\u00101\u001a!\u00103\u001a\u00020\u00022\u0006\u00102\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0007¢\u0006\u0004\b3\u00104\u001a-\u0010:\u001a\u0004\u0018\u00010'2\b\u00106\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u00020#H\u0007¢\u0006\u0004\b:\u0010;\u001a-\u0010<\u001a\u0004\u0018\u00010'2\b\u00106\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u00020#H\u0007¢\u0006\u0004\b<\u0010;\u001a%\u0010@\u001a\u00020?*\u00020\u00042\u0006\u0010>\u001a\u00020=2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b@\u0010A\u001a%\u0010C\u001a\u00020B*\u00020\u00042\u0006\u0010>\u001a\u00020=2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\bC\u0010D\u001a\u001b\u0010E\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\bE\u0010F\u001a<\u0010K\u001a\u00020\u00022\b\u0010H\u001a\u0004\u0018\u00010G2!\u0010J\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u00020\u0000H\u0000¢\u0006\u0004\bK\u0010L\u001a'\u0010O\u001a\u00020\u00022\b\u0010N\u001a\u0004\u0018\u00010M2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\bO\u0010P\u001a'\u0010R\u001a\u00020\u00022\b\u0010N\u001a\u0004\u0018\u00010M2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0001¢\u0006\u0004\bR\u0010S¨\u0006W²\u0006\u000e\u0010T\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\nX\u008a\u0084\u0002²\u0006\u001c\u0010V\u001a\u0012\u0012\b\u0012\u00060#j\u0002`$\u0012\u0004\u0012\u00020M0U8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "onAction", "Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "input", "Lcom/expedia/bookingservicing/search/reshop/vm/SearchResultsScreenVm;", "viewModel", "Lcom/expedia/bookingservicing/search/reshop/vm/FlightSearchListingsVm;", "flightSearchListingsVm", "Lcom/expedia/bookingservicing/search/reshop/vm/ReshopDetailsAndFaresVm;", "reshopDetailsAndFaresVm", "SearchResultsScreen", "(Lkotlin/jvm/functions/Function1;Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lcom/expedia/bookingservicing/search/reshop/vm/SearchResultsScreenVm;Lcom/expedia/bookingservicing/search/reshop/vm/FlightSearchListingsVm;Lcom/expedia/bookingservicing/search/reshop/vm/ReshopDetailsAndFaresVm;Landroidx/compose/runtime/a;II)V", "Lmd0/ge3;", "sortAndFilterInputs", "Luz2/d;", "Lcj/a$b;", "sortAndFilterState", "Lkotlin/ParameterName;", "name", "updatedInput", "onSortAndFilterUpdated", "", "showSortAndFilterButton", "Lkotlin/Function0;", "toolbarContent", "Landroidx/compose/ui/Modifier;", "modifier", "content", "SearchResultsScreenWrapper", "(Lmd0/ge3;Luz2/d;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "SearchResultsScreenContent", "(Lkotlin/jvm/functions/Function1;Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lcom/expedia/bookingservicing/search/reshop/vm/SearchResultsScreenVm;Lcom/expedia/bookingservicing/search/reshop/vm/FlightSearchListingsVm;Lcom/expedia/bookingservicing/search/reshop/vm/ReshopDetailsAndFaresVm;Landroidx/compose/runtime/a;I)V", "flightListingsVm", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "Ly0/x;", "", "dialogState", "Ldm1/c;", "adtData", "Landroidx/compose/foundation/lazy/LazyListState;", "scrollState", "Le62/a;", "onListingAction", "detailsAndFaresVm", "ReshopSearchFlightContent", "(Lcom/expedia/bookingservicing/search/reshop/vm/FlightSearchListingsVm;ILy0/x;Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Ldm1/c;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookingservicing/search/reshop/vm/ReshopDetailsAndFaresVm;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", CancelUrlParams.obid, "ReshopSearchLeadingSection", "(Ljava/lang/String;Ldm1/c;Landroidx/compose/runtime/a;I)V", "Lmd0/ud1;", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "leg", "getReshopSearchTitle", "(Lmd0/ud1;Lcom/expedia/bookings/data/flights/FlightSearchParams;ILandroidx/compose/runtime/a;I)Ljava/lang/String;", "getReshopSearchSubTitle", "Lmd0/u40;", "context", "Lh62/c;", "toFlightListingsQueryInputs", "(Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lmd0/u40;Lmd0/ge3;)Lh62/c;", "Lgm1/a;", "toFlightSearchAndFilterInput", "(Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lmd0/u40;Lmd0/ge3;)Lgm1/a;", "replaceNullFiltersWithEmptyList", "(Lmd0/ge3;)Lmd0/ge3;", "Llq/p1;", "noListingAction", "resetFilters", "retryAction", "handleNoListingAction", "(Llq/p1;Lkotlin/jvm/functions/Function1;)V", "Le62/c;", "flightListingsUIState", "LogStateErrors", "(Le62/c;Luz2/d;Landroidx/compose/runtime/a;I)V", "onUsable", "TrackUsable", "(Le62/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "hasDoneListingsQuery", "", "listingsUiState", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt {

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$SearchResultsScreenContent$4 */
    public static final class C131604 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ BookingServicingSearchInputs $input;
        final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;
        final /* synthetic */ LazyListState $scrollState;
        final /* synthetic */ String $title;

        /* JADX WARN: Multi-variable type inference failed */
        public C131604(String str, BookingServicingSearchInputs bookingServicingSearchInputs, Function1<? super BookingServicingAction, Unit> function1, LazyListState lazyListState) {
            this.$title = str;
            this.$input = bookingServicingSearchInputs;
            this.$onAction = function1;
            this.$scrollState = lazyListState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$1$lambda$0(LazyListState lazyListState) {
            return lazyListState.m7713o() >= 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function1 function1) {
            function1.invoke(new BookingServicingAction.NavBackAction(null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-736676103, i14, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenContent.<anonymous> (SearchResultsScreen.kt:217)");
            }
            String str = this.$title;
            if (str == null) {
                str = "";
            }
            BookingServicingBexToolbarData bookingServicingBexToolbarData = new BookingServicingBexToolbarData(str, SearchResultsScreenKt.getReshopSearchSubTitle(this.$input.getTripType(), this.$input.getParams(), this.$input.getLegNumber(), interfaceC3048a, 0));
            interfaceC3048a.mo12271u(-1253026968);
            final LazyListState lazyListState = this.$scrollState;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SearchResultsScreenKt.C131604.invoke$lambda$1$lambda$0(lazyListState));
                    }
                });
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            boolean zBooleanValue = ((Boolean) ((InterfaceC53426d3) objMo12199O).getValue()).booleanValue();
            interfaceC3048a.mo12271u(-1253022922);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
            final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SearchResultsScreenKt.C131604.invoke$lambda$3$lambda$2(function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            BookingServicingBexToolbarKt.BookingServicingBexToolbar(bookingServicingBexToolbarData, false, null, zBooleanValue, (Function0) objMo12199O2, null, null, interfaceC3048a, 48, 100);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$SearchResultsScreenContent$5 */
    public static final class C131615 implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ContextInput $context;
        final /* synthetic */ FlightSearchListingsVm $flightSearchListingsVm;
        final /* synthetic */ InterfaceC53449i1<Boolean> $hasDoneListingsQuery$delegate;
        final /* synthetic */ BookingServicingSearchInputs $input;
        final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;
        final /* synthetic */ ReshopDetailsAndFaresVm $reshopDetailsAndFaresVm;
        final /* synthetic */ LazyListState $scrollState;
        final /* synthetic */ InterfaceC53426d3<ShoppingSearchCriteriaInput> $sortAndFilterInputs$delegate;
        final /* synthetic */ SearchResultsScreenVm $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C131615(BookingServicingSearchInputs bookingServicingSearchInputs, InterfaceC53449i1<Boolean> interfaceC53449i1, SearchResultsScreenVm searchResultsScreenVm, ContextInput contextInput, InterfaceC53426d3<ShoppingSearchCriteriaInput> interfaceC53426d3, FlightSearchListingsVm flightSearchListingsVm, Function1<? super BookingServicingAction, Unit> function1, LazyListState lazyListState, ReshopDetailsAndFaresVm reshopDetailsAndFaresVm) {
            this.$input = bookingServicingSearchInputs;
            this.$hasDoneListingsQuery$delegate = interfaceC53449i1;
            this.$viewModel = searchResultsScreenVm;
            this.$context = contextInput;
            this.$sortAndFilterInputs$delegate = interfaceC53426d3;
            this.$flightSearchListingsVm = flightSearchListingsVm;
            this.$onAction = function1;
            this.$scrollState = lazyListState;
            this.$reshopDetailsAndFaresVm = reshopDetailsAndFaresVm;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$2$lambda$1(Function1 function1, SearchResultsScreenVm searchResultsScreenVm, BookingServicingClientActionFragment action) {
            Intrinsics.checkNotNullParameter(action, "action");
            function1.invoke(searchResultsScreenVm.handleServicingAction(action));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(BookingServicingSearchResponseFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(modifier) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-827585885, i15, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenContent.<anonymous> (SearchResultsScreen.kt:230)");
            }
            BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
            interfaceC3048a.mo12271u(-1253017400);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$input) | interfaceC3048a.mo12268t(this.$hasDoneListingsQuery$delegate) | interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12268t(this.$sortAndFilterInputs$delegate) | interfaceC3048a.mo12268t(this.$flightSearchListingsVm);
            BookingServicingSearchInputs bookingServicingSearchInputs2 = this.$input;
            SearchResultsScreenVm searchResultsScreenVm = this.$viewModel;
            ContextInput contextInput = this.$context;
            FlightSearchListingsVm flightSearchListingsVm = this.$flightSearchListingsVm;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$hasDoneListingsQuery$delegate;
            InterfaceC53426d3<ShoppingSearchCriteriaInput> interfaceC53426d3 = this.$sortAndFilterInputs$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new SearchResultsScreenKt$SearchResultsScreenContent$5$1$1(bookingServicingSearchInputs2, searchResultsScreenVm, contextInput, flightSearchListingsVm, interfaceC53449i1, interfaceC53426d3, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(bookingServicingSearchInputs, (Function2) objMo12199O, interfaceC3048a, 0);
            Modifier modifierM7571f = C2043r1.m7571f(C1998d1.m7350m(modifier, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), 0.0f, 1, null);
            BookingServicingSearchInputs bookingServicingSearchInputs3 = this.$input;
            final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
            final SearchResultsScreenVm searchResultsScreenVm2 = this.$viewModel;
            FlightSearchListingsVm flightSearchListingsVm2 = this.$flightSearchListingsVm;
            LazyListState lazyListState = this.$scrollState;
            ReshopDetailsAndFaresVm reshopDetailsAndFaresVm = this.$reshopDetailsAndFaresVm;
            ContextInput contextInput2 = this.$context;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(bookingServicingSearchInputs3.getJcid());
            String obid = bookingServicingSearchInputs3.getObid();
            FlightSearchParams params = bookingServicingSearchInputs3.getParams();
            BookingServicingSearchCriteriaInput bookingServicingSearchCriteriaInput = new BookingServicingSearchCriteriaInput(companion2.m146519c(new BookingServicingFlightSearchCriteriaInput(abstractC46506w0M146519c, companion2.m146519c(params != null ? params.getJourneyCriteria() : null), obid)), null, null, 6, null);
            BookingServicingStrategyInput bookingServicingStrategyInput = new BookingServicingStrategyInput(bookingServicingSearchInputs3.getStrategyType().getFlow(), companion2.m146519c(bookingServicingSearchInputs3.getStrategyType().getIntent()), null, 4, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "BookingServicingSearchQuery");
            BookingServicingSearchQueryContent bookingServicingSearchQueryContent = new BookingServicingSearchQueryContent(C76975c.m241308e(-278111496, true, new SearchResultsScreenKt$SearchResultsScreenContent$5$2$1(bookingServicingSearchInputs3, flightSearchListingsVm2, lazyListState, function1, reshopDetailsAndFaresVm, searchResultsScreenVm2, contextInput2), interfaceC3048a, 54));
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-988504328, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$SearchResultsScreenContent$5$2$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i16) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-988504328, i16, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenContent.<anonymous>.<anonymous>.<anonymous> (SearchResultsScreen.kt:260)");
                    }
                    searchResultsScreenVm2.trackUsable();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            interfaceC3048a.mo12271u(1402624504);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(searchResultsScreenVm2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookingservicing.search.reshop.view.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsScreenKt.C131615.invoke$lambda$5$lambda$2$lambda$1(function1, searchResultsScreenVm2, (BookingServicingClientActionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1402631803);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.bookingservicing.search.reshop.view.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsScreenKt.C131615.invoke$lambda$5$lambda$4$lambda$3((BookingServicingSearchResponseFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C22448n.m65597b(null, bookingServicingSearchCriteriaInput, bookingServicingStrategyInput, null, null, null, false, interfaceC76973aM241308e, null, null, modifierM15206a, function12, (Function1) objMo12199O3, bookingServicingSearchQueryContent, interfaceC3048a, 12582912, (BookingServicingSearchQueryContent.f77505b << 9) | 390, 889);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$SearchResultsScreenWrapper$1 */
    public static final class C131621 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<ShoppingSearchCriteriaInput, Unit> $onSortAndFilterUpdated;
        final /* synthetic */ InterfaceC84103o0 $scope;
        final /* synthetic */ C2738f2 $showSortAndFilter;
        final /* synthetic */ ShoppingSearchCriteriaInput $sortAndFilterInputs;
        final /* synthetic */ AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> $sortAndFilterState;

        /* JADX WARN: Multi-variable type inference failed */
        public C131621(AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> abstractC76863d, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1<? super ShoppingSearchCriteriaInput, Unit> function1) {
            this.$sortAndFilterState = abstractC76863d;
            this.$sortAndFilterInputs = shoppingSearchCriteriaInput;
            this.$scope = interfaceC84103o0;
            this.$showSortAndFilter = c2738f2;
            this.$onSortAndFilterUpdated = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            C84086k.m264625d(interfaceC84103o0, null, null, new SearchResultsScreenKt$SearchResultsScreenWrapper$1$1$1$1$1(c2738f2, null), 3, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Function1 function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, AbstractC46506w0 updatedInputOptional, boolean z14) {
            Intrinsics.checkNotNullParameter(updatedInputOptional, "updatedInputOptional");
            if (!Intrinsics.m123810e(updatedInputOptional.m146515a(), shoppingSearchCriteriaInput)) {
                function1.invoke(updatedInputOptional.m146515a());
            }
            C84086k.m264625d(interfaceC84103o0, null, null, new SearchResultsScreenKt$SearchResultsScreenWrapper$1$1$2$1$1(c2738f2, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AndroidBookingServicingFlightsSortAndFilterQuery.FlightsSearch flightsSearch;
            AndroidBookingServicingFlightsSortAndFilterQuery.UniversalSortAndFilterResult universalSortAndFilterResult;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-57785621, i14, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenWrapper.<anonymous> (SearchResultsScreen.kt:138)");
            }
            AndroidBookingServicingFlightsSortAndFilterQuery.Data dataMo240752a = this.$sortAndFilterState.mo240752a();
            ShoppingSortAndFilters shoppingSortAndFilters = (dataMo240752a == null || (flightsSearch = dataMo240752a.getFlightsSearch()) == null || (universalSortAndFilterResult = flightsSearch.getUniversalSortAndFilterResult()) == null) ? null : universalSortAndFilterResult.getShoppingSortAndFilters();
            if (shoppingSortAndFilters != null) {
                final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.$sortAndFilterInputs;
                final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
                final C2738f2 c2738f2 = this.$showSortAndFilter;
                final Function1<ShoppingSearchCriteriaInput, Unit> function1 = this.$onSortAndFilterUpdated;
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput == null ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : shoppingSearchCriteriaInput;
                interfaceC3048a.mo12271u(-1963859024);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c2738f2);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SearchResultsScreenKt.C131621.invoke$lambda$4$lambda$1$lambda$0(interfaceC84103o0, c2738f2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1963852483);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(shoppingSearchCriteriaInput) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c2738f2);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: com.expedia.bookingservicing.search.reshop.view.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SearchResultsScreenKt.C131621.invoke$lambda$4$lambda$3$lambda$2(shoppingSearchCriteriaInput, function1, interfaceC84103o0, c2738f2, (AbstractC46506w0) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C88367q2.m277976D(null, shoppingSearchCriteriaInput2, shoppingSortAndFilters, null, function0, (Function2) objMo12199O2, null, null, null, null, interfaceC3048a, 0, 969);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ud1.values().length];
            try {
                iArr[ud1.f202151i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ud1.f202150h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ud1.f202149g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[qz0.values().length];
            try {
                iArr2[qz0.f198808y.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[qz0.f198776S.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final void LogStateErrors(final AbstractC24249c abstractC24249c, @NotNull final AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> sortAndFilterState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(sortAndFilterState, "sortAndFilterState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-881871009);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC24249c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(sortAndFilterState) : interfaceC3048aMo12172C.mo12203Q(sortAndFilterState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-881871009, i15, -1, "com.expedia.bookingservicing.search.reshop.view.LogStateErrors (SearchResultsScreen.kt:595)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(451991644);
            int i16 = i15 & 14;
            boolean z14 = false;
            boolean zMo12203Q = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new SearchResultsScreenKt$LogStateErrors$1$1(abstractC24249c, interfaceC74589u, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(abstractC24249c, (Function2) objMo12199O, interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12271u(452007379);
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(sortAndFilterState))) {
                z14 = true;
            }
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | z14;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new SearchResultsScreenKt$LogStateErrors$2$1(sortAndFilterState, interfaceC74589u, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(sortAndFilterState, (Function2) objMo12199O2, interfaceC3048aMo12172C, AbstractC76863d.f311893d | ((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.search.reshop.view.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.LogStateErrors$lambda$25(abstractC24249c, sortAndFilterState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogStateErrors$lambda$25(AbstractC24249c abstractC24249c, AbstractC76863d abstractC76863d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LogStateErrors(abstractC24249c, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ReshopSearchFlightContent(@org.jetbrains.annotations.NotNull final com.expedia.bookingservicing.search.reshop.p103vm.FlightSearchListingsVm r24, final int r25, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r26, final com.expedia.bookingservicing.common.action.BookingServicingSearchInputs r27, final dm1.BookingServicingFsrViewAdtData r28, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.LazyListState r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.bookingservicing.common.action.BookingServicingAction, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super e62.AbstractC24247a, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final com.expedia.bookingservicing.search.reshop.p103vm.ReshopDetailsAndFaresVm r32, androidx.compose.p019ui.Modifier r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt.ReshopSearchFlightContent(com.expedia.bookingservicing.search.reshop.vm.FlightSearchListingsVm, int, y0.x, com.expedia.bookingservicing.common.action.BookingServicingSearchInputs, dm1.c, androidx.compose.foundation.lazy.LazyListState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.expedia.bookingservicing.search.reshop.vm.ReshopDetailsAndFaresVm, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReshopSearchFlightContent$lambda$17$lambda$16(final BookingServicingSearchInputs bookingServicingSearchInputs, final BookingServicingFsrViewAdtData bookingServicingFsrViewAdtData, InterfaceC2252x FlightListingAdditionalViews) {
        Intrinsics.checkNotNullParameter(FlightListingAdditionalViews, "$this$FlightListingAdditionalViews");
        InterfaceC2252x.m8447f(FlightListingAdditionalViews, null, null, C76975c.m241306c(1727298674, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$ReshopSearchFlightContent$2$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1727298674, i14, -1, "com.expedia.bookingservicing.search.reshop.view.ReshopSearchFlightContent.<anonymous>.<anonymous>.<anonymous> (SearchResultsScreen.kt:396)");
                }
                BookingServicingSearchInputs bookingServicingSearchInputs2 = bookingServicingSearchInputs;
                String obid = bookingServicingSearchInputs2 != null ? bookingServicingSearchInputs2.getObid() : null;
                if (obid == null) {
                    obid = "";
                }
                SearchResultsScreenKt.ReshopSearchLeadingSection(obid, bookingServicingFsrViewAdtData, interfaceC3048a, BookingServicingFsrViewAdtData.f77502c << 3);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReshopSearchFlightContent$lambda$19(FlightSearchListingsVm flightSearchListingsVm, int i14, SnapshotStateMap snapshotStateMap, BookingServicingSearchInputs bookingServicingSearchInputs, BookingServicingFsrViewAdtData bookingServicingFsrViewAdtData, LazyListState lazyListState, Function1 function1, Function1 function12, ReshopDetailsAndFaresVm reshopDetailsAndFaresVm, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        ReshopSearchFlightContent(flightSearchListingsVm, i14, snapshotStateMap, bookingServicingSearchInputs, bookingServicingFsrViewAdtData, lazyListState, function1, function12, reshopDetailsAndFaresVm, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void ReshopSearchLeadingSection(@NotNull String obid, final BookingServicingFsrViewAdtData bookingServicingFsrViewAdtData, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(obid, "obid");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(695807923);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(obid) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bookingServicingFsrViewAdtData) : interfaceC3048aMo12172C.mo12203Q(bookingServicingFsrViewAdtData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = obid;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(695807923, i15, -1, "com.expedia.bookingservicing.search.reshop.view.ReshopSearchLeadingSection (SearchResultsScreen.kt:431)");
            }
            String heading = bookingServicingFsrViewAdtData != null ? bookingServicingFsrViewAdtData.getHeading() : null;
            interfaceC3048aMo12172C.mo12271u(384355664);
            if (heading != null) {
                C18400a1.m45686b(heading, AbstractC52077e.f.f208203b, null, null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.f.f208212k << 3) | 24576, 236);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null), interfaceC3048aMo12172C, 0);
            C75956s.m237967b(null, true, obid, EnumC81214a.f335355e, EnumC76865f.f311914f, null, false, null, null, null, C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "ReshopSearchObidCardTag"), interfaceC3048aMo12172C, ((i15 << 6) & 896) | 27696, 6, 993);
            str = obid;
            C18452r.m46347a(C1998d1.m7350m(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 1, null), interfaceC3048aMo12172C, 0);
            String priceDisclaimer = bookingServicingFsrViewAdtData != null ? bookingServicingFsrViewAdtData.getPriceDisclaimer() : null;
            if (priceDisclaimer == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a(priceDisclaimer, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 60);
                C2049t1.m7612a(C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048a2, i16), 1, null), interfaceC3048a2, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.search.reshop.view.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.ReshopSearchLeadingSection$lambda$22(str, bookingServicingFsrViewAdtData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReshopSearchLeadingSection$lambda$22(String str, BookingServicingFsrViewAdtData bookingServicingFsrViewAdtData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ReshopSearchLeadingSection(str, bookingServicingFsrViewAdtData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SearchResultsScreen(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.bookingservicing.common.action.BookingServicingAction, kotlin.Unit> r22, final com.expedia.bookingservicing.common.action.BookingServicingSearchInputs r23, com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm r24, com.expedia.bookingservicing.search.reshop.p103vm.FlightSearchListingsVm r25, com.expedia.bookingservicing.search.reshop.p103vm.ReshopDetailsAndFaresVm r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt.SearchResultsScreen(kotlin.jvm.functions.Function1, com.expedia.bookingservicing.common.action.BookingServicingSearchInputs, com.expedia.bookingservicing.search.reshop.vm.SearchResultsScreenVm, com.expedia.bookingservicing.search.reshop.vm.FlightSearchListingsVm, com.expedia.bookingservicing.search.reshop.vm.ReshopDetailsAndFaresVm, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsScreen$lambda$0(Function1 function1, BookingServicingSearchInputs bookingServicingSearchInputs, SearchResultsScreenVm searchResultsScreenVm, FlightSearchListingsVm flightSearchListingsVm, ReshopDetailsAndFaresVm reshopDetailsAndFaresVm, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        SearchResultsScreen(function1, bookingServicingSearchInputs, searchResultsScreenVm, flightSearchListingsVm, reshopDetailsAndFaresVm, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SearchResultsScreenContent(final Function1<? super BookingServicingAction, Unit> function1, final BookingServicingSearchInputs bookingServicingSearchInputs, final SearchResultsScreenVm searchResultsScreenVm, final FlightSearchListingsVm flightSearchListingsVm, final ReshopDetailsAndFaresVm reshopDetailsAndFaresVm, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1196260975);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bookingServicingSearchInputs) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchResultsScreenVm) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(flightSearchListingsVm) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reshopDetailsAndFaresVm) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1196260975, i15, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenContent (SearchResultsScreen.kt:196)");
            }
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(162858407);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(searchResultsScreenVm);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new SearchResultsScreenKt$SearchResultsScreenContent$1$1(searchResultsScreenVm, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            String reshopSearchTitle = getReshopSearchTitle(bookingServicingSearchInputs.getTripType(), bookingServicingSearchInputs.getParams(), bookingServicingSearchInputs.getLegNumber(), interfaceC3048aMo12172C, 0);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(162865556);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SearchResultsScreenKt.SearchResultsScreenContent$lambda$4$lambda$3();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(searchResultsScreenVm.getSortAndFilterState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(searchResultsScreenVm.getSortAndFilterInput(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c3 = C77246a.m242495c(flightSearchListingsVm.getUiState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(162876125);
            if (searchResultsScreenVm.getAllowTelemetry()) {
                LogStateErrors(SearchResultsScreenContent$lambda$9(interfaceC53426d3M242495c3).get(Integer.valueOf(bookingServicingSearchInputs.getLegNumber())), SearchResultsScreenContent$lambda$7(interfaceC53426d3M242495c), interfaceC3048aMo12172C, AbstractC76863d.f311893d << 3);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC24249c abstractC24249c = SearchResultsScreenContent$lambda$9(interfaceC53426d3M242495c3).get(Integer.valueOf(bookingServicingSearchInputs.getLegNumber()));
            interfaceC3048aMo12172C.mo12271u(162880822);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(searchResultsScreenVm);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SearchResultsScreenKt.SearchResultsScreenContent$lambda$11$lambda$10(searchResultsScreenVm);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            TrackUsable(abstractC24249c, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0);
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputSearchResultsScreenContent$lambda$8 = SearchResultsScreenContent$lambda$8(interfaceC53426d3M242495c2);
            AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> abstractC76863dSearchResultsScreenContent$lambda$7 = SearchResultsScreenContent$lambda$7(interfaceC53426d3M242495c);
            interfaceC3048aMo12172C.mo12271u(162887091);
            boolean zMo12203Q3 = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(searchResultsScreenVm) | interfaceC3048aMo12172C.mo12203Q(bookingServicingSearchInputs) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.bookingservicing.search.reshop.view.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsScreenKt.SearchResultsScreenContent$lambda$13$lambda$12(searchResultsScreenVm, bookingServicingSearchInputs, contextInputM209675E, flightSearchListingsVm, (ShoppingSearchCriteriaInput) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            SearchResultsScreenWrapper(shoppingSearchCriteriaInputSearchResultsScreenContent$lambda$8, abstractC76863dSearchResultsScreenContent$lambda$7, (Function1) objMo12199O4, SearchResultsScreenContent$lambda$9(interfaceC53426d3M242495c3).get(Integer.valueOf(bookingServicingSearchInputs.getLegNumber())) instanceof AbstractC24249c.b.a, C76975c.m241308e(-736676103, true, new C131604(reshopSearchTitle, bookingServicingSearchInputs, function1, lazyListStateM7737c), interfaceC3048aMo12172C, 54), C76975c.m241308e(-827585885, true, new C131615(bookingServicingSearchInputs, interfaceC53449i1, searchResultsScreenVm, contextInputM209675E, interfaceC53426d3M242495c2, flightSearchListingsVm, function1, lazyListStateM7737c, reshopDetailsAndFaresVm), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 221184);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.search.reshop.view.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.SearchResultsScreenContent$lambda$14(function1, bookingServicingSearchInputs, searchResultsScreenVm, flightSearchListingsVm, reshopDetailsAndFaresVm, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsScreenContent$lambda$11$lambda$10(SearchResultsScreenVm searchResultsScreenVm) {
        searchResultsScreenVm.trackUsable();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsScreenContent$lambda$13$lambda$12(SearchResultsScreenVm searchResultsScreenVm, BookingServicingSearchInputs bookingServicingSearchInputs, ContextInput contextInput, FlightSearchListingsVm flightSearchListingsVm, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        searchResultsScreenVm.makeSearch(bookingServicingSearchInputs, contextInput, shoppingSearchCriteriaInput, flightSearchListingsVm, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsScreenContent$lambda$14(Function1 function1, BookingServicingSearchInputs bookingServicingSearchInputs, SearchResultsScreenVm searchResultsScreenVm, FlightSearchListingsVm flightSearchListingsVm, ReshopDetailsAndFaresVm reshopDetailsAndFaresVm, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        SearchResultsScreenContent(function1, bookingServicingSearchInputs, searchResultsScreenVm, flightSearchListingsVm, reshopDetailsAndFaresVm, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 SearchResultsScreenContent$lambda$4$lambda$3() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SearchResultsScreenContent$lambda$5(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SearchResultsScreenContent$lambda$6(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    private static final AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> SearchResultsScreenContent$lambda$7(InterfaceC53426d3<? extends AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShoppingSearchCriteriaInput SearchResultsScreenContent$lambda$8(InterfaceC53426d3<ShoppingSearchCriteriaInput> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    private static final Map<Integer, AbstractC24249c> SearchResultsScreenContent$lambda$9(InterfaceC53426d3<? extends Map<Integer, ? extends AbstractC24249c>> interfaceC53426d3) {
        return (Map) interfaceC53426d3.getValue();
    }

    private static final void SearchResultsScreenWrapper(final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, final AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> abstractC76863d, final Function1<? super ShoppingSearchCriteriaInput, Unit> function1, final boolean z14, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1504260331);
        if ((i14 & 6) == 0) {
            shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingSearchCriteriaInput2) ? 4 : 2) | i14;
        } else {
            shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1504260331, i15, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenWrapper (SearchResultsScreen.kt:128)");
            }
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, true, interfaceC3048aMo12172C, 3078, 6);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-57785621, true, new C131621(abstractC76863d, shoppingSearchCriteriaInput2, coroutineScope, c2738f2M10779j, function1), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(Modifier.INSTANCE, "SortAndFilterBottomSheet"), c2738f2M10779j, false, false, false, C76975c.m241308e(670718115, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt.SearchResultsScreenWrapper.2

                /* compiled from: SearchResultsScreen.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$SearchResultsScreenWrapper$2$2, reason: invalid class name */
                public static final class AnonymousClass2 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ InterfaceC84103o0 $scope;
                    final /* synthetic */ C2738f2 $showSortAndFilter;
                    final /* synthetic */ boolean $showSortAndFilterButton;
                    final /* synthetic */ AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> $sortAndFilterState;

                    public AnonymousClass2(boolean z14, AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> abstractC76863d, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                        this.$showSortAndFilterButton = z14;
                        this.$sortAndFilterState = abstractC76863d;
                        this.$scope = interfaceC84103o0;
                        this.$showSortAndFilter = c2738f2;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                        C84086k.m264625d(interfaceC84103o0, null, null, new SearchResultsScreenKt$SearchResultsScreenWrapper$2$2$1$1$1$1(c2738f2, null), 3, null);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        AndroidBookingServicingFlightsSortAndFilterQuery.FlightsSearch flightsSearch;
                        AndroidBookingServicingFlightsSortAndFilterQuery.UniversalSortAndFilterResult universalSortAndFilterResult;
                        ShoppingSortAndFilters shoppingSortAndFilters;
                        ShoppingSortAndFilters.RevealAction revealAction;
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(128144235, i14, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenWrapper.<anonymous>.<anonymous> (SearchResultsScreen.kt:170)");
                        }
                        if (this.$showSortAndFilterButton) {
                            AndroidBookingServicingFlightsSortAndFilterQuery.Data dataMo240752a = this.$sortAndFilterState.mo240752a();
                            UiFloatingActionButton uiFloatingActionButton = (dataMo240752a == null || (flightsSearch = dataMo240752a.getFlightsSearch()) == null || (universalSortAndFilterResult = flightsSearch.getUniversalSortAndFilterResult()) == null || (shoppingSortAndFilters = universalSortAndFilterResult.getShoppingSortAndFilters()) == null || (revealAction = shoppingSortAndFilters.getRevealAction()) == null) ? null : revealAction.getUiFloatingActionButton();
                            if (uiFloatingActionButton != null) {
                                final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
                                final C2738f2 c2738f2 = this.$showSortAndFilter;
                                interfaceC3048a.mo12271u(1158004635);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c2738f2);
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function0() { // from class: com.expedia.bookingservicing.search.reshop.view.v
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SearchResultsScreenKt.C131632.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(interfaceC84103o0, c2738f2);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                SortAndFilterButtonKt.SortAndFilterButton(uiFloatingActionButton, null, (Function0) objMo12199O, interfaceC3048a, 0, 2);
                            }
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(670718115, i16, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenWrapper.<anonymous> (SearchResultsScreen.kt:163)");
                    }
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ReshopSearchResultsScreen");
                    int iM10853a = C2747h1.INSTANCE.m10853a();
                    long surface = ((EGDSColorTheme) interfaceC3048a2.mo12231e(C21585p.m63423d())).getSurface();
                    final Function2<InterfaceC3048a, Integer, Unit> function22 = function2;
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1951567400, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt.SearchResultsScreenWrapper.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1951567400, i17, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenWrapper.<anonymous>.<anonymous> (SearchResultsScreen.kt:166)");
                            }
                            function22.invoke(interfaceC3048a3, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54);
                    InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(128144235, true, new AnonymousClass2(z14, abstractC76863d, coroutineScope, c2738f2M10779j), interfaceC3048a2, 54);
                    final Function3<Modifier, InterfaceC3048a, Integer, Unit> function32 = function3;
                    C2821u2.m11207a(modifierM15206a, null, interfaceC76973aM241308e, null, null, interfaceC76973aM241308e2, iM10853a, false, null, false, null, 0.0f, 0L, 0L, 0L, surface, 0L, C76975c.m241308e(-1859791391, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt.SearchResultsScreenWrapper.2.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a3, int i17) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if ((i17 & 6) == 0) {
                                i17 |= interfaceC3048a3.mo12268t(it) ? 4 : 2;
                            }
                            if ((i17 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1859791391, i17, -1, "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenWrapper.<anonymous>.<anonymous> (SearchResultsScreen.kt:183)");
                            }
                            function32.invoke(C1998d1.m7347j(Modifier.INSTANCE, it), interfaceC3048a3, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 196998, 12582912, 98202);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1769520 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 24);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.search.reshop.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.SearchResultsScreenWrapper$lambda$1(shoppingSearchCriteriaInput, abstractC76863d, function1, z14, function2, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsScreenWrapper$lambda$1(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, AbstractC76863d abstractC76863d, Function1 function1, boolean z14, Function2 function2, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SearchResultsScreenWrapper(shoppingSearchCriteriaInput, abstractC76863d, function1, z14, function2, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TrackUsable(final AbstractC24249c abstractC24249c, @NotNull final Function0<Unit> onUsable, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onUsable, "onUsable");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1361956375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC24249c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUsable) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1361956375, i15, -1, "com.expedia.bookingservicing.search.reshop.view.TrackUsable (SearchResultsScreen.kt:627)");
            }
            interfaceC3048aMo12172C.mo12271u(-535167835);
            int i16 = i15 & 14;
            boolean z14 = (i16 == 4) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new SearchResultsScreenKt$TrackUsable$1$1(abstractC24249c, onUsable, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(abstractC24249c, (Function2) objMo12199O, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.search.reshop.view.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsScreenKt.TrackUsable$lambda$27(abstractC24249c, onUsable, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrackUsable$lambda$27(AbstractC24249c abstractC24249c, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TrackUsable(abstractC24249c, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final String getReshopSearchSubTitle(ud1 ud1Var, FlightSearchParams flightSearchParams, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        String strM130407J;
        interfaceC3048a.mo12271u(997485465);
        if (C3049b.m12463J()) {
            C3049b.m12472S(997485465, i15, -1, "com.expedia.bookingservicing.search.reshop.view.getReshopSearchSubTitle (SearchResultsScreen.kt:491)");
        }
        if (flightSearchParams == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        int adults = flightSearchParams.getAdults() + flightSearchParams.getChildren().size();
        String strM223056a = C71330i.m223056a(C14424R.plurals.number_of_travelers_TEMPLATE, adults, new Object[]{Integer.valueOf(adults)}, interfaceC3048a, 0);
        String airportName = ExtensionsKt.getAirportName(flightSearchParams.getDepartureAirport(i14));
        String airportName2 = ExtensionsKt.getAirportName(flightSearchParams.getArrivalAirport(i14));
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(flightSearchParams.getTravelDate(i14));
        if (ud1Var == ud1.f202149g) {
            interfaceC3048a.mo12271u(-1250369837);
            strM130407J = C41405k.m130407J(C41405k.m130407J(C71330i.m223057b(C14424R.string.flights_results_toolbar_fsr_subtitle_md_TEMPLATE, interfaceC3048a, 0), "{date}", strLocalDateToMMMd, false, 4, null), "{travelers}", strM223056a, false, 4, null);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1250158355);
            strM130407J = C41405k.m130407J(C41405k.m130407J(C41405k.m130407J(C41405k.m130407J(C71330i.m223057b(C14424R.string.flights_results_toolbar_fsr_subtitle_TEMPLATE, interfaceC3048a, 0), "{origin}", airportName, false, 4, null), "{date}", strLocalDateToMMMd, false, 4, null), "{travelers}", strM223056a, false, 4, null), "{destination}", airportName2, false, 4, null);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM130407J;
    }

    public static final String getReshopSearchTitle(ud1 ud1Var, FlightSearchParams flightSearchParams, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        String strM223057b;
        String strM223057b2;
        List<FlightMultiDestinationSearchParam> trips;
        FlightMultiDestinationSearchParam flightMultiDestinationSearchParam;
        SuggestionV4 arrivalAirport;
        interfaceC3048a.mo12271u(618749991);
        if (C3049b.m12463J()) {
            C3049b.m12472S(618749991, i15, -1, "com.expedia.bookingservicing.search.reshop.view.getReshopSearchTitle (SearchResultsScreen.kt:462)");
        }
        int i16 = ud1Var != null ? WhenMappings.$EnumSwitchMapping$0[ud1Var.ordinal()] : -1;
        if (i16 == 1) {
            interfaceC3048a.mo12271u(-185000052);
            if (i14 == 0) {
                interfaceC3048a.mo12271u(-184977546);
                strM223057b = C71330i.m223057b(C14424R.string.flights_results_toolbar_fsr_title_departing_rt_out, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-184845641);
                strM223057b = C71330i.m223057b(C14424R.string.flights_results_toolbar_fsr_title_returning_rt_in, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            strM223057b2 = strM223057b;
            interfaceC3048a.mo12262r();
        } else if (i16 != 2) {
            strM223057b2 = null;
            if (i16 != 3) {
                interfaceC3048a.mo12271u(-184211815);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-184508268);
                String strM223057b3 = C71330i.m223057b(C14424R.string.flights_results_toolbar_fsr_title_md_TEMPLATE, interfaceC3048a, 0);
                if (flightSearchParams != null && (trips = flightSearchParams.getTrips()) != null && (flightMultiDestinationSearchParam = (FlightMultiDestinationSearchParam) CollectionsKt.m123365x0(trips, i14)) != null && (arrivalAirport = flightMultiDestinationSearchParam.getArrivalAirport()) != null) {
                    strM223057b2 = ExtensionsKt.getAirportName(arrivalAirport);
                }
                if (strM223057b2 == null) {
                    strM223057b2 = "";
                }
                strM223057b2 = C41405k.m130407J(strM223057b3, "{destination}", strM223057b2, false, 4, null);
                interfaceC3048a.mo12262r();
            }
        } else {
            interfaceC3048a.mo12271u(-184674366);
            strM223057b2 = C71330i.m223057b(C14424R.string.flights_results_toolbar_fsr_title_departing_ow, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b2;
    }

    public static final void handleNoListingAction(FlightsAction flightsAction, @NotNull Function1<? super Boolean, Unit> retryAction) {
        Intrinsics.checkNotNullParameter(retryAction, "retryAction");
        qz0 type = flightsAction != null ? flightsAction.getType() : null;
        int i14 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i14 == 1) {
            retryAction.invoke(Boolean.TRUE);
        } else {
            if (i14 != 2) {
                return;
            }
            retryAction.invoke(Boolean.FALSE);
        }
    }

    private static final ShoppingSearchCriteriaInput replaceNullFiltersWithEmptyList(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        if (shoppingSearchCriteriaInput == null || shoppingSearchCriteriaInput.m150482g().m146515a() != null || shoppingSearchCriteriaInput.m150481f().m146515a() != null) {
            return shoppingSearchCriteriaInput;
        }
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c = shoppingSearchCriteriaInput.m150478c();
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d = shoppingSearchCriteriaInput.m150479d();
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e = shoppingSearchCriteriaInput.m150480e();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ShoppingSearchCriteriaInput(abstractC46506w0M150478c, abstractC46506w0M150479d, abstractC46506w0M150480e, companion.m146519c(C41063f.m123527n()), companion.m146519c(C41063f.m123527n()));
    }

    @NotNull
    public static final FlightListingsQueryInputs toFlightListingsQueryInputs(@NotNull BookingServicingSearchInputs bookingServicingSearchInputs, @NotNull ContextInput context, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        List<FlightsJourneyCriteriaInput> listM123527n;
        List<FlightsTravelerDetailsInput> listM123527n2;
        Intrinsics.checkNotNullParameter(bookingServicingSearchInputs, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        FlightSearchParams params = bookingServicingSearchInputs.getParams();
        if (params == null || (listM123527n = params.getJourneyCriteria()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<FlightsJourneyCriteriaInput> list = listM123527n;
        FlightSearchParams params2 = bookingServicingSearchInputs.getParams();
        if (params2 == null || (listM123527n2 = params2.getTravelerDetails()) == null) {
            listM123527n2 = C41063f.m123527n();
        }
        List<FlightsTravelerDetailsInput> list2 = listM123527n2;
        ud1 tripType = bookingServicingSearchInputs.getTripType();
        if (tripType == null) {
            tripType = ud1.f202150h;
        }
        ud1 ud1Var = tripType;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new FlightListingsQueryInputs(context, list, list2, new FlightsSearchContextInput(null, companion.m146519c(bookingServicingSearchInputs.getJcid()), companion.m146519c(bookingServicingSearchInputs.getObid()), null, null, null, ud1Var, 57, null), shoppingSearchCriteriaInput, null, null, null, null, null, null, bookingServicingSearchInputs.getLegNumber(), 1984, null);
    }

    @NotNull
    public static final BookingServicingFlightSortAndFilterInputs toFlightSearchAndFilterInput(@NotNull BookingServicingSearchInputs bookingServicingSearchInputs, @NotNull ContextInput context, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        List<FlightsJourneyCriteriaInput> listM123527n;
        List<FlightsTravelerDetailsInput> listM123527n2;
        Intrinsics.checkNotNullParameter(bookingServicingSearchInputs, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        FlightSearchParams params = bookingServicingSearchInputs.getParams();
        if (params == null || (listM123527n = params.getJourneyCriteria()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<FlightsJourneyCriteriaInput> list = listM123527n;
        FlightSearchParams params2 = bookingServicingSearchInputs.getParams();
        if (params2 == null || (listM123527n2 = params2.getTravelerDetails()) == null) {
            listM123527n2 = C41063f.m123527n();
        }
        List<FlightsTravelerDetailsInput> list2 = listM123527n2;
        ud1 tripType = bookingServicingSearchInputs.getTripType();
        if (tripType == null) {
            tripType = ud1.f202150h;
        }
        ud1 ud1Var = tripType;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new BookingServicingFlightSortAndFilterInputs(context, list, null, replaceNullFiltersWithEmptyList(shoppingSearchCriteriaInput), false, new FlightsSearchContextInput(null, companion.m146519c(bookingServicingSearchInputs.getJcid()), companion.m146519c(bookingServicingSearchInputs.getObid()), null, null, null, ud1Var, 57, null), list2, 20, null);
    }
}
