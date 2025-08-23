package w22;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2765k;
import androidx.compose.material.C2770l;
import androidx.compose.material.C2775m;
import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import as.FlightsJourneySeatContentFragment;
import as.FlightsSeatCellFragment;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import e52.C24080m0;
import ik3.PagerState;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import l22.FlightAncillaryToolbarData;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.EnumC51946zk;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.gb1;
import md0.i91;
import o22.AbstractC56850a;
import o22.C56854e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p226f1.InterfaceC26244f;
import p415lq.FlightsDialogFragment;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p760y0.SnapshotStateMap;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p786yr.FlightsAncillarySeatsUpdateMutation;
import p786yr.SeatFooterOnSelectionQuery;
import r22.C63597h;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import sb3.EnumC68193r;
import uz2.AbstractC76863d;
import w22.C78723d1;
import x22.C81483h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import y22.C84727g;
import y22.C84728h;
import y22.LegendFloatingButton;
import y22.SeatLegendBottomSheetModel;
import z22.C86656f0;
import z22.C86674o0;
import z22.C86689w;

/* compiled from: SeatAncillarySelection.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aS\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00072\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00020\n0\tj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0016\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0093\u0001\u0010*\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u000e\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010%\u001a\u00020\u00002\u0014\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010'0&2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0001¢\u0006\u0004\b*\u0010+\u001a=\u00101\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0'2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0'H\u0001¢\u0006\u0004\b1\u00102\u001a=\u00105\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0016\u001a\u00020\r2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f03H\u0001¢\u0006\u0004\b5\u00106\u001a!\u00109\u001a\u00020\u000f2\b\b\u0002\u00108\u001a\u0002072\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010;\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b;\u0010<\u001aU\u0010B\u001a\u00020\u000f2\u0006\u00108\u001a\u0002072\u0006\u0010>\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u0016\u001a\u00020\r2\u000e\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u000f03H\u0001¢\u0006\u0004\bB\u0010C*\n\u0010D\"\u00020\u00022\u00020\u0002*\n\u0010E\"\u00020\"2\u00020\"¨\u0006O²\u0006\u000e\u0010-\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010@\u001a\u0004\u0018\u00010?8\nX\u008a\u0084\u0002²\u0006\u0014\u0010H\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010F8\nX\u008a\u0084\u0002²\u0006\u0012\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I8\nX\u008a\u0084\u0002²\u0006\f\u0010M\u001a\u00020L8\nX\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, m122960d2 = {"Lw22/b;", "loadingData", "Lyr/b$n;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatAncillaryLoadedData;", "seatAncillary", "La03/n;", "Lyr/d$b;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/FooterVMType;", "seatSelectionViewModel", "La03/e;", "Lyr/c$b;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/BookingVMType;", "bookingViewModel", "Lw22/m1;", "seatMapViewModel", "", "y", "(Lw22/b;Lyr/b$n;La03/n;La03/e;Lw22/m1;Landroidx/compose/runtime/a;I)V", "Ly0/x;", "", "", "dialogStateMap", "viewModel", "Y", "(Ly0/x;Lw22/m1;)V", "", "legIndex", "animationChangeRequired", "Lyr/b$b;", "content", "Lw22/p0;", "seatSelectionAction", "Landroidx/compose/material/h3;", "snackBarHostState", "Lro/b$p;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatCellDetailsLoadingData;", "seatCellLoading", "ancillaryLoading", "Ln0/i1;", "Lkotlin/Function0;", "dialog", "dialogState", "F", "(IZLw22/m1;Lyr/b$b;Lw22/p0;Landroidx/compose/material/h3;Lro/b$p;Lyr/b$n;Lw22/b;Ln0/i1;Ly0/x;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/material/m;", "bottomSheetState", "Landroidx/compose/ui/graphics/Color;", "scrimColor", "onClose", "K", "(Landroidx/compose/material/m;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "onFlightLegChanged", "u", "(ILyr/b$b;Lw22/m1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "n", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;II)V", "p", "(Lw22/m1;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/l;", "bottomSheetScaffoldState", "Lw22/o1;", "currentSelectedSeat", "Landroidx/compose/foundation/layout/f1;", "s", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/l;Lw22/o1;Lw22/m1;Lro/b$p;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "SeatAncillaryLoadedData", "SeatCellDetailsLoadingData", "Luz2/d;", "Lo22/a;", "journeySeatFooter", "", "Lw22/i1;", "seatConfirmedDetails", "", "alpha", "toastUpdates", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w22.d1 */
/* loaded from: classes19.dex */
public final class C78723d1 {

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$InitializeSnackBarHostState$1$1$1", m123675f = "SeatAncillarySelection.kt", m123676l = {489}, m123677m = "invokeSuspend")
    /* renamed from: w22.d1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f322860d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f322861e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<String> f322862f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2749h3 c2749h3, InterfaceC53426d3<String> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f322861e = c2749h3;
            this.f322862f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f322861e, this.f322862f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f322860d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2728d3 interfaceC2728d3M10860b = this.f322861e.m10860b();
                if (interfaceC2728d3M10860b != null) {
                    interfaceC2728d3M10860b.dismiss();
                }
                C2749h3 c2749h3 = this.f322861e;
                String strM247235q = C78723d1.m247235q(this.f322862f);
                this.f322860d = 1;
                if (C2749h3.m10859e(c2749h3, strM247235q, null, null, this, 6, null) == objM68194g) {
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

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w22.d1$b */
    public static final class b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SelectedSeatState f322863d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC78750m1 f322864e;

        /* renamed from: f */
        public final /* synthetic */ AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading f322865f;

