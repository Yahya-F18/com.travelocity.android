package com.expedia.bookingservicing.search.reshop.p103vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.common.action.BookingServicingAnalytics;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.common.util.ExtensionsKt;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import com.expedia.bookingservicing.search.reshop.tracking.SearchScreenTracking;
import com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.performance.tracker.model.ScreenId;
import g62.C29046a;
import gm1.BookingServicingFlightSortAndFilterInputs;
import gm1.C30346c;
import h62.FlightListingsQueryInputs;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p061cj.AndroidBookingServicingFlightsSortAndFilterQuery;
import re.BookingServicingClientActionFragment;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsScreenVm.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J9\u0010,\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J?\u00101\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010.\u001a\u00020*2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100/¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010:R\u001b\u0010?\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR#\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0A0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010DR\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0E8\u0006¢\u0006\f\n\u0004\bK\u0010G\u001a\u0004\bL\u0010IR\u001b\u0010O\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010<\u001a\u0004\bN\u0010>R\u0016\u0010P\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010Q¨\u0006S"}, m122960d2 = {"Lcom/expedia/bookingservicing/search/reshop/vm/SearchResultsScreenVm;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "actionFactory", "Lcom/expedia/bookingservicing/search/reshop/tracking/SearchScreenTracking;", "tracking", "Lgm1/c;", "bookingServicingFlightSortAndFilterUseCase", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "bookingServicingKeyComponents", "<init>", "(Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;Lcom/expedia/bookingservicing/search/reshop/tracking/SearchScreenTracking;Lgm1/c;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;)V", "", "trackScreenStart", "()V", "trackUsable", "Lre/g3;", "action", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "handleServicingAction", "(Lre/g3;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "Lgm1/a;", "inputs", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lxv3/b2;", "makeSortAndFilterQuery", "(Lgm1/a;Lwz2/a;Luz2/f;)Lxv3/b2;", "Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "input", "Lmd0/u40;", "context", "Lmd0/ge3;", "searchCriteriaInput", "Lcom/expedia/bookingservicing/search/reshop/vm/FlightSearchListingsVm;", "flightSearchListingsVm", "", "skipLoadingCall", "makeSearch", "(Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lmd0/u40;Lmd0/ge3;Lcom/expedia/bookingservicing/search/reshop/vm/FlightSearchListingsVm;Z)V", "resetFilters", "Lkotlin/Function0;", "onCantRetry", "retrySearch", "(Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lmd0/u40;Lcom/expedia/bookingservicing/search/reshop/vm/FlightSearchListingsVm;ZLkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "Lcom/expedia/bookingservicing/search/reshop/tracking/SearchScreenTracking;", "getTracking", "()Lcom/expedia/bookingservicing/search/reshop/tracking/SearchScreenTracking;", "Lgm1/c;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ltj0/c0;", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "allowTelemetry$delegate", "Lkotlin/Lazy;", "getAllowTelemetry", "()Z", "allowTelemetry", "Law3/e0;", "Luz2/d;", "Lcj/a$b;", "_sortAndFilterState", "Law3/e0;", "Law3/s0;", "sortAndFilterState", "Law3/s0;", "getSortAndFilterState", "()Law3/s0;", "_sortAndFilterInput", "sortAndFilterInput", "getSortAndFilterInput", "allowServicingPerformanceTracking$delegate", "getAllowServicingPerformanceTracking", "allowServicingPerformanceTracking", "hasTrackedPut", "Z", "hasTrackedViewInit", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsScreenVm extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<ShoppingSearchCriteriaInput> _sortAndFilterInput;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> _sortAndFilterState;

    @NotNull
    private final BookingServicingActionFactory actionFactory;

    /* renamed from: allowServicingPerformanceTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy allowServicingPerformanceTracking;

    /* renamed from: allowTelemetry$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy allowTelemetry;

    @NotNull
    private final C30346c bookingServicingFlightSortAndFilterUseCase;

    @NotNull
    private final BookingServicingKeyComponents bookingServicingKeyComponents;
    private boolean hasTrackedPut;
    private boolean hasTrackedViewInit;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final InterfaceC5625s0<ShoppingSearchCriteriaInput> sortAndFilterInput;

    @NotNull
    private final InterfaceC5625s0<AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> sortAndFilterState;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final SearchScreenTracking tracking;

    /* compiled from: SearchResultsScreenVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookingservicing.search.reshop.vm.SearchResultsScreenVm$makeSortAndFilterQuery$1", m123675f = "SearchResultsScreenVm.kt", m123676l = {91, TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookingservicing.search.reshop.vm.SearchResultsScreenVm$makeSortAndFilterQuery$1 */
    public static final class C131871 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ EnumC81214a $cacheStrategy;
        final /* synthetic */ EnumC76865f $fetchStrategy;
        final /* synthetic */ BookingServicingFlightSortAndFilterInputs $inputs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C131871(BookingServicingFlightSortAndFilterInputs c30344a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super C131871> continuation) {
            super(2, continuation);
            this.$inputs = c30344a;
            this.$cacheStrategy = enumC81214a;
            this.$fetchStrategy = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchResultsScreenVm.this.new C131871(this.$inputs, this.$cacheStrategy, this.$fetchStrategy, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L48
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L36
            L1e:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookingservicing.search.reshop.vm.SearchResultsScreenVm r7 = com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm.this
                gm1.c r7 = com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm.access$getBookingServicingFlightSortAndFilterUseCase$p(r7)
                gm1.a r1 = r6.$inputs
                wz2.a r4 = r6.$cacheStrategy
                uz2.f r5 = r6.$fetchStrategy
                r6.label = r3
                java.lang.Object r7 = r7.m90673a(r1, r4, r5, r6)
                if (r7 != r0) goto L36
                goto L47
            L36:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                com.expedia.bookingservicing.search.reshop.vm.SearchResultsScreenVm$makeSortAndFilterQuery$1$1 r1 = new com.expedia.bookingservicing.search.reshop.vm.SearchResultsScreenVm$makeSortAndFilterQuery$1$1
                com.expedia.bookingservicing.search.reshop.vm.SearchResultsScreenVm r3 = com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm.this
                r1.<init>()
                r6.label = r2
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L48
            L47:
                return r0
            L48:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm.C131871.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C131871) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsScreenVm(@NotNull BookingServicingActionFactory actionFactory, @NotNull SearchScreenTracking tracking, @NotNull C30346c bookingServicingFlightSortAndFilterUseCase, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull BookingServicingKeyComponents bookingServicingKeyComponents) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(bookingServicingFlightSortAndFilterUseCase, "bookingServicingFlightSortAndFilterUseCase");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(bookingServicingKeyComponents, "bookingServicingKeyComponents");
        this.actionFactory = actionFactory;
        this.tracking = tracking;
        this.bookingServicingFlightSortAndFilterUseCase = bookingServicingFlightSortAndFilterUseCase;
        this.tnLEvaluator = tnLEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.bookingServicingKeyComponents = bookingServicingKeyComponents;
        this.allowTelemetry = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.search.reshop.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SearchResultsScreenVm.allowTelemetry_delegate$lambda$0(this.f49855d));
            }
        });
        InterfaceC5597e0<AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0));
        this._sortAndFilterState = interfaceC5597e0M25784a;
        this.sortAndFilterState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<ShoppingSearchCriteriaInput> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._sortAndFilterInput = interfaceC5597e0M25784a2;
        this.sortAndFilterInput = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.allowServicingPerformanceTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.search.reshop.vm.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SearchResultsScreenVm.allowServicingPerformanceTracking_delegate$lambda$1(this.f49856d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean allowServicingPerformanceTracking_delegate$lambda$1(SearchResultsScreenVm searchResultsScreenVm) {
        return TnLEvaluator.DefaultImpls.isVariant$default(searchResultsScreenVm.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_PERFORMANCE_TRACKING, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean allowTelemetry_delegate$lambda$0(SearchResultsScreenVm searchResultsScreenVm) {
        return TnLEvaluator.DefaultImpls.isVariant$default(searchResultsScreenVm.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_ALLOW_VOL_CHANGE_TELEMETRY, false, 2, null);
    }

    private final boolean getAllowServicingPerformanceTracking() {
        return ((Boolean) this.allowServicingPerformanceTracking.getValue()).booleanValue();
    }

    public static /* synthetic */ void makeSearch$default(SearchResultsScreenVm searchResultsScreenVm, BookingServicingSearchInputs bookingServicingSearchInputs, ContextInput u40Var, ShoppingSearchCriteriaInput ge3Var, FlightSearchListingsVm flightSearchListingsVm, boolean z14, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        searchResultsScreenVm.makeSearch(bookingServicingSearchInputs, u40Var, ge3Var, flightSearchListingsVm, z14);
    }

    public static /* synthetic */ InterfaceC84046b2 makeSortAndFilterQuery$default(SearchResultsScreenVm searchResultsScreenVm, BookingServicingFlightSortAndFilterInputs c30344a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC81214a = EnumC81214a.f335354d;
        }
        if ((i14 & 4) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        return searchResultsScreenVm.makeSortAndFilterQuery(c30344a, enumC81214a, enumC76865f);
    }

    public static /* synthetic */ void retrySearch$default(SearchResultsScreenVm searchResultsScreenVm, BookingServicingSearchInputs bookingServicingSearchInputs, ContextInput u40Var, FlightSearchListingsVm flightSearchListingsVm, boolean z14, Function0 function0, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i14 & 16) != 0) {
            function0 = new Function0() { // from class: com.expedia.bookingservicing.search.reshop.vm.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        searchResultsScreenVm.retrySearch(bookingServicingSearchInputs, u40Var, flightSearchListingsVm, z15, function0);
    }

    public final boolean getAllowTelemetry() {
        return ((Boolean) this.allowTelemetry.getValue()).booleanValue();
    }

    @NotNull
    public final InterfaceC5625s0<ShoppingSearchCriteriaInput> getSortAndFilterInput() {
        return this.sortAndFilterInput;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> getSortAndFilterState() {
        return this.sortAndFilterState;
    }

    @NotNull
    public final SearchScreenTracking getTracking() {
        return this.tracking;
    }

    @NotNull
    public final BookingServicingAction handleServicingAction(@NotNull BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BookingServicingAction bookingServicingActionCreateAction = this.actionFactory.createAction(action);
        List<BookingServicingAnalytics> analytics = bookingServicingActionCreateAction.getAnalytics();
        if (analytics != null) {
            for (BookingServicingAnalytics bookingServicingAnalytics : analytics) {
                InterfaceC74590v.a.m234672f(this.tracking.getTracking(), bookingServicingAnalytics.getReferrerId(), bookingServicingAnalytics.getLinkName(), ExtensionsKt.toEventType(bookingServicingAnalytics.getEventType()), null, 8, null);
            }
        }
        return bookingServicingActionCreateAction;
    }

    public final void makeSearch(@NotNull BookingServicingSearchInputs input, @NotNull ContextInput context, ShoppingSearchCriteriaInput searchCriteriaInput, @NotNull FlightSearchListingsVm flightSearchListingsVm, boolean skipLoadingCall) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightSearchListingsVm, "flightSearchListingsVm");
        this._sortAndFilterInput.setValue(searchCriteriaInput);
        FlightListingsQueryInputs flightListingsQueryInputs = SearchResultsScreenKt.toFlightListingsQueryInputs(input, context, searchCriteriaInput);
        makeSortAndFilterQuery$default(this, SearchResultsScreenKt.toFlightSearchAndFilterInput(input, context, searchCriteriaInput), null, null, 6, null);
        C29046a.makeListingQuery$default(flightSearchListingsVm, flightListingsQueryInputs, null, null, skipLoadingCall, null, 22, null);
    }

    @NotNull
    public final InterfaceC84046b2 makeSortAndFilterQuery(@NotNull BookingServicingFlightSortAndFilterInputs inputs, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C131871(inputs, cacheStrategy, fetchStrategy, null), 3, null);
    }

    public final void retrySearch(@NotNull BookingServicingSearchInputs input, @NotNull ContextInput context, @NotNull FlightSearchListingsVm flightSearchListingsVm, boolean resetFilters, @NotNull Function0<Unit> onCantRetry) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightSearchListingsVm, "flightSearchListingsVm");
        Intrinsics.checkNotNullParameter(onCantRetry, "onCantRetry");
        if (resetFilters) {
            this._sortAndFilterInput.setValue(null);
        }
        if (!flightSearchListingsVm.canRetry(input.getLegNumber())) {
            onCantRetry.invoke();
            return;
        }
        FlightListingsQueryInputs flightListingsQueryInputs = SearchResultsScreenKt.toFlightListingsQueryInputs(input, context, this._sortAndFilterInput.getValue());
        makeSortAndFilterQuery$default(this, SearchResultsScreenKt.toFlightSearchAndFilterInput(input, context, this._sortAndFilterInput.getValue()), null, null, 6, null);
        if (resetFilters) {
            flightSearchListingsVm.retryQueryForLeg(input.getLegNumber(), flightListingsQueryInputs);
        } else {
            C29046a.retryQueryForLeg$default(flightSearchListingsVm, input.getLegNumber(), null, 2, null);
        }
    }

    public final void trackScreenStart() {
        if (this.hasTrackedViewInit || !getAllowServicingPerformanceTracking()) {
            return;
        }
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.BOOKING_SERVICING_SEARCH;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.bookingServicingKeyComponents.getSearchComponentIds(), null, 8, null));
        this.hasTrackedViewInit = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trackUsable() {
        if (this.hasTrackedPut || !getAllowServicingPerformanceTracking()) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.BOOKING_SERVICING_SEARCH.getId(), null, 2, 0 == true ? 1 : 0));
        this.hasTrackedPut = true;
    }
}
