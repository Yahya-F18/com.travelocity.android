package z22;

import android.content.Context;
import android.content.res.Resources;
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
import as.FlightsJourneySeatContentFragment;
import as.FlightsSeatCellFragment;
import as.SeatDetailsErrorFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expediagroup.egds.components.core.composables.AbstractC18438k;
import com.expediagroup.egds.components.core.composables.C18444n;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18523h;
import du3.C23268a;
import ik3.PagerState;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import km0.SeatMapViewServiceFeePresented;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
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
import md0.vr0;
import n22.C53626d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0006b;
import p658v0.C76975c;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import s72.C68042r;
import tz2.InterfaceC74590v;
import w22.SeatConfirmedDetails;
import xv3.InterfaceC84103o0;
import z22.C86689w;

/* compiled from: FlightsSeatDetailsCabin.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001au\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001ai\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u000fH\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\f\u0010\u001d\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "legIndex", "", "selectedState", "", "animationChangeRequired", "Lik3/f;", "pagerState", "Lyr/b$b;", "journeyData", "", "Lw22/i1;", "seatConfirmedDetails", "Lkotlin/Function3;", "Las/g3;", "Las/j1$g;", "Las/j1$a;", "", "onSeatButtonClicked", "d", "(Landroidx/compose/ui/Modifier;ILjava/lang/String;ZLik3/f;Lyr/b$b;Ljava/util/List;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "i", "(Lyr/b$b;IZLik3/f;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", PhoneLaunchActivity.TAG, "(Lyr/b$b;Lik3/f;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Ltz2/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "isDragged", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z22.w */
/* loaded from: classes19.dex */
public final class C86689w {

    /* compiled from: FlightsSeatDetailsCabin.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z22.w$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.Content f357743d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f357744e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f357745f;

        /* renamed from: g */
        public final /* synthetic */ String f357746g;

        /* renamed from: h */
        public final /* synthetic */ List<SeatConfirmedDetails> f357747h;

        /* renamed from: i */
        public final /* synthetic */ Function3<FlightsSeatCellFragment, FlightsJourneySeatContentFragment.SeatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages, Unit> f357748i;

        /* compiled from: FlightsSeatDetailsCabin.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.FlightsSeatDetailsCabinKt$SeatMapWithCarousel$1$1$1$1$1", m123675f = "FlightsSeatDetailsCabin.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: z22.w$a$a, reason: collision with other inner class name */
        public static final class C90352a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f357749d;

