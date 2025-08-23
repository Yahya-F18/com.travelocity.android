package f42;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as.FlightsSeatCellFragment;
import c42.AbstractC7502b;
import c42.C7503c;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.AbstractC18438k;
import com.expediagroup.egds.components.core.composables.C18444n;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18523h;
import d42.C21256d;
import d42.C21259g;
import du3.C23268a;
import f42.C26373q0;
import h42.ErrorButtonData;
import h42.FlightsInfoSiteErrorModel;
import i42.C33647g;
import ik3.PagerState;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mp.FlightsClickStreamAnalyticsFragment;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0006b;
import p185dq.FlightClickActionFragment;
import p582rp.FlightsJourneySeatMapCabinSectionsSuccessFragment;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import z22.C86652d0;
import z22.FlightsSeatMapData;
import z22.SeatMapResult;

/* compiled from: SeatMapGridDetails.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0085\u0001\u0010\u0015\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u001b\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a{\u0010\u001d\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012H\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "Lc42/b;", "seatCellData", "", "selectedRouteIndex", "", "selectedSeatId", "Lf42/u0;", "seatConfirmedDetails", "", "animationChangeRequired", "seatCellTravelerLabel", "tripType", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onSeatErrorButtonClicked", "Lkotlin/Function1;", "Las/g3;", "onSeatButtonClicked", "i", "(Ljava/util/List;ILjava/lang/String;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "journeyData", "legIndex", "Lik3/f;", "pagerState", "d", "(Ljava/util/List;IZLik3/f;Landroidx/compose/runtime/a;I)V", "g", "(Ljava/util/List;Lik3/f;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isDragged", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f42.q0 */
/* loaded from: classes19.dex */
public final class C26373q0 {

    /* compiled from: SeatMapGridDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatMapGridDetailsKt$SeatMapAnimation$1$1", m123675f = "SeatMapGridDetails.kt", m123676l = {92, 97, 100}, m123677m = "invokeSuspend")
    /* renamed from: f42.q0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95950d;

        /* renamed from: e */
        public final /* synthetic */ boolean f95951e;

        /* renamed from: f */
        public final /* synthetic */ List<AbstractC7502b> f95952f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f95953g;

        /* renamed from: h */
        public final /* synthetic */ int f95954h;

        /* renamed from: i */
        public final /* synthetic */ int f95955i;

        /* renamed from: j */
        public final /* synthetic */ int f95956j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f95957k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, List<? extends AbstractC7502b> list, PagerState pagerState, int i14, int i15, int i16, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f95951e = z14;
            this.f95952f = list;
            this.f95953g = pagerState;
            this.f95954h = i14;
            this.f95955i = i15;
            this.f95956j = i16;
            this.f95957k = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f95951e, this.f95952f, this.f95953g, this.f95954h, this.f95955i, this.f95956j, this.f95957k, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
        
