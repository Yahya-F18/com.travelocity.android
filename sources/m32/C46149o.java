package m32;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import d52.C21272c;
import du3.C23268a;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import p159cp.FlightsFlexSearchResultCell;
import p723x0.C81225c;
import pa3.C59820b;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsFlexSearch.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a5\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u0011\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aC\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0003\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lap/a$c;", "state", "", "cheapestListingPrice", "Lm32/e;", "flexSearchActions", "", "m", "(Ln0/d3;Ljava/lang/String;Lm32/e;Landroidx/compose/runtime/a;I)V", "", "Lap/a$f;", "data", "Lkotlin/Function1;", "Lm32/f;", "flexItemAction", "o", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkc3/a;", "dateItemClicked", "Lm32/b;", "viewModel", "h", "(ILjava/util/List;Lkotlin/jvm/functions/Function1;Lm32/b;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m32.o */
/* loaded from: classes19.dex */
public final class C46149o {

    /* compiled from: FlightsFlexSearch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexsearch.FlightsFlexSearchKt$FlightFlexDateRangeList$1$1$1$1", m123675f = "FlightsFlexSearch.kt", m123676l = {128}, m123677m = "invokeSuspend")
    /* renamed from: m32.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f185282d;

        /* renamed from: e */
        public final /* synthetic */ C46136b f185283e;

        /* renamed from: f */
        public final /* synthetic */ int f185284f;

