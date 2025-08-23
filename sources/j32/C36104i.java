package j32;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import e52.C24064h;
import e62.AbstractC24247a;
import i32.AbstractC33568a;
import i32.FlightsSearchQueryInputs;
import i32.InterfaceC33570c;
import j32.C36104i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsSearchResultsList.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0087\u0001\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aÇ\u0001\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e28\b\u0002\u0010\u001c\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\b0\u0016H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010\u001f\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006$²\u0006\u001c\u0010#\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\"\u0012\u0004\u0012\u00020\u00120!8\nX\u008a\u0084\u0002"}, m122960d2 = {"Li32/d;", "input", "Landroidx/compose/ui/Modifier;", "modifier", "Lj32/k;", "viewModel", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/x;", "", "Lkotlin/ExtensionFunctionType;", "leadingItems", "trailingItems", "Le62/a;", "onListingAction", "Le52/h;", "actionHandler", "h", "(Li32/d;Landroidx/compose/ui/Modifier;Lj32/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Le52/h;Landroidx/compose/runtime/a;II)V", "Li32/c;", "uiState", "Lvj0/d;", "signalProvider", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "firstVisibleItemIndex", "scrollOffset", "onScroll", "l", "(Li32/c;Lvj0/d;Li32/d;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Le52/h;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "q", "(Landroidx/compose/runtime/a;I)V", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", "flightResultState", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j32.i */
/* loaded from: classes19.dex */
public final class C36104i {

    /* compiled from: FlightsSearchResultsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.experiencecontainer.searchResults.presentation.FlightsSearchResultsListKt$FlightsSearchResultsList$2$1", m123675f = "FlightsSearchResultsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: j32.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f138492d;

        /* renamed from: e */
        public final /* synthetic */ C36106k f138493e;

        /* renamed from: f */
        public final /* synthetic */ FlightsSearchQueryInputs f138494f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C36106k c36106k, FlightsSearchQueryInputs flightsSearchQueryInputs, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f138493e = c36106k;
            this.f138494f = flightsSearchQueryInputs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f138493e, this.f138494f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f138492d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f138493e.m108063q3(this.f138494f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSearchResultsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.experiencecontainer.searchResults.presentation.FlightsSearchResultsListKt$FlightsSearchResultsListView$4$1", m123675f = "FlightsSearchResultsList.kt", m123676l = {158}, m123677m = "invokeSuspend")
    /* renamed from: j32.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f138495d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f138496e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f138497f;

        /* compiled from: FlightsSearchResultsList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: j32.i$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function2<Integer, Integer, Unit> f138498d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super Integer, ? super Integer, Unit> function2) {
                this.f138498d = function2;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<Integer, Integer> pair, Continuation<? super Unit> continuation) {
                int iIntValue = pair.m122967a().intValue();
                this.f138498d.invoke(Boxing.m123672d(pair.m122968b().intValue()), Boxing.m123672d(iIntValue));
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(LazyListState lazyListState, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f138496e = lazyListState;
            this.f138497f = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Pair m108059n(LazyListState lazyListState) {
            return TuplesKt.m122991a(Integer.valueOf(lazyListState.m7713o()), Integer.valueOf(lazyListState.m7712n()));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f138496e, this.f138497f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f138495d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f138496e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: j32.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36104i.b.m108059n(lazyListState);
                    }
                });
                a aVar = new a(this.f138497f);
                this.f138495d = 1;
                if (interfaceC5604iM167632s.collect(aVar, this) == objM68194g) {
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m108046h(@org.jetbrains.annotations.NotNull final i32.FlightsSearchQueryInputs r19, androidx.compose.p019ui.Modifier r20, j32.C36106k r21, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r22, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r23, kotlin.jvm.functions.Function1<? super e62.AbstractC24247a, kotlin.Unit> r24, e52.C24064h r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j32.C36104i.m108046h(i32.d, androidx.compose.ui.Modifier, j32.k, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, e52.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m108047i(AbstractC24247a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Map<Integer, InterfaceC33570c> m108048j(InterfaceC53426d3<? extends Map<Integer, ? extends InterfaceC33570c>> interfaceC53426d3) {
        return (Map) interfaceC53426d3.getValue();
    }

    /* renamed from: k */
    public static final Unit m108049k(FlightsSearchQueryInputs flightsSearchQueryInputs, Modifier modifier, C36106k c36106k, Function1 function1, Function1 function12, Function1 function13, C24064h c24064h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m108046h(flightsSearchQueryInputs, modifier, c36106k, function1, function12, function13, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m108050l(final i32.InterfaceC33570c r26, final vj0.InterfaceC77835d r27, final i32.FlightsSearchQueryInputs r28, androidx.compose.p019ui.Modifier r29, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r30, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r31, kotlin.jvm.functions.Function1<? super e62.AbstractC24247a, kotlin.Unit> r32, e52.C24064h r33, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j32.C36104i.m108050l(i32.c, vj0.d, i32.d, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, e52.h, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m108051m(Function1 function1, List list, Function1 function12, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (function1 != null) {
            function1.invoke(LazyColumn);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC33568a abstractC33568a = (AbstractC33568a) it.next();
            if (abstractC33568a instanceof AbstractC33568a.b) {
                InterfaceC2252x.m8445d(LazyColumn, abstractC33568a.getItemId(), null, C36096a.f138457a.m108029a(), 2, null);
            } else {
                InterfaceC2252x.m8447f(LazyColumn, abstractC33568a.getItemId(), null, C36096a.f138457a.m108030b(), 2, null);
            }
        }
        if (function12 != null) {
            function12.invoke(LazyColumn);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m108052n(InterfaceC33570c interfaceC33570c, InterfaceC77835d interfaceC77835d, FlightsSearchQueryInputs flightsSearchQueryInputs, Modifier modifier, Function1 function1, Function1 function12, Function1 function13, C24064h c24064h, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m108050l(interfaceC33570c, interfaceC77835d, flightsSearchQueryInputs, modifier, function1, function12, function13, c24064h, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m108053o(AbstractC24247a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m108054p(int i14, int i15) {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m108055q(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1307957104);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1307957104, i14, -1, "com.eg.shareduicomponents.flights.experiencecontainer.searchResults.presentation.SampleCards (FlightsSearchResultsList.kt:170)");
            }
            C18436j.m46022l(true, true, C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "FlightsSearchResultsListViewItem"), null, null, null, false, false, false, null, null, C36096a.f138457a.m108033e(), interfaceC3048aMo12172C, 54, 48, 2040);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j32.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36104i.m108056r(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m108056r(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m108055q(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