            if (ik3.PagerState.m104307s(r5, r6, 0.0f, r11, 2, null) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
        
            if (androidx.compose.foundation.gestures.C1914g0.m6874a(r11, r12, r1, r11) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        
            if (ik3.PagerState.m104307s(r1, r2, 0.0f, r11, 2, null) == r0) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f95950d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.m122984b(r12)
                goto L8e
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                kotlin.ResultKt.m122984b(r12)
                goto L60
            L22:
                kotlin.ResultKt.m122984b(r12)
                goto L90
            L27:
                kotlin.ResultKt.m122984b(r12)
                boolean r12 = r11.f95951e
                if (r12 == 0) goto L7b
                n0.d3<java.lang.Boolean> r12 = r11.f95957k
                boolean r12 = f42.C26373q0.m78370k(r12)
                if (r12 != 0) goto L7b
                java.util.List<c42.b> r12 = r11.f95952f
                int r12 = r12.size()
                int r12 = r12 - r4
                ik3.f r1 = r11.f95953g
                int r1 = r1.m104309f()
                r2 = 0
                if (r12 <= r1) goto L4a
                int r12 = r11.f95954h
                float r12 = (float) r12
                goto L4b
            L4a:
                r12 = r2
            L4b:
                int r1 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
                if (r1 != 0) goto L63
                ik3.f r5 = r11.f95953g
                int r6 = r11.f95956j
                r11.f95950d = r3
                r7 = 0
                r9 = 2
                r10 = 0
                r8 = r11
                java.lang.Object r11 = ik3.PagerState.m104307s(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L60
                goto L8d
            L60:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                goto L90
            L63:
                r8 = r11
                ik3.f r11 = r8.f95953g
                int r1 = r8.f95955i
                v.d0 r2 = kotlin.C76927m0.m241043e()
                r5 = 0
                r6 = 0
                v.y1 r1 = kotlin.C76914j.m240974n(r1, r6, r2, r3, r5)
                r8.f95950d = r4
                java.lang.Object r11 = androidx.compose.foundation.gestures.C1914g0.m6874a(r11, r12, r1, r8)
                if (r11 != r0) goto L90
                goto L8d
            L7b:
                r8 = r11
                ik3.f r1 = r8.f95953g
                r11 = r2
                int r2 = r8.f95956j
                r8.f95950d = r11
                r3 = 0
                r5 = 2
                r6 = 0
                r4 = r8
                java.lang.Object r11 = ik3.PagerState.m104307s(r1, r2, r3, r4, r5, r6)
                if (r11 != r0) goto L8e
            L8d:
                return r0
            L8e:
                kotlin.Unit r11 = kotlin.Unit.f159932a
            L90:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: f42.C26373q0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatMapGridDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f42.q0$b */
    public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC7502b> f95958d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f95959e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f95960f;

        /* renamed from: g */
        public final /* synthetic */ String f95961g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f95962h;

        /* renamed from: i */
        public final /* synthetic */ List<SeatSelectionDetails> f95963i;

        /* renamed from: j */
        public final /* synthetic */ String f95964j;

        /* renamed from: k */
        public final /* synthetic */ List<String> f95965k;

        /* renamed from: l */
        public final /* synthetic */ Function1<FlightsSeatCellFragment, Unit> f95966l;

        /* compiled from: SeatMapGridDetails.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatMapGridDetailsKt$SeatMapContainer$1$3$1", m123675f = "SeatMapGridDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: f42.q0$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f95967d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7502b f95968e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f95969f;

            /* renamed from: g */
            public final /* synthetic */ String f95970g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC7502b abstractC7502b, InterfaceC74590v interfaceC74590v, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f95968e = abstractC7502b;
                this.f95969f = interfaceC74590v;
                this.f95970g = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f95968e, this.f95969f, this.f95970g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f95967d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List<FlightsJourneySeatMapCabinSectionsSuccessFragment.EgcsDisplayAnalytic> listM31407a = ((AbstractC7502b.SeatCellData) this.f95968e).m31407a();
                InterfaceC74590v interfaceC74590v = this.f95969f;
                String str = this.f95970g;
                Iterator<T> it = listM31407a.iterator();
                while (it.hasNext()) {
                    C21259g.m62419g((FlightsJourneySeatMapCabinSectionsSuccessFragment.EgcsDisplayAnalytic) it.next(), interfaceC74590v, str);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends AbstractC7502b> list, Modifier modifier, InterfaceC74590v interfaceC74590v, String str, Function0<Unit> function0, List<SeatSelectionDetails> list2, String str2, List<String> list3, Function1<? super FlightsSeatCellFragment, Unit> function1) {
            this.f95958d = list;
            this.f95959e = modifier;
            this.f95960f = interfaceC74590v;
            this.f95961g = str;
            this.f95962h = function0;
            this.f95963i = list2;
            this.f95964j = str2;
            this.f95965k = list3;
            this.f95966l = function1;
        }

        /* renamed from: i */
        public static final Unit m78373i(AbstractC7502b abstractC7502b, Function1 function1, String seatKey) {
            Intrinsics.checkNotNullParameter(seatKey, "seatKey");
            FlightsSeatCellFragment flightsSeatCellFragmentM62409a = C21256d.m62409a(((AbstractC7502b.SeatCellData) abstractC7502b).getSeatMapGridDetail(), seatKey);
            if (flightsSeatCellFragmentM62409a != null) {
                function1.invoke(flightsSeatCellFragmentM62409a);
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m78374k(AbstractC7502b abstractC7502b, Function0 function0, InterfaceC74590v interfaceC74590v, String str) {
            Iterator<T> it = ((AbstractC7502b.SeatCellDataFailure) abstractC7502b).getErrorMessaging().m93414b().iterator();
            while (it.hasNext()) {
                List<FlightClickActionFragment.EgcsAnalytic> listM93407e = ((ErrorButtonData) it.next()).m93407e();
                if (listM93407e != null) {
                    Iterator<T> it4 = listM93407e.iterator();
                    while (it4.hasNext()) {
                        C21259g.m62420h((FlightClickActionFragment.EgcsAnalytic) it4.next(), interfaceC74590v, str);
                    }
                }
            }
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m78375h(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16 = (i15 & 6) == 0 ? (interfaceC3048a.mo12283y(i14) ? 4 : 2) | i15 : i15;
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-89469166, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatMapContainer.<anonymous> (SeatMapGridDetails.kt:130)");
            }
            final AbstractC7502b abstractC7502b = this.f95958d.get(i14);
            if (abstractC7502b instanceof AbstractC7502b.SeatCellDataFailure) {
                interfaceC3048a.mo12271u(-24561012);
                AbstractC7502b.SeatCellDataFailure seatCellDataFailure = (AbstractC7502b.SeatCellDataFailure) abstractC7502b;
                List<FlightsClickStreamAnalyticsFragment> listM93413a = seatCellDataFailure.getErrorMessaging().m93413a();
                InterfaceC74590v interfaceC74590v = this.f95960f;
                String str = this.f95961g;
                for (FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment : listM93413a) {
                    if (flightsClickStreamAnalyticsFragment != null) {
                        C21259g.m62421i(flightsClickStreamAnalyticsFragment, interfaceC74590v, str);
                    }
                }
                FlightsInfoSiteErrorModel errorMessaging = seatCellDataFailure.getErrorMessaging();
                Modifier modifier = this.f95959e;
                InterfaceC3070c interfaceC3070cM12810m = InterfaceC3070c.INSTANCE.m12810m();
                interfaceC3048a.mo12271u(830506068);
                boolean zMo12268t = interfaceC3048a.mo12268t(abstractC7502b) | interfaceC3048a.mo12203Q(this.f95960f) | interfaceC3048a.mo12268t(this.f95961g) | interfaceC3048a.mo12268t(this.f95962h);
                final Function0<Unit> function0 = this.f95962h;
                final InterfaceC74590v interfaceC74590v2 = this.f95960f;
                final String str2 = this.f95961g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: f42.r0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C26373q0.b.m78374k(abstractC7502b, function0, interfaceC74590v2, str2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C33647g.m99812g(errorMessaging, modifier, null, interfaceC3070cM12810m, null, (Function0) objMo12199O, interfaceC3048a, 3072, 20);
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC7502b instanceof AbstractC7502b.SeatCellData)) {
                    interfaceC3048a.mo12271u(830490227);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-23586589);
                Boolean bool = Boolean.TRUE;
                interfaceC3048a.mo12271u(830523254);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(abstractC7502b) | interfaceC3048a.mo12203Q(this.f95960f) | interfaceC3048a.mo12268t(this.f95961g);
                InterfaceC74590v interfaceC74590v3 = this.f95960f;
                String str3 = this.f95961g;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new a(abstractC7502b, interfaceC74590v3, str3, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048a, 6);
                interfaceC3048a.mo12271u(830529994);
                boolean z14 = (i16 & 14) == 4;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = C7503c.m31412b(((AbstractC7502b.SeatCellData) abstractC7502b).getSeatMapGridDetail(), i14);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                SeatMapResult seatMapResult = (SeatMapResult) objMo12199O3;
                interfaceC3048a.mo12262r();
                Modifier modifier2 = this.f95959e;
                List<SeatSelectionDetails> list = this.f95963i;
                String str4 = this.f95964j;
                List<String> list2 = this.f95965k;
                final Function1<FlightsSeatCellFragment, Unit> function1 = this.f95966l;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier2);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                FlightsSeatMapData flightsSeatMapData = new FlightsSeatMapData(seatMapResult, str4, C26340a.m78278g(list), ((AbstractC7502b.SeatCellData) abstractC7502b).getCabinClass(), list2);
                interfaceC3048a.mo12271u(-1594878111);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(abstractC7502b) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: f42.s0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C26373q0.b.m78373i(abstractC7502b, function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C86652d0.m272015f(null, flightsSeatMapData, true, (Function1) objMo12199O4, interfaceC3048a, 384, 1);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m78375h(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m78363d(@NotNull final List<? extends AbstractC7502b> journeyData, final int i14, final boolean z14, @NotNull final PagerState pagerState, InterfaceC3048a interfaceC3048a, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(journeyData, "journeyData");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(41766192);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(journeyData) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 2048 : 1024;
        }
        int i17 = i16;
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(41766192, i17, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatMapAnimation (SeatMapGridDetails.kt:75)");
            }
            InterfaceC53426d3<Boolean> interfaceC53426d3M7a = C0006b.m7a(pagerState.m104312i(), interfaceC3048aMo12172C, 0);
            int i18 = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDisplayMetrics().widthPixels;
            int iM48579a = C18523h.f60326a.m48579a(interfaceC3048aMo12172C, C18523h.f60327b);
            Integer numValueOf = Integer.valueOf(i14);
            interfaceC3048aMo12172C.mo12271u(-1203977910);
            boolean zMo12268t = ((i17 & 112) == 32) | ((i17 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M7a) | interfaceC3048aMo12172C.mo12203Q(journeyData) | ((i17 & 7168) == 2048) | interfaceC3048aMo12172C.mo12283y(i18) | interfaceC3048aMo12172C.mo12283y(iM48579a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(z14, journeyData, pagerState, i18, iM48579a, i14, interfaceC53426d3M7a, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, (i17 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26373q0.m78365f(journeyData, i14, z14, pagerState, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final boolean m78364e(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final Unit m78365f(List list, int i14, boolean z14, PagerState pagerState, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m78363d(list, i14, z14, pagerState, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m78366g(@NotNull final List<? extends AbstractC7502b> journeyData, @NotNull final PagerState pagerState, @NotNull final String selectedSeatId, @NotNull final List<SeatSelectionDetails> seatConfirmedDetails, @NotNull final String tripType, @NotNull final Modifier modifier, @NotNull final List<String> seatCellTravelerLabel, @NotNull final Function0<Unit> onSeatErrorButtonClicked, @NotNull final Function1<? super FlightsSeatCellFragment, Unit> onSeatButtonClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(journeyData, "journeyData");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(selectedSeatId, "selectedSeatId");
        Intrinsics.checkNotNullParameter(seatConfirmedDetails, "seatConfirmedDetails");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(seatCellTravelerLabel, "seatCellTravelerLabel");
        Intrinsics.checkNotNullParameter(onSeatErrorButtonClicked, "onSeatErrorButtonClicked");
        Intrinsics.checkNotNullParameter(onSeatButtonClicked, "onSeatButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1442565956);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(journeyData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedSeatId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(seatConfirmedDetails) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripType) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(seatCellTravelerLabel) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSeatErrorButtonClicked) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSeatButtonClicked) ? 67108864 : 33554432;
        }
        int i16 = i15;
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1442565956, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatMapContainer (SeatMapGridDetails.kt:118)");
            }
            C18444n.m46137e(journeyData.size(), C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47096Nn(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), pagerState, AbstractC18438k.c.f57239b, null, C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b), false, false, false, C76975c.m241308e(-89469166, true, new b(journeyData, modifier, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), tripType, onSeatErrorButtonClicked, seatConfirmedDetails, selectedSeatId, seatCellTravelerLabel, onSeatButtonClicked), interfaceC3048aMo12172C, 54), null, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 920125440 | (AbstractC18438k.c.f57240c << 9), 0, 1040);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26373q0.m78367h(journeyData, pagerState, selectedSeatId, seatConfirmedDetails, tripType, modifier, seatCellTravelerLabel, onSeatErrorButtonClicked, onSeatButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m78367h(List list, PagerState pagerState, String str, List list2, String str2, Modifier modifier, List list3, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78366g(list, pagerState, str, list2, str2, modifier, list3, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78368i(@org.jetbrains.annotations.NotNull final java.util.List<? extends c42.AbstractC7502b> r18, final int r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, @org.jetbrains.annotations.NotNull final java.util.List<f42.SeatSelectionDetails> r21, boolean r22, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super as.FlightsSeatCellFragment, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f42.C26373q0.m78368i(java.util.List, int, java.lang.String, java.util.List, boolean, java.util.List, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m78369j(List list, int i14, String str, List list2, boolean z14, List list3, String str2, Modifier modifier, Function0 function0, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m78368i(list, i14, str, list2, z14, list3, str2, modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