            /* renamed from: e */
            public final /* synthetic */ SeatMapResult f357750e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f357751f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90352a(SeatMapResult seatMapResult, InterfaceC74590v interfaceC74590v, Continuation<? super C90352a> continuation) {
                super(2, continuation);
                this.f357750e = seatMapResult;
                this.f357751f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90352a(this.f357750e, this.f357751f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f357749d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List<FlightsJourneySeatContentFragment.EgcsDisplayAnalytic> listM272150c = this.f357750e.m272150c();
                InterfaceC74590v interfaceC74590v = this.f357751f;
                for (FlightsJourneySeatContentFragment.EgcsDisplayAnalytic egcsDisplayAnalytic : listM272150c) {
                    interfaceC74590v.track(new SeatMapViewServiceFeePresented(C86674o0.m272087k(egcsDisplayAnalytic)), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90352a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: FlightsSeatDetailsCabin.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.FlightsSeatDetailsCabinKt$SeatMapWithCarousel$1$1$2$1", m123675f = "FlightsSeatDetailsCabin.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: z22.w$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f357752d;

            /* renamed from: e */
            public final /* synthetic */ SeatMapResult f357753e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f357754f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SeatMapResult seatMapResult, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f357753e = seatMapResult;
                this.f357754f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f357753e, this.f357754f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f357752d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List<FlightsJourneySeatContentFragment.DisplayAnalytic> listM272149b = this.f357753e.m272149b();
                InterfaceC74590v interfaceC74590v = this.f357754f;
                Iterator<T> it = listM272149b.iterator();
                while (it.hasNext()) {
                    C68042r.m213550m(interfaceC74590v, ((FlightsJourneySeatContentFragment.DisplayAnalytic) it.next()).getClientSideAnalytics(), vr0.f205001h);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(AndroidSeatMapDetailsLoadedQuery.Content content, Modifier modifier, InterfaceC74590v interfaceC74590v, String str, List<SeatConfirmedDetails> list, Function3<? super FlightsSeatCellFragment, ? super FlightsJourneySeatContentFragment.SeatSelectionMessages, ? super FlightsJourneySeatContentFragment.CabinToastMessages, Unit> function3) {
            this.f357743d = content;
            this.f357744e = modifier;
            this.f357745f = interfaceC74590v;
            this.f357746g = str;
            this.f357747h = list;
            this.f357748i = function3;
        }

        /* renamed from: h */
        public static final Unit m272180h(AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess, Function3 function3, InterfaceC74590v interfaceC74590v, String seatKey) {
            List<FlightsSeatCellFragment.AnalyticsList> listM24455a;
            Intrinsics.checkNotNullParameter(seatKey, "seatKey");
            FlightsSeatCellFragment flightsSeatCellFragmentM272081e = C86674o0.m272081e(onFlightsJourneySeatAncillaryCabinSuccess, seatKey);
            if (flightsSeatCellFragmentM272081e != null) {
                FlightsSeatCellFragment.Action action = flightsSeatCellFragmentM272081e.getAction();
                if (action != null && (listM24455a = action.m24455a()) != null) {
                    Iterator<T> it = listM24455a.iterator();
                    while (it.hasNext()) {
                        C68042r.m213549l(interfaceC74590v, C86674o0.m272084h(((FlightsSeatCellFragment.AnalyticsList) it.next()).getFlightsAnalyticsFragment()));
                    }
                }
                function3.invoke(flightsSeatCellFragmentM272081e, C86674o0.m272080d(onFlightsJourneySeatAncillaryCabinSuccess), C86674o0.m272079c(onFlightsJourneySeatAncillaryCabinSuccess));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m272181g(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16 = (i15 & 6) == 0 ? i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2) : i15;
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-772539316, i16, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.SeatMapWithCarousel.<anonymous> (FlightsSeatDetailsCabin.kt:125)");
            }
            final AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess = this.f357743d.m269983a().get(i14).getOnFlightsJourneySeatAncillaryCabinSuccess();
            interfaceC3048a.mo12271u(1988041685);
            int i17 = i16 & 14;
            boolean z14 = i17 == 4;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C86674o0.m272094r(onFlightsJourneySeatAncillaryCabinSuccess, i14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            SeatMapResult seatMapResult = (SeatMapResult) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1988046046);
            if (seatMapResult != null) {
                Modifier modifier = this.f357744e;
                final InterfaceC74590v interfaceC74590v = this.f357745f;
                String str = this.f357746g;
                List<SeatConfirmedDetails> list = this.f357747h;
                final Function3<FlightsSeatCellFragment, FlightsJourneySeatContentFragment.SeatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages, Unit> function3 = this.f357748i;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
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
                Boolean bool = Boolean.TRUE;
                interfaceC3048a.mo12271u(571989720);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(seatMapResult) | interfaceC3048a.mo12203Q(interfaceC74590v);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C90352a(seatMapResult, interfaceC74590v, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048a, 6);
                FlightsSeatMapData flightsSeatMapData = new FlightsSeatMapData(seatMapResult, str, list, null, null, 24, null);
                interfaceC3048a.mo12271u(572018144);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(onFlightsJourneySeatAncillaryCabinSuccess) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(function3);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: z22.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86689w.a.m272180h(onFlightsJourneySeatAncillaryCabinSuccess, function3, interfaceC74590v, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C86652d0.m272015f(null, flightsSeatMapData, false, (Function1) objMo12199O3, interfaceC3048a, 384, 1);
                interfaceC3048a.mo12244l();
                Integer numValueOf = Integer.valueOf(i14);
                interfaceC3048a.mo12271u(-2036976202);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(seatMapResult) | interfaceC3048a.mo12203Q(interfaceC74590v);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new b(seatMapResult, interfaceC74590v, null);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(numValueOf, (Function2) objMo12199O4, interfaceC3048a, i17);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            AndroidSeatMapDetailsLoadedQuery.OnFlightsJourneySeatAncillaryCabinFailure onFlightsJourneySeatAncillaryCabinFailure = this.f357743d.m269983a().get(i14).getOnFlightsJourneySeatAncillaryCabinFailure();
            if (onFlightsJourneySeatAncillaryCabinFailure != null) {
                Modifier modifier2 = this.f357744e;
                InterfaceC74590v interfaceC74590v2 = this.f357745f;
                C53626d.m168096d(C86674o0.m272089m(onFlightsJourneySeatAncillaryCabinFailure.getErrorMessage(), interfaceC3048a, 0), modifier2, interfaceC3048a, 0, 0);
                List<SeatDetailsErrorFragment.OnViewedAnalyticsList> listM24526b = onFlightsJourneySeatAncillaryCabinFailure.getErrorMessage().getSeatDetailsErrorFragment().m24526b();
                if (listM24526b != null) {
                    for (SeatDetailsErrorFragment.OnViewedAnalyticsList onViewedAnalyticsList : listM24526b) {
                        C68042r.m213549l(interfaceC74590v2, new ClientSideAnalytics(onViewedAnalyticsList.getLinkName(), onViewedAnalyticsList.getReferrerId(), vr0.f205001h));
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m272181g(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsSeatDetailsCabin.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.FlightsSeatDetailsCabinKt$setSeatMapAnimation$1$1", m123675f = "FlightsSeatDetailsCabin.kt", m123676l = {90, TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE, 98}, m123677m = "invokeSuspend")
    /* renamed from: z22.w$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f357755d;

        /* renamed from: e */
        public final /* synthetic */ boolean f357756e;

        /* renamed from: f */
        public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.Content f357757f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f357758g;

        /* renamed from: h */
        public final /* synthetic */ int f357759h;

        /* renamed from: i */
        public final /* synthetic */ int f357760i;

        /* renamed from: j */
        public final /* synthetic */ int f357761j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f357762k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, AndroidSeatMapDetailsLoadedQuery.Content content, PagerState pagerState, int i14, int i15, int i16, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f357756e = z14;
            this.f357757f = content;
            this.f357758g = pagerState;
            this.f357759h = i14;
            this.f357760i = i15;
            this.f357761j = i16;
            this.f357762k = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f357756e, this.f357757f, this.f357758g, this.f357759h, this.f357760i, this.f357761j, this.f357762k, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
        
            if (ik3.PagerState.m104307s(r5, r6, 0.0f, r11, 2, null) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
        
            if (androidx.compose.foundation.gestures.C1914g0.m6874a(r11, r12, r1, r11) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
        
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
                int r1 = r11.f357755d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.m122984b(r12)
                goto L92
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                kotlin.ResultKt.m122984b(r12)
                goto L64
            L22:
                kotlin.ResultKt.m122984b(r12)
                goto L94
            L27:
                kotlin.ResultKt.m122984b(r12)
                boolean r12 = r11.f357756e
                if (r12 == 0) goto L7f
                n0.d3<java.lang.Boolean> r12 = r11.f357762k
                boolean r12 = z22.C86689w.m272175h(r12)
                if (r12 != 0) goto L7f
                yr.b$b r12 = r11.f357757f
                java.util.List r12 = r12.m269983a()
                int r12 = r12.size()
                int r12 = r12 - r4
                ik3.f r1 = r11.f357758g
                int r1 = r1.m104309f()
                r2 = 0
                if (r12 <= r1) goto L4e
                int r12 = r11.f357759h
                float r12 = (float) r12
                goto L4f
            L4e:
                r12 = r2
            L4f:
                int r1 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
                if (r1 != 0) goto L67
                ik3.f r5 = r11.f357758g
                int r6 = r11.f357761j
                r11.f357755d = r3
                r7 = 0
                r9 = 2
                r10 = 0
                r8 = r11
                java.lang.Object r11 = ik3.PagerState.m104307s(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L64
                goto L91
            L64:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                goto L94
            L67:
                r8 = r11
                ik3.f r11 = r8.f357758g
                int r1 = r8.f357760i
                v.d0 r2 = kotlin.C76927m0.m241043e()
                r5 = 0
                r6 = 0
                v.y1 r1 = kotlin.C76914j.m240974n(r1, r6, r2, r3, r5)
                r8.f357755d = r4
                java.lang.Object r11 = androidx.compose.foundation.gestures.C1914g0.m6874a(r11, r12, r1, r8)
                if (r11 != r0) goto L94
                goto L91
            L7f:
                r8 = r11
                ik3.f r1 = r8.f357758g
                r11 = r2
                int r2 = r8.f357761j
                r8.f357755d = r11
                r3 = 0
                r5 = 2
                r6 = 0
                r4 = r8
                java.lang.Object r11 = ik3.PagerState.m104307s(r1, r2, r3, r4, r5, r6)
                if (r11 != r0) goto L92
            L91:
                return r0
            L92:
                kotlin.Unit r11 = kotlin.Unit.f159932a
            L94:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: z22.C86689w.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272171d(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r18, final int r19, java.lang.String r20, boolean r21, @org.jetbrains.annotations.NotNull final ik3.PagerState r22, @org.jetbrains.annotations.NotNull final p786yr.AndroidSeatMapDetailsLoadedQuery.Content r23, @org.jetbrains.annotations.NotNull final java.util.List<w22.SeatConfirmedDetails> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super as.FlightsSeatCellFragment, ? super as.FlightsJourneySeatContentFragment.SeatSelectionMessages, ? super as.FlightsJourneySeatContentFragment.CabinToastMessages, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z22.C86689w.m272171d(androidx.compose.ui.Modifier, int, java.lang.String, boolean, ik3.f, yr.b$b, java.util.List, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m272172e(Modifier modifier, int i14, String str, boolean z14, PagerState pagerState, AndroidSeatMapDetailsLoadedQuery.Content content, List list, Function3 function3, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272171d(modifier, i14, str, z14, pagerState, content, list, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m272173f(@NotNull final AndroidSeatMapDetailsLoadedQuery.Content journeyData, @NotNull final PagerState pagerState, @NotNull final Modifier modifier, @NotNull final String selectedState, @NotNull final List<SeatConfirmedDetails> seatConfirmedDetails, @NotNull final InterfaceC74590v tracking, @NotNull final Function3<? super FlightsSeatCellFragment, ? super FlightsJourneySeatContentFragment.SeatSelectionMessages, ? super FlightsJourneySeatContentFragment.CabinToastMessages, Unit> onSeatButtonClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(journeyData, "journeyData");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(selectedState, "selectedState");
        Intrinsics.checkNotNullParameter(seatConfirmedDetails, "seatConfirmedDetails");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onSeatButtonClicked, "onSeatButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1428688258);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(journeyData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(seatConfirmedDetails) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSeatButtonClicked) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1428688258, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.SeatMapWithCarousel (FlightsSeatDetailsCabin.kt:115)");
            }
            C18444n.m46137e(journeyData.m269983a().size(), null, pagerState, AbstractC18438k.a.f57236b, null, C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b), false, false, false, C76975c.m241308e(-772539316, true, new a(journeyData, modifier, tracking, selectedState, seatConfirmedDetails, onSeatButtonClicked), interfaceC3048aMo12172C, 54), null, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 920125440 | (AbstractC18438k.a.f57237c << 9), 0, 1042);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z22.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86689w.m272174g(journeyData, pagerState, modifier, selectedState, seatConfirmedDetails, tracking, onSeatButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m272174g(AndroidSeatMapDetailsLoadedQuery.Content content, PagerState pagerState, Modifier modifier, String str, List list, InterfaceC74590v interfaceC74590v, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272173f(content, pagerState, modifier, str, list, interfaceC74590v, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m272176i(@NotNull final AndroidSeatMapDetailsLoadedQuery.Content journeyData, final int i14, final boolean z14, @NotNull final PagerState pagerState, InterfaceC3048a interfaceC3048a, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(journeyData, "journeyData");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1479406545);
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
                C3049b.m12472S(1479406545, i17, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.setSeatMapAnimation (FlightsSeatDetailsCabin.kt:72)");
            }
            InterfaceC53426d3<Boolean> interfaceC53426d3M7a = C0006b.m7a(pagerState.m104312i(), interfaceC3048aMo12172C, 0);
            int i18 = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDisplayMetrics().widthPixels;
            int iM48579a = C18523h.f60326a.m48579a(interfaceC3048aMo12172C, C18523h.f60327b);
            Integer numValueOf = Integer.valueOf(i14);
            interfaceC3048aMo12172C.mo12271u(1919808799);
            boolean zMo12268t = ((i17 & 112) == 32) | ((i17 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M7a) | interfaceC3048aMo12172C.mo12203Q(journeyData) | ((i17 & 7168) == 2048) | interfaceC3048aMo12172C.mo12283y(i18) | interfaceC3048aMo12172C.mo12283y(iM48579a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                b bVar = new b(z14, journeyData, pagerState, i18, iM48579a, i14, interfaceC53426d3M7a, null);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O = bVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, (i17 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z22.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86689w.m272178k(journeyData, i14, z14, pagerState, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final boolean m272177j(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final Unit m272178k(AndroidSeatMapDetailsLoadedQuery.Content content, int i14, boolean z14, PagerState pagerState, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m272176i(content, i14, z14, pagerState, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
