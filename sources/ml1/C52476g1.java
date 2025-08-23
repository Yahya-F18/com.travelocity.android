package ml1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import em1.AbstractC25168b;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServicingPriceSummaryQuery;
import p211ej.ClientSideAnalyticsListFragment;
import p211ej.PriceSummaryFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingPriceSummaryFooterQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0010\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aU\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0019\u001a\u00020\u00062\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001f\u001a\u00020\u001e*\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/q$b;", "state", "Lkotlin/Function1;", "Lej/d0$g;", "", "buttonClick", "Lej/d0$a0;", "secondaryButtonClick", "Landroidx/compose/ui/Modifier;", "modifier", "Lej/d0;", "onSuccess", "Liz2/c;", "forceRefresh", "k", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "g", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lej/d0$l;", "analyticsList", "Ltz2/v;", "tracking", "o", "(Ljava/util/List;Ltz2/v;)V", "Lej/x;", "Lmd0/vr0;", "type", "Lke/l;", "p", "(Lej/x;Lmd0/vr0;)Lke/l;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml1.g1 */
/* loaded from: classes18.dex */
public final class C52476g1 {

    /* compiled from: BookingServicingPriceSummaryFooterQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.BookingServicingPriceSummaryFooterQueryKt$BookingServicingPriceSummaryFooter$1$3$1", m123675f = "BookingServicingPriceSummaryFooterQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ml1.g1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210158d;

        /* renamed from: e */
        public final /* synthetic */ PriceSummaryFragment f210159e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f210160f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PriceSummaryFragment priceSummaryFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210159e = priceSummaryFragment;
            this.f210160f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f210159e, this.f210160f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210158d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C52476g1.m164939o(this.f210159e.m73845e(), this.f210160f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingPriceSummaryFooterQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.BookingServicingPriceSummaryFooterQueryKt$BookingServicingPriceSummaryFooterQuery$3$1", m123675f = "BookingServicingPriceSummaryFooterQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ml1.g1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210161d;

        /* renamed from: e */
        public final /* synthetic */ Function1<PriceSummaryFragment, Unit> f210162e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BookingServicingPriceSummaryQuery.Data>> f210163f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super PriceSummaryFragment, Unit> function1, InterfaceC53426d3<? extends AbstractC76863d<BookingServicingPriceSummaryQuery.Data>> interfaceC53426d3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f210162e = function1;
            this.f210163f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f210162e, this.f210163f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookingServicingPriceSummaryQuery.FlightsDetail flightsDetail;
            BookingServicingPriceSummaryQuery.PriceSummary priceSummary;
            C23268a.m68194g();
            if (this.f210161d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Function1<PriceSummaryFragment, Unit> function1 = this.f210162e;
            BookingServicingPriceSummaryQuery.Data dataMo240752a = this.f210163f.getValue().mo240752a();
            function1.invoke((dataMo240752a == null || (flightsDetail = dataMo240752a.getFlightsDetail()) == null || (priceSummary = flightsDetail.getPriceSummary()) == null) ? null : priceSummary.getPriceSummaryFragment());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164931g(kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServicingPriceSummaryQuery.Data>> r20, final kotlin.jvm.functions.Function1<? super p211ej.PriceSummaryFragment.ButtonAction, kotlin.Unit> r21, final kotlin.jvm.functions.Function1<? super p211ej.PriceSummaryFragment.ViewPriceSummary, kotlin.Unit> r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52476g1.m164931g(n0.d3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m164932h(Function1 function1, PriceSummaryFragment priceSummaryFragment, InterfaceC74590v interfaceC74590v) {
        function1.invoke(priceSummaryFragment.getViewPriceSummary());
        List<PriceSummaryFragment.ClientSideAnalyticsList> listM73855a = priceSummaryFragment.getViewPriceSummary().m73855a();
        if (listM73855a != null) {
            Iterator<T> it = listM73855a.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, m164941q(((PriceSummaryFragment.ClientSideAnalyticsList) it.next()).getClientSideAnalyticsListFragment(), null, 1, null));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m164933i(Function1 function1, PriceSummaryFragment priceSummaryFragment, InterfaceC74590v interfaceC74590v) {
        function1.invoke(priceSummaryFragment.getButtonAction());
        List<PriceSummaryFragment.ClientSideAnalyticsList1> listM73871a = priceSummaryFragment.getButtonAction().m73871a();
        if (listM73871a != null) {
            Iterator<T> it = listM73871a.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, m164941q(((PriceSummaryFragment.ClientSideAnalyticsList1) it.next()).getClientSideAnalyticsListFragment(), null, 1, null));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m164934j(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164931g(interfaceC53426d3, function1, function12, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014d  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164935k(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServicingPriceSummaryQuery.Data>> r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p211ej.PriceSummaryFragment.ButtonAction, kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p211ej.PriceSummaryFragment.ViewPriceSummary, kotlin.Unit> r18, androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function1<? super p211ej.PriceSummaryFragment, kotlin.Unit> r20, iz2.InterfaceC35841c r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52476g1.m164935k(n0.d3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m164936l(PriceSummaryFragment priceSummaryFragment) {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m164937m(InterfaceC35841c interfaceC35841c, AbstractC25168b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AbstractC25168b.a)) {
            throw new NoWhenBranchMatchedException();
        }
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m164938n(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, Modifier modifier, Function1 function13, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164935k(interfaceC53426d3, function1, function12, modifier, function13, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m164939o(List<PriceSummaryFragment.DisplayAnalytic> list, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(tracking, ((PriceSummaryFragment.DisplayAnalytic) it.next()).getClientSideAnalytics());
            }
        }
    }

    @NotNull
    /* renamed from: p */
    public static final ClientSideAnalytics m164940p(@NotNull ClientSideAnalyticsListFragment clientSideAnalyticsListFragment, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(clientSideAnalyticsListFragment, "<this>");
        return new ClientSideAnalytics(clientSideAnalyticsListFragment.getLinkName(), clientSideAnalyticsListFragment.getReferrerId(), vr0Var);
    }

    /* renamed from: q */
    public static /* synthetic */ ClientSideAnalytics m164941q(ClientSideAnalyticsListFragment clientSideAnalyticsListFragment, vr0 vr0Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            vr0Var = null;
        }
        return m164940p(clientSideAnalyticsListFragment, vr0Var);
    }
}