        /* renamed from: g */
        public final /* synthetic */ int f185285g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<LazyListState> f185286h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C46136b c46136b, int i14, int i15, InterfaceC53426d3<LazyListState> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f185283e = c46136b;
            this.f185284f = i14;
            this.f185285g = i15;
            this.f185286h = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f185283e, this.f185284f, this.f185285g, this.f185286h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f185282d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f185283e.m145507q3();
                LazyListState lazyListStateM145537i = C46149o.m145537i(this.f185286h);
                int i15 = this.f185284f;
                int i16 = -this.f185285g;
                this.f185282d = 1;
                if (lazyListStateM145537i.m7701G(i15, i16, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFlexSearch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexsearch.FlightsFlexSearchKt$FlightFlexDateRangeList$1$1$2", m123675f = "FlightsFlexSearch.kt", m123676l = {130}, m123677m = "invokeSuspend")
    /* renamed from: m32.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f185287d;

        /* renamed from: e */
        public final /* synthetic */ int f185288e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<LazyListState> f185289f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, InterfaceC53426d3<LazyListState> interfaceC53426d3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f185288e = i14;
            this.f185289f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f185288e, this.f185289f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f185287d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListStateM145537i = C46149o.m145537i(this.f185289f);
                int i15 = this.f185288e;
                this.f185287d = 1;
                if (LazyListState.m7687H(lazyListStateM145537i, i15, 0, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFlexSearch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flexsearch.FlightsFlexSearchKt$FlightsFlexSearch$1$1", m123675f = "FlightsFlexSearch.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: m32.o$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f185290d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f185291e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<FlightsFlexibleDiscoverySearchQuery.Data>> f185292f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC74590v interfaceC74590v, InterfaceC53426d3<? extends AbstractC76863d<FlightsFlexibleDiscoverySearchQuery.Data>> interfaceC53426d3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f185291e = interfaceC74590v;
            this.f185292f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f185291e, this.f185292f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch;
            FlightsFlexibleDiscoverySearchQuery.CoverageAnalytics coverageAnalytics;
            C23268a.m68194g();
            if (this.f185290d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f185291e;
            FlightsFlexibleDiscoverySearchQuery.Data dataMo240752a = this.f185292f.getValue().mo240752a();
            C21272c.m62467f(interfaceC74590v, (dataMo240752a == null || (flexibleSearch = dataMo240752a.getFlexibleSearch()) == null || (coverageAnalytics = flexibleSearch.getCoverageAnalytics()) == null) ? null : coverageAnalytics.getFlightsAnalytics(), vr0.f205001h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01de  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m145536h(final int r22, @org.jetbrains.annotations.NotNull final java.util.List<kc3.EGDSDateRangeAttributes> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r24, m32.C46136b r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m32.C46149o.m145536h(int, java.util.List, kotlin.jvm.functions.Function1, m32.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final LazyListState m145537i(InterfaceC53426d3<LazyListState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: j */
    public static final Unit m145538j(C46136b c46136b, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3348w interfaceC3348w) {
        InterfaceC84103o0 interfaceC84103o02;
        InterfaceC53426d3 interfaceC53426d32;
        int i16;
        Intrinsics.checkNotNullParameter(interfaceC3348w, "<unused var>");
        if (c46136b.getIsFirstLaunch()) {
            InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123365x0(m145537i(interfaceC53426d3).m7718t().mo7673h(), 0);
            if (interfaceC2135l != null) {
                interfaceC53426d32 = interfaceC53426d3;
                i16 = i15;
                a aVar = new a(c46136b, i16, (i14 - interfaceC2135l.getSize()) / 2, interfaceC53426d32, null);
                interfaceC84103o02 = interfaceC84103o0;
                if (C84086k.m264625d(interfaceC84103o02, null, null, aVar, 3, null) == null) {
                }
            } else {
                interfaceC84103o02 = interfaceC84103o0;
                interfaceC53426d32 = interfaceC53426d3;
                i16 = i15;
            }
            C84086k.m264625d(interfaceC84103o02, null, null, new b(i16, interfaceC53426d32, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m145539k(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m145540l(int i14, List list, Function1 function1, C46136b c46136b, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m145536h(i14, list, function1, c46136b, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m145541m(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<FlightsFlexibleDiscoverySearchQuery.Data>> state, final String str, @NotNull final FlightFlexSearchActions flexSearchActions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch;
        FlightsFlexibleDiscoverySearchQuery.ResultsGrid resultsGrid;
        List<List<FlightsFlexibleDiscoverySearchQuery.Result>> listM23777a;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(flexSearchActions, "flexSearchActions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1878420578);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(flexSearchActions) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1878420578, i15, -1, "com.eg.shareduicomponents.flights.flexsearch.FlightsFlexSearch (FlightsFlexSearch.kt:39)");
            }
            AbstractC76863d<FlightsFlexibleDiscoverySearchQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1283462901);
                C59820b.m186998e(C41063f.m123527n(), true, C3519q2.m15206a(Modifier.INSTANCE, "FlexSearchLoading"), null, null, 0, null, 7, null, interfaceC3048aMo12172C, 12583350, 376);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1283173330);
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(97157489);
                boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                Unit unit = null;
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new c(tracking, state, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                FlightsFlexibleDiscoverySearchQuery.Data dataMo240752a = state.getValue().mo240752a();
                List list = (dataMo240752a == null || (flexibleSearch = dataMo240752a.getFlexibleSearch()) == null || (resultsGrid = flexibleSearch.getResultsGrid()) == null || (listM23777a = resultsGrid.m23777a()) == null) ? null : (List) CollectionsKt.m123365x0(listM23777a, 0);
                if (list != null) {
                    m145543o(list, str, flexSearchActions.m145515f(), interfaceC3048aMo12172C, i15 & 112);
                    unit = Unit.f159932a;
                }
                if (unit == null) {
                    flexSearchActions.m145514e().invoke();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(97144512);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(97178575);
                interfaceC3048aMo12172C.mo12262r();
                flexSearchActions.m145514e().invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m32.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46149o.m145542n(state, str, flexSearchActions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m145542n(InterfaceC53426d3 interfaceC53426d3, String str, FlightFlexSearchActions flightFlexSearchActions, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m145541m(interfaceC53426d3, str, flightFlexSearchActions, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m145543o(@NotNull final List<FlightsFlexibleDiscoverySearchQuery.Result> data, final String str, @NotNull final Function1<? super FlightsDepartureDate, Unit> flexItemAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flexItemAction, "flexItemAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1773457955);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flexItemAction) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1773457955, i16, -1, "com.eg.shareduicomponents.flights.flexsearch.FlightsFlexSearchLoaded (FlightsFlexSearch.kt:75)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-382490784);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C46141g.m145527i(data, str);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Pair pair = (Pair) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final int iIntValue = ((Number) pair.m122967a()).intValue();
            List list = (List) pair.m122968b();
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-382485628);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(iIntValue);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: m32.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C46149o.m145546r(iIntValue);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 6);
            int iM145547s = m145547s(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-382480503);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: m32.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C46149o.m145544p(data, interfaceC53449i1, tracking, flexItemAction, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m145536h(iM145547s, list, (Function1) objMo12199O3, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m32.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46149o.m145545q(data, str, flexItemAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m145544p(List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function1 function1, int i14) {
        FlightsFlexSearchResultCell flightsFlexSearchResultCell;
        m145548t(interfaceC53449i1, i14);
        FlightsFlexibleDiscoverySearchQuery.Result result = (FlightsFlexibleDiscoverySearchQuery.Result) CollectionsKt.m123365x0(list, i14);
        if (result != null && (flightsFlexSearchResultCell = result.getFlightsFlexSearchResultCell()) != null) {
            C21272c.m62466e(interfaceC74590v, flightsFlexSearchResultCell.getSelectAnalytics().getFlightsAnalytics());
            FlightsDepartureDate flightsDepartureDateM145528j = C46141g.m145528j(flightsFlexSearchResultCell);
            if (flightsDepartureDateM145528j != null) {
                function1.invoke(flightsDepartureDateM145528j);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m145545q(List list, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m145543o(list, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final InterfaceC53449i1 m145546r(int i14) {
        return C53513x2.m167685f(Integer.valueOf(i14), null, 2, null);
    }

    /* renamed from: s */
    public static final int m145547s(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: t */
    public static final void m145548t(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }
}