        /* renamed from: g */
        public final /* synthetic */ C2770l f322866g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f322867h;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatDetailsBottomSheet$1$1$1$1$1$1", m123675f = "SeatAncillarySelection.kt", m123676l = {533}, m123677m = "invokeSuspend")
        /* renamed from: w22.d1$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f322868d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f322869e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2770l c2770l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f322869e = c2770l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f322869e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f322868d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86656f0 c86656f0 = C86656f0.f357631a;
                    C2770l c2770l = this.f322869e;
                    this.f322868d = 1;
                    if (c86656f0.m272032b(c2770l, this) == objM68194g) {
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

        public b(SelectedSeatState selectedSeatState, InterfaceC78750m1 interfaceC78750m1, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, C2770l c2770l, InterfaceC84103o0 interfaceC84103o0) {
            this.f322863d = selectedSeatState;
            this.f322864e = interfaceC78750m1;
            this.f322865f = onFlightsSeatCellDetailsLoading;
            this.f322866g = c2770l;
            this.f322867h = interfaceC84103o0;
        }

        /* renamed from: h */
        public static final Unit m247246h(InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2770l, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m247247g(InterfaceC2039q BottomSheetScaffold, InterfaceC3048a interfaceC3048a, int i14) {
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputMo247315D;
            Intrinsics.checkNotNullParameter(BottomSheetScaffold, "$this$BottomSheetScaffold");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(387913749, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsBottomSheet.<anonymous> (SeatAncillarySelection.kt:520)");
            }
            if (this.f322863d != null && (flightsAncillaryCriteriaInputMo247315D = this.f322864e.mo247315D()) != null) {
                AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading = this.f322865f;
                final C2770l c2770l = this.f322866g;
                InterfaceC78750m1 interfaceC78750m1 = this.f322864e;
                final InterfaceC84103o0 interfaceC84103o0 = this.f322867h;
                interfaceC3048a.mo12271u(1395878292);
                if (onFlightsSeatCellDetailsLoading != null) {
                    boolean zM11004f = c2770l.getBottomSheetState().m11004f();
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0.Present presentM146518b = companion.m146518b(i91.f192828g);
                    AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(interfaceC78750m1.getShoppingContextInput());
                    interfaceC3048a.mo12271u(-1852818941);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(c2770l);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: w22.e1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C78723d1.b.m247246h(interfaceC84103o0, c2770l);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C78737i0.m247365b(null, flightsAncillaryCriteriaInputMo247315D, presentM146518b, abstractC46506w0M146519c, null, null, null, false, null, null, null, zM11004f, onFlightsSeatCellDetailsLoading, false, (Function0) objMo12199O, interfaceC3048a, 0, 3072, 2033);
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m247247g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatSelectionLoaded$1$1", m123675f = "SeatAncillarySelection.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.d1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f322870d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC78750m1 f322871e;

        /* renamed from: f */
        public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded f322872f;

        /* renamed from: g */
        public final /* synthetic */ AncillarySeatSelectionDataModel f322873g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0087n<SeatFooterOnSelectionQuery.Data> f322874h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> f322875i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC78750m1 interfaceC78750m1, AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, InterfaceC0087n<SeatFooterOnSelectionQuery.Data> interfaceC0087n, InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> interfaceC0078e, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f322871e = interfaceC78750m1;
            this.f322872f = onFlightsSeatAncillaryDetailsLoaded;
            this.f322873g = ancillarySeatSelectionDataModel;
            this.f322874h = interfaceC0087n;
            this.f322875i = interfaceC0078e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f322871e, this.f322872f, this.f322873g, this.f322874h, this.f322875i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f322870d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC78750m1 interfaceC78750m1 = this.f322871e;
            AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded = this.f322872f;
            String journeyContinuationId = this.f322873g.getJourneyContinuationId();
            InterfaceC0087n<SeatFooterOnSelectionQuery.Data> interfaceC0087n = this.f322874h;
            InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> interfaceC0078e = this.f322875i;
            EnumC51946zk ancillaryShoppingPath = this.f322873g.getAncillaryShoppingPath();
            FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = this.f322873g.getFlightsDetailComponentsCriteriaInput();
            gb1 flightsExperience = this.f322872f.getFlightsExperience();
            AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = this.f322873g.getSeatCellDetails();
            interfaceC78750m1.mo247317H1(onFlightsSeatAncillaryDetailsLoaded, journeyContinuationId, interfaceC0087n, interfaceC0078e, ancillaryShoppingPath, flightsDetailComponentsCriteriaInput, flightsExperience, seatCellDetails != null ? seatCellDetails.getOnFlightsSeatCellDetailsLoading() : null, this.f322873g.getShoppingContextInput());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w22.d1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded f322876d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC78750m1 f322877e;

        /* renamed from: f */
        public final /* synthetic */ FlightsDialogFragment f322878f;

        /* renamed from: g */
        public final /* synthetic */ AncillarySeatSelectionDataModel f322879g;

        /* renamed from: h */
        public final /* synthetic */ C2749h3 f322880h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f322881i;

        /* renamed from: j */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f322882j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Integer> f322883k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f322884l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f322885m;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.d1$d$a */
        public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<Integer, Unit> {
            public a(Object obj) {
                super(1, obj, InterfaceC78750m1.class, "updateFlightLeg", "updateFlightLeg(I)Lkotlinx/coroutines/Job;", 8);
            }

            /* renamed from: a */
            public final void m247253a(int i14) {
                ((InterfaceC78750m1) this.receiver).mo247350z0(i14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                m247253a(num.intValue());
                return Unit.f159932a;
            }
        }

        public d(AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded, InterfaceC78750m1 interfaceC78750m1, FlightsDialogFragment flightsDialogFragment, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, C2749h3 c2749h3, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, InterfaceC53426d3<Integer> interfaceC53426d3, InterfaceC53426d3<Boolean> interfaceC53426d32, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f322876d = onFlightsSeatAncillaryDetailsLoaded;
            this.f322877e = interfaceC78750m1;
            this.f322878f = flightsDialogFragment;
            this.f322879g = ancillarySeatSelectionDataModel;
            this.f322880h = c2749h3;
            this.f322881i = interfaceC53449i1;
            this.f322882j = snapshotStateMap;
            this.f322883k = interfaceC53426d3;
            this.f322884l = interfaceC53426d32;
            this.f322885m = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m247250i(InterfaceC53449i1 interfaceC53449i1) {
            C78723d1.m247196C(interfaceC53449i1, !C78723d1.m247195B(interfaceC53449i1));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m247251k(InterfaceC53449i1 interfaceC53449i1, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, InterfaceC78750m1 interfaceC78750m1, Function0 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            interfaceC53449i1.setValue(action);
            C24080m0.f85030a.m70970c(flightsDialogFragment.getDialogId().name(), snapshotStateMap);
            interfaceC78750m1.mo247346h3(true);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m247252h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1203462321, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatSelectionLoaded.<anonymous> (SeatAncillarySelection.kt:118)");
            }
            AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded = this.f322876d;
            final InterfaceC78750m1 interfaceC78750m1 = this.f322877e;
            final FlightsDialogFragment flightsDialogFragment = this.f322878f;
            AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel = this.f322879g;
            C2749h3 c2749h3 = this.f322880h;
            final InterfaceC53449i1<Function0<Unit>> interfaceC53449i1 = this.f322881i;
            final SnapshotStateMap<String, Boolean> snapshotStateMap = this.f322882j;
            InterfaceC53426d3<Integer> interfaceC53426d3 = this.f322883k;
            InterfaceC53426d3<Boolean> interfaceC53426d32 = this.f322884l;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f322885m;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int iM247197D = C78723d1.m247197D(interfaceC53426d3);
            boolean zM247198E = C78723d1.m247198E(interfaceC53426d32);
            AndroidSeatMapDetailsLoadedQuery.Content content = onFlightsSeatAncillaryDetailsLoaded.getContent();
            interfaceC3048a.mo12271u(713538119);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC78750m1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC78750m1);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(713540782);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function0() { // from class: w22.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78723d1.d.m247250i(interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(713543678);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(flightsDialogFragment) | interfaceC3048a.mo12203Q(interfaceC78750m1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: w22.g1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78723d1.d.m247251k(interfaceC53449i1, flightsDialogFragment, snapshotStateMap, interfaceC78750m1, (Function0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            SeatAncillarySelectionAction seatAncillarySelectionAction = new SeatAncillarySelectionAction(function1, function0, (Function1) objMo12199O3);
            AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = ancillarySeatSelectionDataModel.getSeatCellDetails();
            C78723d1.m247199F(iM247197D, zM247198E, interfaceC78750m1, content, seatAncillarySelectionAction, c2749h3, seatCellDetails != null ? seatCellDetails.getOnFlightsSeatCellDetailsLoading() : null, onFlightsSeatAncillaryDetailsLoaded, ancillarySeatSelectionDataModel, interfaceC53449i1, snapshotStateMap, interfaceC3048a, 805502976, 6, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m247252h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f322886d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C3673l0 c3673l0) {
            super(1);
            this.f322886d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f322886d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w22.d1$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f322887d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f322888e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f322889f;

        /* renamed from: g */
        public final /* synthetic */ C2770l f322890g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC78750m1 f322891h;

        /* renamed from: i */
        public final /* synthetic */ AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading f322892i;

        /* renamed from: j */
        public final /* synthetic */ ContextInput f322893j;

        /* renamed from: k */
        public final /* synthetic */ SeatAncillarySelectionAction f322894k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53426d3 f322895l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC84103o0 f322896m;

        /* renamed from: n */
        public final /* synthetic */ AncillarySeatSelectionDataModel f322897n;

        /* renamed from: o */
        public final /* synthetic */ FlightsDialogFragment f322898o;

        /* renamed from: p */
        public final /* synthetic */ SnapshotStateMap f322899p;

        /* renamed from: q */
        public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.Content f322900q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1 f322901r;

        /* renamed from: s */
        public final /* synthetic */ int f322902s;

        /* renamed from: t */
        public final /* synthetic */ FlightsDialogFragment f322903t;

        /* renamed from: u */
        public final /* synthetic */ C2749h3 f322904u;

        /* renamed from: v */
        public final /* synthetic */ boolean f322905v;

        /* renamed from: w */
        public final /* synthetic */ PagerState f322906w;

        /* renamed from: x */
        public final /* synthetic */ InterfaceC53426d3 f322907x;

        /* renamed from: y */
        public final /* synthetic */ InterfaceC53426d3 f322908y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C2770l c2770l, InterfaceC78750m1 interfaceC78750m1, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, ContextInput contextInput, SeatAncillarySelectionAction seatAncillarySelectionAction, InterfaceC53426d3 interfaceC53426d3, InterfaceC84103o0 interfaceC84103o0, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, AndroidSeatMapDetailsLoadedQuery.Content content, InterfaceC53449i1 interfaceC53449i1, int i15, FlightsDialogFragment flightsDialogFragment2, C2749h3 c2749h3, boolean z14, PagerState pagerState, InterfaceC53426d3 interfaceC53426d32, InterfaceC53426d3 interfaceC53426d33) {
            super(2);
            this.f322888e = constraintLayoutScope;
            this.f322889f = function0;
            this.f322890g = c2770l;
            this.f322891h = interfaceC78750m1;
            this.f322892i = onFlightsSeatCellDetailsLoading;
            this.f322893j = contextInput;
            this.f322894k = seatAncillarySelectionAction;
            this.f322895l = interfaceC53426d3;
            this.f322896m = interfaceC84103o0;
            this.f322897n = ancillarySeatSelectionDataModel;
            this.f322898o = flightsDialogFragment;
            this.f322899p = snapshotStateMap;
            this.f322900q = content;
            this.f322901r = interfaceC53449i1;
            this.f322902s = i15;
            this.f322903t = flightsDialogFragment2;
            this.f322904u = c2749h3;
            this.f322905v = z14;
            this.f322906w = pagerState;
            this.f322907x = interfaceC53426d32;
            this.f322908y = interfaceC53426d33;
            this.f322887d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f322888e.getHelpersHashCode();
            this.f322888e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f322888e;
            interfaceC3048a.mo12271u(-1003314430);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            AbstractC3668j.HorizontalAnchor horizontalAnchorM15671i = AbstractC3668j.m15671i(constraintLayoutScope, new C3662g[]{c3662gM15584b, c3662gM15583a}, 0.0f, 2, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1417839685);
            boolean zMo12268t = interfaceC3048a.mo12268t(horizontalAnchorM15671i);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(horizontalAnchorM15671i);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O);
            SelectedSeatState selectedSeatStateM247200G = C78723d1.m247200G(this.f322895l);
            C2770l c2770l = this.f322890g;
            InterfaceC78750m1 interfaceC78750m1 = this.f322891h;
            C78723d1.m247237s(modifierM15580o, c2770l, selectedSeatStateM247200G, interfaceC78750m1, this.f322892i, C76975c.m241308e(170846299, true, new h(c2770l, this.f322896m, this.f322897n, this.f322898o, this.f322899p, interfaceC78750m1, this.f322900q, this.f322901r, this.f322902s, this.f322894k, this.f322903t, this.f322904u, this.f322905v, this.f322906w, this.f322895l, this.f322907x), interfaceC3048a, 54), interfaceC3048a, 196608);
            AbstractC76863d abstractC76863dM247201H = C78723d1.m247201H(this.f322908y);
            interfaceC3048a.mo12271u(-1417676673);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = i.f322966d;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O2);
            interfaceC3048a.mo12271u(-1417670003);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f322891h) | interfaceC3048a.mo12203Q(this.f322893j) | interfaceC3048a.mo12268t(this.f322894k);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new j(this.f322891h, this.f322893j, this.f322894k);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C56854e.m177289c(modifierM15580o2, abstractC76863dM247201H, null, (Function0) objMo12199O3, interfaceC3048a, (AbstractC76863d.f311893d << 3) | 384, 0);
            SelectedSeatState selectedSeatStateM247200G2 = C78723d1.m247200G(this.f322895l);
            interfaceC3048a.mo12271u(-1417655062);
            if (selectedSeatStateM247200G2 != null) {
                if (this.f322892i != null) {
                    interfaceC3048a.mo12271u(155109028);
                    SelectedSeatState selectedSeatStateM247200G3 = C78723d1.m247200G(this.f322895l);
                    interfaceC3048a.mo12271u(1113386265);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f322891h) | interfaceC3048a.mo12203Q(this.f322893j) | interfaceC3048a.mo12203Q(this.f322896m) | interfaceC3048a.mo12268t(this.f322890g);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O4 == companion2.m12453a()) {
                        objMo12199O4 = new k(this.f322891h, this.f322896m, this.f322893j, this.f322890g);
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    Function0 function0 = (Function0) objMo12199O4;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1113400315);
                    boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f322891h) | interfaceC3048a.mo12203Q(this.f322893j) | interfaceC3048a.mo12203Q(this.f322896m) | interfaceC3048a.mo12268t(this.f322890g);
                    Object objMo12199O5 = interfaceC3048a.mo12199O();
                    if (zMo12203Q3 || objMo12199O5 == companion2.m12453a()) {
                        objMo12199O5 = new l(this.f322891h, this.f322896m, this.f322893j, this.f322890g);
                        interfaceC3048a.mo12187I(objMo12199O5);
                    }
                    Function0 function02 = (Function0) objMo12199O5;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1113414878);
                    Object objMo12199O6 = interfaceC3048a.mo12199O();
                    if (objMo12199O6 == companion2.m12453a()) {
                        objMo12199O6 = m.f322984d;
                        interfaceC3048a.mo12187I(objMo12199O6);
                    }
                    interfaceC3048a.mo12262r();
                    C81483h.m258030o(selectedSeatStateM247200G3, function0, function02, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O6), interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(156374758);
                    SelectedSeatState selectedSeatStateM247200G4 = C78723d1.m247200G(this.f322895l);
                    interfaceC3048a.mo12271u(1113426348);
                    boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.f322891h) | interfaceC3048a.mo12203Q(this.f322896m) | interfaceC3048a.mo12268t(this.f322890g);
                    Object objMo12199O7 = interfaceC3048a.mo12199O();
                    if (zMo12203Q4 || objMo12199O7 == companion2.m12453a()) {
                        objMo12199O7 = new n(this.f322891h, this.f322896m, this.f322890g);
                        interfaceC3048a.mo12187I(objMo12199O7);
                    }
                    Function0 function03 = (Function0) objMo12199O7;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1113434969);
                    boolean zMo12203Q5 = interfaceC3048a.mo12203Q(this.f322891h) | interfaceC3048a.mo12203Q(this.f322893j) | interfaceC3048a.mo12203Q(this.f322896m) | interfaceC3048a.mo12268t(this.f322890g);
                    Object objMo12199O8 = interfaceC3048a.mo12199O();
                    if (zMo12203Q5 || objMo12199O8 == companion2.m12453a()) {
                        objMo12199O8 = new o(this.f322891h, this.f322896m, this.f322893j, this.f322890g);
                        interfaceC3048a.mo12187I(objMo12199O8);
                    }
                    Function0 function04 = (Function0) objMo12199O8;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1113449019);
                    boolean zMo12203Q6 = interfaceC3048a.mo12203Q(this.f322891h) | interfaceC3048a.mo12203Q(this.f322893j) | interfaceC3048a.mo12203Q(this.f322896m) | interfaceC3048a.mo12268t(this.f322890g);
                    Object objMo12199O9 = interfaceC3048a.mo12199O();
                    if (zMo12203Q6 || objMo12199O9 == companion2.m12453a()) {
                        objMo12199O9 = new p(this.f322891h, this.f322896m, this.f322893j, this.f322890g);
                        interfaceC3048a.mo12187I(objMo12199O9);
                    }
                    Function0 function05 = (Function0) objMo12199O9;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1113463582);
                    Object objMo12199O10 = interfaceC3048a.mo12199O();
                    if (objMo12199O10 == companion2.m12453a()) {
                        objMo12199O10 = q.f323002d;
                        interfaceC3048a.mo12187I(objMo12199O10);
                    }
                    interfaceC3048a.mo12262r();
                    C81483h.m258028m(selectedSeatStateM247200G4, function03, function04, function05, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O10), interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f322888e.getHelpersHashCode() != helpersHashCode) {
                this.f322889f.invoke();
            }
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3668j.HorizontalAnchor f322909d;

        public g(AbstractC3668j.HorizontalAnchor horizontalAnchor) {
            this.f322909d = horizontalAnchor;
        }

        /* renamed from: a */
        public final void m247254a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f322909d, 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m247254a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w22.d1$h */
    public static final class h implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2770l f322910d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f322911e;

        /* renamed from: f */
        public final /* synthetic */ AncillarySeatSelectionDataModel f322912f;

        /* renamed from: g */
        public final /* synthetic */ FlightsDialogFragment f322913g;

        /* renamed from: h */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f322914h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC78750m1 f322915i;

        /* renamed from: j */
        public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.Content f322916j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f322917k;

        /* renamed from: l */
        public final /* synthetic */ int f322918l;

        /* renamed from: m */
        public final /* synthetic */ SeatAncillarySelectionAction f322919m;

        /* renamed from: n */
        public final /* synthetic */ FlightsDialogFragment f322920n;

        /* renamed from: o */
        public final /* synthetic */ C2749h3 f322921o;

        /* renamed from: p */
        public final /* synthetic */ boolean f322922p;

        /* renamed from: q */
        public final /* synthetic */ PagerState f322923q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53426d3<SelectedSeatState> f322924r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53426d3<List<SeatConfirmedDetails>> f322925s;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.d1$h$a */
        public static final class a implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f322926d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f322927e;

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatSelectionPage$1$2$1$1$1", m123675f = "SeatAncillarySelection.kt", m123676l = {216}, m123677m = "invokeSuspend")
            /* renamed from: w22.d1$h$a$a, reason: collision with other inner class name */
            public static final class C90267a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f322928d;

                /* renamed from: e */
                public final /* synthetic */ C2770l f322929e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90267a(C2770l c2770l, Continuation<? super C90267a> continuation) {
                    super(2, continuation);
                    this.f322929e = c2770l;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90267a(this.f322929e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f322928d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C86656f0 c86656f0 = C86656f0.f357631a;
                        C2770l c2770l = this.f322929e;
                        this.f322928d = 1;
                        if (c86656f0.m272031a(c2770l, this) == objM68194g) {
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
                    return ((C90267a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public a(InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
                this.f322926d = interfaceC84103o0;
                this.f322927e = c2770l;
            }

            /* renamed from: a */
            public final void m247256a() {
                C84086k.m264625d(this.f322926d, null, null, new C90267a(this.f322927e, null), 3, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m247256a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: w22.d1$h$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2006f1 f322930d;

            /* renamed from: e */
            public final /* synthetic */ AncillarySeatSelectionDataModel f322931e;

            /* renamed from: f */
            public final /* synthetic */ FlightsDialogFragment f322932f;

            /* renamed from: g */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f322933g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC78750m1 f322934h;

            /* renamed from: i */
            public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.Content f322935i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f322936j;

            /* renamed from: k */
            public final /* synthetic */ int f322937k;

            /* renamed from: l */
            public final /* synthetic */ SeatAncillarySelectionAction f322938l;

            /* renamed from: m */
            public final /* synthetic */ FlightsDialogFragment f322939m;

            /* renamed from: n */
            public final /* synthetic */ C2749h3 f322940n;

            /* renamed from: o */
            public final /* synthetic */ boolean f322941o;

            /* renamed from: p */
            public final /* synthetic */ PagerState f322942p;

            /* renamed from: q */
            public final /* synthetic */ InterfaceC53426d3<SelectedSeatState> f322943q;

            /* renamed from: r */
            public final /* synthetic */ InterfaceC53426d3<List<SeatConfirmedDetails>> f322944r;

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$a */
            public static final class a implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC78750m1 f322945d;

                /* renamed from: e */
                public final /* synthetic */ AncillarySeatSelectionDataModel f322946e;

                public a(InterfaceC78750m1 interfaceC78750m1, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel) {
                    this.f322945d = interfaceC78750m1;
                    this.f322946e = ancillarySeatSelectionDataModel;
                }

                /* renamed from: a */
                public final void m247258a() {
                    this.f322945d.mo247346h3(false);
                    Function0<Unit> function0M247183j = this.f322946e.m247183j();
                    if (function0M247183j != null) {
                        function0M247183j.invoke();
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    m247258a();
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$b, reason: collision with other inner class name */
            public static final class C90268b implements Function1<Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ SeatAncillarySelectionAction f322947d;

                public C90268b(SeatAncillarySelectionAction seatAncillarySelectionAction) {
                    this.f322947d = seatAncillarySelectionAction;
                }

                /* renamed from: a */
                public final void m247259a(int i14) {
                    this.f322947d.m247406g().invoke(Integer.valueOf(i14));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    m247259a(num.intValue());
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$c */
            public static final class c implements Function1<C3660f, Unit> {

                /* renamed from: d */
                public static final c f322948d = new c();

                /* renamed from: a */
                public final void m247260a(C3660f constrainAs) {
                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                    InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                    InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                    constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                    m247260a(c3660f);
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$d */
            public static final class d implements Function3<FlightsSeatCellFragment, FlightsJourneySeatContentFragment.SeatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC78750m1 f322949d;

                public d(InterfaceC78750m1 interfaceC78750m1) {
                    this.f322949d = interfaceC78750m1;
                }

                /* renamed from: a */
                public final void m247261a(FlightsSeatCellFragment seatItem, FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages) {
                    Intrinsics.checkNotNullParameter(seatItem, "seatItem");
                    this.f322949d.mo247348m2(seatItem, seatSelectionMessages, cabinToastMessages);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(FlightsSeatCellFragment flightsSeatCellFragment, FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages) {
                    m247261a(flightsSeatCellFragment, seatSelectionMessages, cabinToastMessages);
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$e */
            public static final class e implements Function1<C3660f, Unit> {

                /* renamed from: d */
                public static final e f322950d = new e();

                /* renamed from: a */
                public final void m247262a(C3660f constrainAs) {
                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                    InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                    InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                    InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                    m247262a(c3660f);
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$f */
            public static final class f implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ SeatAncillarySelectionAction f322951d;

                public f(SeatAncillarySelectionAction seatAncillarySelectionAction) {
                    this.f322951d = seatAncillarySelectionAction;
                }

                /* renamed from: a */
                public final void m247263a() {
                    this.f322951d.m247408i().invoke();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    m247263a();
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$g */
            public static final class g implements Function1<C3660f, Unit> {

                /* renamed from: d */
                public static final g f322952d = new g();

                /* renamed from: a */
                public final void m247264a(C3660f constrainAs) {
                    Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                    InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                    InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                    InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                    m247264a(c3660f);
                    return Unit.f159932a;
                }
            }

            /* compiled from: ConstraintLayout.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$h$b$h, reason: collision with other inner class name */
            public static final class C90269h extends Lambda implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ C3673l0 f322953d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90269h(C3673l0 c3673l0) {
                    super(1);
                    this.f322953d = c3673l0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C3679o0.m15752a(semantics, this.f322953d);
                }
            }

            /* compiled from: ConstraintLayout.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: w22.d1$h$b$i */
            public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ int f322954d;

                /* renamed from: e */
                public final /* synthetic */ ConstraintLayoutScope f322955e;

                /* renamed from: f */
                public final /* synthetic */ Function0 f322956f;

                /* renamed from: g */
                public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.Content f322957g;

                /* renamed from: h */
                public final /* synthetic */ SeatAncillarySelectionAction f322958h;

                /* renamed from: i */
                public final /* synthetic */ C2749h3 f322959i;

                /* renamed from: j */
                public final /* synthetic */ int f322960j;

                /* renamed from: k */
                public final /* synthetic */ boolean f322961k;

                /* renamed from: l */
                public final /* synthetic */ PagerState f322962l;

                /* renamed from: m */
                public final /* synthetic */ InterfaceC78750m1 f322963m;

                /* renamed from: n */
                public final /* synthetic */ InterfaceC53426d3 f322964n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC53426d3 f322965o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public i(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AndroidSeatMapDetailsLoadedQuery.Content content, SeatAncillarySelectionAction seatAncillarySelectionAction, C2749h3 c2749h3, int i15, boolean z14, PagerState pagerState, InterfaceC78750m1 interfaceC78750m1, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32) {
                    super(2);
                    this.f322955e = constraintLayoutScope;
                    this.f322956f = function0;
                    this.f322957g = content;
                    this.f322958h = seatAncillarySelectionAction;
                    this.f322959i = c2749h3;
                    this.f322960j = i15;
                    this.f322961k = z14;
                    this.f322962l = pagerState;
                    this.f322963m = interfaceC78750m1;
                    this.f322964n = interfaceC53426d3;
                    this.f322965o = interfaceC53426d32;
                    this.f322954d = i14;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    FlightsSeatCellFragment selectedSeatInfo;
                    if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    int helpersHashCode = this.f322955e.getHelpersHashCode();
                    this.f322955e.mo15579m();
                    ConstraintLayoutScope constraintLayoutScope = this.f322955e;
                    interfaceC3048a.mo12271u(-1961940147);
                    ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                    C3662g c3662gM15583a = c3648aM15582q.m15583a();
                    C3662g c3662gM15584b = c3648aM15582q.m15584b();
                    C3662g c3662gM15585c = c3648aM15582q.m15585c();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(2014924005);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion2.m12453a()) {
                        objMo12199O = c.f322948d;
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                    InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    SelectedSeatState selectedSeatStateM247200G = C78723d1.m247200G(this.f322964n);
                    String id4 = (selectedSeatStateM247200G == null || (selectedSeatInfo = selectedSeatStateM247200G.getSelectedSeatInfo()) == null) ? null : selectedSeatInfo.getId();
                    if (id4 == null) {
                        id4 = "";
                    }
                    List listM247202I = C78723d1.m247202I(this.f322965o);
                    String str = id4;
                    int i15 = this.f322960j;
                    boolean z14 = this.f322961k;
                    PagerState pagerState = this.f322962l;
                    AndroidSeatMapDetailsLoadedQuery.Content content = this.f322957g;
                    interfaceC3048a.mo12271u(-1831229277);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f322963m);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                        objMo12199O2 = new d(this.f322963m);
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C86689w.m272171d(companion, i15, str, z14, pagerState, content, listM247202I, (Function3) objMo12199O2, interfaceC3048a, 6, 0);
                    interfaceC3048a.mo12244l();
                    LegendFloatingButton legendFloatingButtonM266731c = C84728h.m266731c(this.f322957g);
                    interfaceC3048a.mo12271u(2014967611);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (objMo12199O3 == companion2.m12453a()) {
                        objMo12199O3 = e.f322950d;
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3);
                    interfaceC3048a.mo12271u(2014974908);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f322958h);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O4 == companion2.m12453a()) {
                        objMo12199O4 = new f(this.f322958h);
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a.mo12262r();
                    C84727g.m266721i(legendFloatingButtonM266731c, modifierM15580o2, (Function0) objMo12199O4, interfaceC3048a, 0, 0);
                    Modifier modifierM7563G = C2043r1.m7563G(companion, companion3.m12799b(), false, 2, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(modifierM7563G, c18518c.m48128C5(interfaceC3048a, i16), 0.0f, c18518c.m48128C5(interfaceC3048a, i16), 0.0f, 10, null);
                    interfaceC3048a.mo12271u(2014990379);
                    Object objMo12199O5 = interfaceC3048a.mo12199O();
                    if (objMo12199O5 == companion2.m12453a()) {
                        objMo12199O5 = g.f322952d;
                        interfaceC3048a.mo12187I(objMo12199O5);
                    }
                    interfaceC3048a.mo12262r();
                    C78723d1.m247232n(constraintLayoutScope.m15580o(modifierM7352o, c3662gM15585c, (Function1) objMo12199O5), this.f322959i, interfaceC3048a, 0, 0);
                    interfaceC3048a.mo12262r();
                    if (this.f322955e.getHelpersHashCode() != helpersHashCode) {
                        this.f322956f.invoke();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC2006f1 interfaceC2006f1, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap<String, Boolean> snapshotStateMap, InterfaceC78750m1 interfaceC78750m1, AndroidSeatMapDetailsLoadedQuery.Content content, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, int i14, SeatAncillarySelectionAction seatAncillarySelectionAction, FlightsDialogFragment flightsDialogFragment2, C2749h3 c2749h3, boolean z14, PagerState pagerState, InterfaceC53426d3<SelectedSeatState> interfaceC53426d3, InterfaceC53426d3<? extends List<SeatConfirmedDetails>> interfaceC53426d32) {
                this.f322930d = interfaceC2006f1;
                this.f322931e = ancillarySeatSelectionDataModel;
                this.f322932f = flightsDialogFragment;
                this.f322933g = snapshotStateMap;
                this.f322934h = interfaceC78750m1;
                this.f322935i = content;
                this.f322936j = interfaceC53449i1;
                this.f322937k = i14;
                this.f322938l = seatAncillarySelectionAction;
                this.f322939m = flightsDialogFragment2;
                this.f322940n = c2749h3;
                this.f322941o = z14;
                this.f322942p = pagerState;
                this.f322943q = interfaceC53426d3;
                this.f322944r = interfaceC53426d32;
            }

            /* renamed from: a */
            public final void m247257a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-91111721, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatSelectionPage.<anonymous>.<anonymous>.<anonymous> (SeatAncillarySelection.kt:218)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7569d(companion, 0.0f, 1, null), this.f322930d);
                AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel = this.f322931e;
                FlightsDialogFragment flightsDialogFragment = this.f322932f;
                SnapshotStateMap<String, Boolean> snapshotStateMap = this.f322933g;
                InterfaceC78750m1 interfaceC78750m1 = this.f322934h;
                AndroidSeatMapDetailsLoadedQuery.Content content = this.f322935i;
                InterfaceC53449i1<Function0<Unit>> interfaceC53449i1 = this.f322936j;
                int i15 = this.f322937k;
                SeatAncillarySelectionAction seatAncillarySelectionAction = this.f322938l;
                FlightsDialogFragment flightsDialogFragment2 = this.f322939m;
                C2749h3 c2749h3 = this.f322940n;
                boolean z14 = this.f322941o;
                PagerState pagerState = this.f322942p;
                InterfaceC53426d3<SelectedSeatState> interfaceC53426d3 = this.f322943q;
                InterfaceC53426d3<List<SeatConfirmedDetails>> interfaceC53426d32 = this.f322944r;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                FlightAncillaryToolbarData toolbarData = ancillarySeatSelectionDataModel.getToolbarData();
                interfaceC3048a.mo12271u(-134072490);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC78750m1) | interfaceC3048a.mo12203Q(ancillarySeatSelectionDataModel);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(interfaceC78750m1, ancillarySeatSelectionDataModel);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C63597h.m198031n(toolbarData, flightsDialogFragment, snapshotStateMap, interfaceC78750m1, ancillarySeatSelectionDataModel, content, (Function0) objMo12199O, interfaceC3048a, 0, 0);
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                Function0<Unit> value = interfaceC53449i1.getValue();
                interfaceC3048a2.mo12271u(-134065759);
                if (value != null) {
                    C63597h.m198028k(flightsDialogFragment2, snapshotStateMap, false, interfaceC78750m1, value, interfaceC3048a2, 384, 0);
                    interfaceC3048a2 = interfaceC3048a2;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-134046884);
                boolean zMo12268t = interfaceC3048a2.mo12268t(seatAncillarySelectionAction);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C90268b(seatAncillarySelectionAction);
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C78723d1.m247239u(i15, content, interfaceC78750m1, (Function1) objMo12199O2, interfaceC3048a2, 0, 0);
                Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7569d(companion, 0.0f, 1, null), 0.0f, 1, null);
                interfaceC3048a2.mo12197N(-270267587);
                interfaceC3048a2.mo12197N(-3687241);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = new C3673l0();
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12221Z();
                C3673l0 c3673l0 = (C3673l0) objMo12199O3;
                interfaceC3048a2.mo12197N(-3687241);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (objMo12199O4 == companion3.m12453a()) {
                    objMo12199O4 = new ConstraintLayoutScope();
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12221Z();
                ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O4;
                interfaceC3048a2.mo12197N(-3687241);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (objMo12199O5 == companion3.m12453a()) {
                    objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12221Z();
                Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O5, c3673l0, interfaceC3048a2, 4544);
                C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new C90269h(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a2, -819894182, true, new i(constraintLayoutScope, 6, pairM15574j.m122968b(), content, seatAncillarySelectionAction, c2749h3, i15, z14, pagerState, interfaceC78750m1, interfaceC53426d3, interfaceC53426d32)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m247257a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(C2770l c2770l, InterfaceC84103o0 interfaceC84103o0, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap<String, Boolean> snapshotStateMap, InterfaceC78750m1 interfaceC78750m1, AndroidSeatMapDetailsLoadedQuery.Content content, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, int i14, SeatAncillarySelectionAction seatAncillarySelectionAction, FlightsDialogFragment flightsDialogFragment2, C2749h3 c2749h3, boolean z14, PagerState pagerState, InterfaceC53426d3<SelectedSeatState> interfaceC53426d3, InterfaceC53426d3<? extends List<SeatConfirmedDetails>> interfaceC53426d32) {
            this.f322910d = c2770l;
            this.f322911e = interfaceC84103o0;
            this.f322912f = ancillarySeatSelectionDataModel;
            this.f322913g = flightsDialogFragment;
            this.f322914h = snapshotStateMap;
            this.f322915i = interfaceC78750m1;
            this.f322916j = content;
            this.f322917k = interfaceC53449i1;
            this.f322918l = i14;
            this.f322919m = seatAncillarySelectionAction;
            this.f322920n = flightsDialogFragment2;
            this.f322921o = c2749h3;
            this.f322922p = z14;
            this.f322923q = pagerState;
            this.f322924r = interfaceC53426d3;
            this.f322925s = interfaceC53426d32;
        }

        /* renamed from: a */
        public final void m247255a(InterfaceC2006f1 innerPadding, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(innerPadding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(170846299, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatSelectionPage.<anonymous>.<anonymous> (SeatAncillarySelection.kt:213)");
            }
            C2775m bottomSheetState = this.f322910d.getBottomSheetState();
            interfaceC3048a.mo12271u(1113214862);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f322911e) | interfaceC3048a.mo12268t(this.f322910d);
            InterfaceC84103o0 interfaceC84103o0 = this.f322911e;
            C2770l c2770l = this.f322910d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC84103o0, c2770l);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78723d1.m247204K(bottomSheetState, 0L, (Function0) objMo12199O, C76975c.m241308e(-91111721, true, new b(innerPadding, this.f322912f, this.f322913g, this.f322914h, this.f322915i, this.f322916j, this.f322917k, this.f322918l, this.f322919m, this.f322920n, this.f322921o, this.f322922p, this.f322923q, this.f322924r, this.f322925s), interfaceC3048a, 54), interfaceC3048a, 3072, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m247255a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final i f322966d = new i();

        /* renamed from: a */
        public final void m247265a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m247265a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC78750m1 f322967d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f322968e;

        /* renamed from: f */
        public final /* synthetic */ SeatAncillarySelectionAction f322969f;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.d1$j$a */
        public static final class a implements Function1<Function0<? extends Unit>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SeatAncillarySelectionAction f322970d;

            /* compiled from: SeatAncillarySelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: w22.d1$j$a$a, reason: collision with other inner class name */
            public static final class C90270a implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function0<Unit> f322971d;

                public C90270a(Function0<Unit> function0) {
                    this.f322971d = function0;
                }

                /* renamed from: a */
                public final void m247268a() {
                    this.f322971d.invoke();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    m247268a();
                    return Unit.f159932a;
                }
            }

            public a(SeatAncillarySelectionAction seatAncillarySelectionAction) {
                this.f322970d = seatAncillarySelectionAction;
            }

            /* renamed from: a */
            public final void m247267a(Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.f322970d.m247407h().invoke(new C90270a(action));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
                m247267a(function0);
                return Unit.f159932a;
            }
        }

        public j(InterfaceC78750m1 interfaceC78750m1, ContextInput contextInput, SeatAncillarySelectionAction seatAncillarySelectionAction) {
            this.f322967d = interfaceC78750m1;
            this.f322968e = contextInput;
            this.f322969f = seatAncillarySelectionAction;
        }

        /* renamed from: a */
        public final void m247266a() {
            FlightsDetailAncillaryUpdateCriteriaInput flightsDetailAncillaryUpdateCriteriaInputM146515a = this.f322967d.mo247327Q0().m146515a();
            if (flightsDetailAncillaryUpdateCriteriaInputM146515a != null) {
                ContextInput contextInput = this.f322968e;
                this.f322967d.mo247337X1(new FlightsAncillarySeatsUpdateMutation(contextInput, flightsDetailAncillaryUpdateCriteriaInputM146515a, null, 4, null), new a(this.f322969f));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m247266a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$k */
    public static final class k implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC78750m1 f322972d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f322973e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f322974f;

        /* renamed from: g */
        public final /* synthetic */ C2770l f322975g;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatSelectionPage$1$5$1$1$2", m123675f = "SeatAncillarySelection.kt", m123676l = {335}, m123677m = "invokeSuspend")
        /* renamed from: w22.d1$k$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f322976d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f322977e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2770l c2770l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f322977e = c2770l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f322977e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f322976d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86656f0 c86656f0 = C86656f0.f357631a;
                    C2770l c2770l = this.f322977e;
                    this.f322976d = 1;
                    if (c86656f0.m272031a(c2770l, this) == objM68194g) {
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

        public k(InterfaceC78750m1 interfaceC78750m1, InterfaceC84103o0 interfaceC84103o0, ContextInput contextInput, C2770l c2770l) {
            this.f322972d = interfaceC78750m1;
            this.f322973e = interfaceC84103o0;
            this.f322974f = contextInput;
            this.f322975g = c2770l;
        }

        /* renamed from: a */
        public final void m247269a() {
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputM146515a = this.f322972d.mo247333T2().m146515a();
            if (flightsAncillaryCriteriaInputM146515a != null) {
                this.f322972d.mo247347j(new SeatFooterOnSelectionQuery(this.f322974f, flightsAncillaryCriteriaInputM146515a, null, 4, null));
            }
            C84086k.m264625d(this.f322973e, null, null, new a(this.f322975g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m247269a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$l */
    public static final class l implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC78750m1 f322978d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f322979e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f322980f;

        /* renamed from: g */
        public final /* synthetic */ C2770l f322981g;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatSelectionPage$1$5$2$1$2", m123675f = "SeatAncillarySelection.kt", m123676l = {344}, m123677m = "invokeSuspend")
        /* renamed from: w22.d1$l$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f322982d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f322983e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2770l c2770l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f322983e = c2770l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f322983e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f322982d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86656f0 c86656f0 = C86656f0.f357631a;
                    C2770l c2770l = this.f322983e;
                    this.f322982d = 1;
                    if (c86656f0.m272031a(c2770l, this) == objM68194g) {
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

        public l(InterfaceC78750m1 interfaceC78750m1, InterfaceC84103o0 interfaceC84103o0, ContextInput contextInput, C2770l c2770l) {
            this.f322978d = interfaceC78750m1;
            this.f322979e = interfaceC84103o0;
            this.f322980f = contextInput;
            this.f322981g = c2770l;
        }

        /* renamed from: a */
        public final void m247270a() {
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputM146515a = this.f322978d.mo247333T2().m146515a();
            if (flightsAncillaryCriteriaInputM146515a != null) {
                this.f322978d.mo247324P1(new SeatFooterOnSelectionQuery(this.f322980f, flightsAncillaryCriteriaInputM146515a, null, 4, null));
            }
            C84086k.m264625d(this.f322979e, null, null, new a(this.f322981g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m247270a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$m */
    public static final class m implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final m f322984d = new m();

        /* renamed from: a */
        public final void m247271a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m247271a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$n */
    public static final class n implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC78750m1 f322985d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f322986e;

        /* renamed from: f */
        public final /* synthetic */ C2770l f322987f;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatSelectionPage$1$5$4$1$1", m123675f = "SeatAncillarySelection.kt", m123676l = {359}, m123677m = "invokeSuspend")
        /* renamed from: w22.d1$n$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f322988d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f322989e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2770l c2770l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f322989e = c2770l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f322989e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f322988d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86656f0 c86656f0 = C86656f0.f357631a;
                    C2770l c2770l = this.f322989e;
                    this.f322988d = 1;
                    if (c86656f0.m272031a(c2770l, this) == objM68194g) {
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

        public n(InterfaceC78750m1 interfaceC78750m1, InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
            this.f322985d = interfaceC78750m1;
            this.f322986e = interfaceC84103o0;
            this.f322987f = c2770l;
        }

        /* renamed from: a */
        public final void m247272a() {
            this.f322985d.mo247325P2();
            C84086k.m264625d(this.f322986e, null, null, new a(this.f322987f, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m247272a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$o */
    public static final class o implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC78750m1 f322990d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f322991e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f322992f;

        /* renamed from: g */
        public final /* synthetic */ C2770l f322993g;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatSelectionPage$1$5$5$1$2", m123675f = "SeatAncillarySelection.kt", m123676l = {368}, m123677m = "invokeSuspend")
        /* renamed from: w22.d1$o$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f322994d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f322995e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2770l c2770l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f322995e = c2770l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f322995e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f322994d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86656f0 c86656f0 = C86656f0.f357631a;
                    C2770l c2770l = this.f322995e;
                    this.f322994d = 1;
                    if (c86656f0.m272031a(c2770l, this) == objM68194g) {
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

        public o(InterfaceC78750m1 interfaceC78750m1, InterfaceC84103o0 interfaceC84103o0, ContextInput contextInput, C2770l c2770l) {
            this.f322990d = interfaceC78750m1;
            this.f322991e = interfaceC84103o0;
            this.f322992f = contextInput;
            this.f322993g = c2770l;
        }

        /* renamed from: a */
        public final void m247273a() {
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputM146515a = this.f322990d.mo247333T2().m146515a();
            if (flightsAncillaryCriteriaInputM146515a != null) {
                this.f322990d.mo247347j(new SeatFooterOnSelectionQuery(this.f322992f, flightsAncillaryCriteriaInputM146515a, null, 4, null));
            }
            C84086k.m264625d(this.f322991e, null, null, new a(this.f322993g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m247273a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$p */
    public static final class p implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC78750m1 f322996d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f322997e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f322998f;

        /* renamed from: g */
        public final /* synthetic */ C2770l f322999g;

        /* compiled from: SeatAncillarySelection.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$SeatSelectionPage$1$5$6$1$2", m123675f = "SeatAncillarySelection.kt", m123676l = {377}, m123677m = "invokeSuspend")
        /* renamed from: w22.d1$p$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f323000d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f323001e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2770l c2770l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f323001e = c2770l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f323001e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f323000d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86656f0 c86656f0 = C86656f0.f357631a;
                    C2770l c2770l = this.f323001e;
                    this.f323000d = 1;
                    if (c86656f0.m272031a(c2770l, this) == objM68194g) {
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

        public p(InterfaceC78750m1 interfaceC78750m1, InterfaceC84103o0 interfaceC84103o0, ContextInput contextInput, C2770l c2770l) {
            this.f322996d = interfaceC78750m1;
            this.f322997e = interfaceC84103o0;
            this.f322998f = contextInput;
            this.f322999g = c2770l;
        }

        /* renamed from: a */
        public final void m247274a() {
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputM146515a = this.f322996d.mo247333T2().m146515a();
            if (flightsAncillaryCriteriaInputM146515a != null) {
                this.f322996d.mo247324P1(new SeatFooterOnSelectionQuery(this.f322998f, flightsAncillaryCriteriaInputM146515a, null, 4, null));
            }
            C84086k.m264625d(this.f322997e, null, null, new a(this.f322999g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m247274a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.d1$q */
    public static final class q implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final q f323002d = new q();

        /* renamed from: a */
        public final void m247275a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m247275a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAncillarySelection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.SeatAncillarySelectionKt$ToggleScrim$dismissModifier$1$1", m123675f = "SeatAncillarySelection.kt", m123676l = {409}, m123677m = "invokeSuspend")
    /* renamed from: w22.d1$r */
    public static final class r extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323003d;

        /* renamed from: e */
        public /* synthetic */ Object f323004e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f323005f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Function0<Unit> function0, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f323005f = function0;
        }

        /* renamed from: n */
        public static final Unit m247277n(Function0 function0, C21061g c21061g) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            r rVar = new r(this.f323005f, continuation);
            rVar.f323004e = obj;
            return rVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323003d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f323004e;
                final Function0<Unit> function0 = this.f323005f;
                Function1 function1 = new Function1() { // from class: w22.h1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C78723d1.r.m247277n(function0, (C21061g) obj2);
                    }
                };
                this.f323003d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, function1, this, 7, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m247194A(AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded, InterfaceC0087n interfaceC0087n, InterfaceC0078e interfaceC0078e, InterfaceC78750m1 interfaceC78750m1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247243y(ancillarySeatSelectionDataModel, onFlightsSeatAncillaryDetailsLoaded, interfaceC0087n, interfaceC0078e, interfaceC78750m1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final boolean m247195B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final void m247196C(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public static final int m247197D(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: E */
    public static final boolean m247198E(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013f  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247199F(int r30, boolean r31, w22.InterfaceC78750m1 r32, @org.jetbrains.annotations.NotNull final p786yr.AndroidSeatMapDetailsLoadedQuery.Content r33, @org.jetbrains.annotations.NotNull final w22.SeatAncillarySelectionAction r34, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r35, final ro.AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading r36, @org.jetbrains.annotations.NotNull final p786yr.AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded r37, @org.jetbrains.annotations.NotNull final w22.AncillarySeatSelectionDataModel r38, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<kotlin.jvm.functions.Function0<kotlin.Unit>> r39, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78723d1.m247199F(int, boolean, w22.m1, yr.b$b, w22.p0, androidx.compose.material.h3, ro.b$p, yr.b$n, w22.b, n0.i1, y0.x, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: G */
    public static final SelectedSeatState m247200G(InterfaceC53426d3<SelectedSeatState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: H */
    public static final AbstractC76863d<AbstractC56850a> m247201H(InterfaceC53426d3<? extends AbstractC76863d<? extends AbstractC56850a>> interfaceC53426d3) {
        return (AbstractC76863d) interfaceC53426d3.getValue();
    }

    /* renamed from: I */
    public static final List<SeatConfirmedDetails> m247202I(InterfaceC53426d3<? extends List<SeatConfirmedDetails>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: J */
    public static final Unit m247203J(int i14, boolean z14, InterfaceC78750m1 interfaceC78750m1, AndroidSeatMapDetailsLoadedQuery.Content content, SeatAncillarySelectionAction seatAncillarySelectionAction, C2749h3 c2749h3, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m247199F(i14, z14, interfaceC78750m1, content, seatAncillarySelectionAction, c2749h3, onFlightsSeatCellDetailsLoading, onFlightsSeatAncillaryDetailsLoaded, ancillarySeatSelectionDataModel, interfaceC53449i1, snapshotStateMap, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ab  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247204K(@org.jetbrains.annotations.NotNull final androidx.compose.material.C2775m r24, long r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78723d1.m247204K(androidx.compose.material.m, long, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final float m247205L(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: M */
    public static final Unit m247206M(String str, final Function0 function0, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241593B(semantics, null, new Function0() { // from class: w22.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C78723d1.m247207N(function0));
            }
        }, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final boolean m247207N(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* renamed from: O */
    public static final Unit m247208O(long j14, InterfaceC53426d3 interfaceC53426d3, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC26244f.m77888i1(Canvas, j14, 0L, 0L, m247205L(interfaceC53426d3), null, null, 0, 118, null);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m247209P(C2775m c2775m, long j14, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m247204K(c2775m, j14, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m247218Y(@NotNull SnapshotStateMap<String, Boolean> dialogStateMap, @NotNull InterfaceC78750m1 viewModel) {
        Intrinsics.checkNotNullParameter(dialogStateMap, "dialogStateMap");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel instanceof C78730g) {
            Boolean bool = dialogStateMap.get("SEAT_CONTINUE_BOOKING");
            Boolean bool2 = Boolean.FALSE;
            if (Intrinsics.m123810e(bool, bool2) && Intrinsics.m123810e(dialogStateMap.get("SEAT_CLOSE_COMPLETE_DIALOG"), bool2)) {
                C78730g c78730g = (C78730g) viewModel;
                if (c78730g.m247322N3().getValue().booleanValue()) {
                    c78730g.m247335U3();
                }
            }
        }
    }

    /* renamed from: n */
    public static final void m247232n(final Modifier modifier, @NotNull C2749h3 snackBarHostState, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-496675020);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2749h3 = snackBarHostState;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-496675020, i16, -1, "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatSelectionToast (SeatAncillarySelection.kt:470)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            c2749h3 = snackBarHostState;
            C18467w0.m46480b(null, c2749h3, EnumC68193r.f272842d, interfaceC3048aMo12172C, (i16 & 112) | 384, 1);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78723d1.m247233o(modifier, c2749h3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m247233o(Modifier modifier, C2749h3 c2749h3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247232n(modifier, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m247234p(@NotNull final InterfaceC78750m1 seatMapViewModel, @NotNull final C2749h3 snackBarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(seatMapViewModel, "seatMapViewModel");
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2135806791);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(seatMapViewModel) : interfaceC3048aMo12172C.mo12203Q(seatMapViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2135806791, i16, -1, "com.eg.shareduicomponents.flights.ancillary.seats.InitializeSnackBarHostState (SeatAncillarySelection.kt:481)");
            }
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(seatMapViewModel.mo247316H0(), "", null, null, null, interfaceC3048aMo12172C, 48, 14);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            m247235q(interfaceC53426d3M242494b);
            interfaceC3048aMo12172C.mo12271u(-1155727167);
            if (m247235q(interfaceC53426d3M242494b).length() > 0) {
                interfaceC3048aMo12172C.mo12271u(115413436);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242494b) | ((i16 & 112) == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new a(snackBarHostState, interfaceC53426d3M242494b, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C84086k.m264625d(coroutineScope, null, null, (Function2) objMo12199O2, 3, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            seatMapViewModel.mo247330S1();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78723d1.m247236r(seatMapViewModel, snackBarHostState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final String m247235q(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: r */
    public static final Unit m247236r(InterfaceC78750m1 interfaceC78750m1, C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247234p(interfaceC78750m1, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m247237s(@NotNull final Modifier modifier, @NotNull final C2770l bottomSheetScaffoldState, final SelectedSeatState selectedSeatState, @NotNull final InterfaceC78750m1 viewModel, final AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, @NotNull final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(bottomSheetScaffoldState, "bottomSheetScaffoldState");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-266743034);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bottomSheetScaffoldState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(selectedSeatState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFlightsSeatCellDetailsLoading) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-266743034, i16, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsBottomSheet (SeatAncillarySelection.kt:504)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            if (selectedSeatState == null || onFlightsSeatCellDetailsLoading == null) {
                interfaceC3048aMo12172C.mo12271u(-1513746085);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1513796646);
                fM48461s5 = C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            float f14 = fM48461s5;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            int i18 = i16 << 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2765k.m10926b(C76975c.m241308e(387913749, true, new b(selectedSeatState, viewModel, onFlightsSeatCellDetailsLoading, bottomSheetScaffoldState, coroutineScope), interfaceC3048aMo12172C, 54), modifier, bottomSheetScaffoldState, null, null, null, 0, false, C2329e.m8722f(c18518c.m48294X3(interfaceC3048aMo12172C, i17), c18518c.m48294X3(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 12, null), 0.0f, 0L, 0L, f14, 0L, 0L, content, interfaceC3048a2, (i18 & 112) | 6 | (i18 & 896), i16 & 458752, 28408);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78723d1.m247238t(modifier, bottomSheetScaffoldState, selectedSeatState, viewModel, onFlightsSeatCellDetailsLoading, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m247238t(Modifier modifier, C2770l c2770l, SelectedSeatState selectedSeatState, InterfaceC78750m1 interfaceC78750m1, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247237s(modifier, c2770l, selectedSeatState, interfaceC78750m1, onFlightsSeatCellDetailsLoading, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0200  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247239u(final int r24, @org.jetbrains.annotations.NotNull final p786yr.AndroidSeatMapDetailsLoadedQuery.Content r25, w22.InterfaceC78750m1 r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78723d1.m247239u(int, yr.b$b, w22.m1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m247240v(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m247241w(InterfaceC78750m1 interfaceC78750m1, int i14) {
        interfaceC78750m1.mo247318J1(i14);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m247242x(int i14, AndroidSeatMapDetailsLoadedQuery.Content content, InterfaceC78750m1 interfaceC78750m1, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m247239u(i14, content, interfaceC78750m1, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m247243y(@NotNull final AncillarySeatSelectionDataModel loadingData, @NotNull final AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded seatAncillary, final InterfaceC0087n<SeatFooterOnSelectionQuery.Data> interfaceC0087n, @NotNull final InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> bookingViewModel, @NotNull final InterfaceC78750m1 seatMapViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC78750m1 interfaceC78750m1;
        AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        Intrinsics.checkNotNullParameter(seatAncillary, "seatAncillary");
        Intrinsics.checkNotNullParameter(bookingViewModel, "bookingViewModel");
        Intrinsics.checkNotNullParameter(seatMapViewModel, "seatMapViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1712681956);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loadingData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(seatAncillary) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC0087n) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bookingViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(seatMapViewModel) : interfaceC3048aMo12172C.mo12203Q(seatMapViewModel) ? 16384 : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1712681956, i16, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatSelectionLoaded (SeatAncillarySelection.kt:89)");
            }
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-721886978);
            boolean zMo12203Q = ((57344 & i16) == 16384 || ((i16 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(seatMapViewModel))) | interfaceC3048aMo12172C.mo12203Q(seatAncillary) | interfaceC3048aMo12172C.mo12203Q(loadingData) | interfaceC3048aMo12172C.mo12203Q(interfaceC0087n) | interfaceC3048aMo12172C.mo12203Q(bookingViewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                c cVar = new c(seatMapViewModel, seatAncillary, loadingData, interfaceC0087n, bookingViewModel, null);
                interfaceC78750m1 = seatMapViewModel;
                onFlightsSeatAncillaryDetailsLoaded = seatAncillary;
                interfaceC3048aMo12172C.mo12187I(cVar);
                objMo12199O = cVar;
            } else {
                onFlightsSeatAncillaryDetailsLoaded = seatAncillary;
                interfaceC78750m1 = seatMapViewModel;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-721864502);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(interfaceC78750m1.mo247331S2(), 0, null, null, null, interfaceC3048aMo12172C, 48, 14);
            InterfaceC53426d3 interfaceC53426d3M242494b2 = C77246a.m242494b(interfaceC78750m1.mo247341Z0(), Boolean.FALSE, null, null, null, interfaceC3048aMo12172C, 48, 14);
            interfaceC3048aMo12172C.mo12271u(-721854647);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-721852825);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C24080m0.f85030a.m70969b();
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            FlightsDialogFragment flightsDialogFragmentM272086j = C86674o0.m272086j(onFlightsSeatAncillaryDetailsLoaded.getFlightsAncillaryDialog());
            interfaceC3048aMo12172C.mo12271u(-721846936);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            m247234p(interfaceC78750m1, c2749h3, interfaceC3048aMo12172C, ((i16 >> 12) & 14) | 48);
            SeatLegendBottomSheetModel seatLegendBottomSheetModelM266732d = C84728h.m266732d(onFlightsSeatAncillaryDetailsLoaded, m247197D(interfaceC53426d3M242494b));
            boolean zM247195B = m247195B(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-721838655);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: w22.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78723d1.m247244z(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            Function1 function1 = (Function1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC78750m1 interfaceC78750m12 = interfaceC78750m1;
            C84727g.m266718f(zM247195B, seatLegendBottomSheetModelM266732d, function1, C76975c.m241308e(1203462321, true, new d(seatAncillary, interfaceC78750m12, flightsDialogFragmentM272086j, loadingData, c2749h3, interfaceC53449i12, snapshotStateMap, interfaceC53426d3M242494b, interfaceC53426d3M242494b2, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3456);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m247218Y(snapshotStateMap, interfaceC78750m12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78723d1.m247194A(loadingData, seatAncillary, interfaceC0087n, bookingViewModel, seatMapViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m247244z(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m247196C(interfaceC53449i1, z14);
        return Unit.f159932a;
    }
}
