package f42;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2765k;
import androidx.compose.material.C2770l;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2775m;
import androidx.compose.material.EnumC2780n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsSeatCellFragment;
import c42.AbstractC7502b;
import c42.AbstractC7505e;
import c42.C7503c;
import c42.SeatSelectionFooter;
import c42.SeatSelectionToastData;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import d42.C21259g;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.C24071j0;
import e52.C24080m0;
import e52.FlightsActionHandlerOnActionData;
import f42.AbstractC26344c;
import f42.C26385x;
import h42.ErrorButtonData;
import h42.FlightsInfoSiteErrorModel;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightsAncillaryCriteriaInput;
import md0.i91;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import mp.FlightsClickStreamAnalyticsFragment;
import mp.FlightsPillFragment;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightClickActionFragment;
import p396l2.C42759h;
import p415lq.FlightsDialogFragment;
import p42.C59471b;
import p516pp.FlightsSeatAncillaryDetailsLoadedQuery;
import p582rp.FlightsSeatSelectionFooterFragment;
import p582rp.FlightsTravelerTabsFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p760y0.SnapshotStateMap;
import r22.C63598i;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68193r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vd3.AbstractC77708g;
import vd3.C77709h;
import vd3.EGDSTabsText;
import w22.C78723d1;
import w22.C78737i0;
import x42.AbstractC81561a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import y22.C84727g;
import y22.C84734n;
import y22.LegendFloatingButton;
import y22.SeatLegendBottomSheetModel;
import z22.C86656f0;

/* compiled from: SeatDetailsSuccess.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aM\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0004\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a_\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b#\u0010$\u001a+\u0010'\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00180%H\u0003¢\u0006\u0004\b'\u0010(\u001aE\u0010.\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\u0010)\u001a\u0004\u0018\u00010\u001a2\u0006\u0010+\u001a\u00020*2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b.\u0010/\u001aC\u00104\u001a\u00020\n2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00132\u0006\u00102\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b4\u00105\u001aW\u0010;\u001a\u00020\n2\u0006\u00107\u001a\u0002062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u0011082\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b;\u0010<\u001aS\u0010C\u001a\u00020\n2\u0006\u0010>\u001a\u00020=2\b\u0010?\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020!2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\u001d2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\n0\u001d2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0\u001dH\u0003¢\u0006\u0004\bC\u0010D\u001a5\u0010H\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\b\u0010F\u001a\u0004\u0018\u00010E2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\bH\u0010I¨\u0006O²\u0006\u000e\u0010J\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u001c\u0010N\u001a\u0012\u0012\u0004\u0012\u00020L\u0012\u0006\u0012\u0004\u0018\u00010M\u0018\u00010K8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "journeyContinuationId", "selectedOfferToken", "Lc42/e;", "seatDetailsResult", "tripType", "Lf42/g0;", "viewModel", "Lkotlin/Function1;", "Lx42/a;", "", "viewState", "W", "(Ljava/lang/String;Ljava/lang/String;Lc42/e;Ljava/lang/String;Lf42/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lc42/e$b;", "O", "(Lc42/e$b;Lf42/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "selectedRouteIndex", "", "Lf42/u0;", "seatSelectionDetails", "H", "(Lf42/g0;ILjava/util/List;Lc42/e$b;Landroidx/compose/runtime/a;I)V", "", "animationChangeRequired", "Lf42/v0;", "currentSelectedSeat", "selectedTravelerIndex", "Lkotlin/Function0;", "legendButtonClick", "F", "(Lc42/e$b;ILf42/g0;Ljava/util/List;ZLf42/v0;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "u", "(Landroidx/compose/ui/Modifier;Lf42/g0;Landroidx/compose/runtime/a;II)V", "Ly0/x;", "dialogState", "B", "(Lf42/g0;Ly0/x;Landroidx/compose/runtime/a;I)V", "currentSeatSelected", "Landroidx/compose/material/l;", "bottomSheetScaffoldState", "Landroidx/compose/foundation/layout/f1;", "content", "D", "(Lf42/g0;Landroidx/compose/ui/Modifier;Lf42/v0;Landroidx/compose/material/l;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lmp/y5;", "journeyPillsFragments", "selectedPillIndex", "pillsSelection", "L", "(Ljava/util/List;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lrp/j0;", "flightsTravelerTabsFragment", "Ln0/i1;", "travelerIndex", "tabsSelection", "Z", "(Lrp/j0;Ljava/util/List;Ln0/i1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lc42/h;", "flightsSeatSelectionFooterFragment", "selectedSeatCell", "seatDetailsClick", "seatSelectionClick", "seatUnSelectionClick", "U", "(Lc42/h;Lf42/v0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ly22/r;", "data", "otherContent", "z", "(Landroidx/compose/material/l;Ly22/r;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "shouldShowFooter", "Lkotlin/Pair;", "", "Lc42/i;", "toastUpdates", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f42.x */
/* loaded from: classes19.dex */
public final class C26385x {

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$FlightsSeatSelectionWithAccessibilityToast$2$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {504}, m123677m = "invokeSuspend")
    /* renamed from: f42.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f96021d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f96022e;

        /* renamed from: f */
        public final /* synthetic */ SeatSelectionToastData f96023f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2749h3 c2749h3, SeatSelectionToastData seatSelectionToastData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f96022e = c2749h3;
            this.f96023f = seatSelectionToastData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f96022e, this.f96023f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f96021d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f96022e;
                String toastMessage = this.f96023f.getToastMessage();
                this.f96021d = 1;
                if (C2749h3.m10859e(c2749h3, toastMessage, null, null, this, 6, null) == objM68194g) {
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

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f42.x$b */
    public static final class b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SeatLegendBottomSheetModel f96024d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f96025e;

        /* renamed from: f */
        public final /* synthetic */ C2770l f96026f;

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$LegendFooter$1$1$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {782}, m123677m = "invokeSuspend")
        /* renamed from: f42.x$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f96027d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f96028e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2770l c2770l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f96028e = c2770l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f96028e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f96027d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C86656f0 c86656f0 = C86656f0.f357631a;
                    C2770l c2770l = this.f96028e;
                    this.f96027d = 1;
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

        public b(SeatLegendBottomSheetModel seatLegendBottomSheetModel, InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
            this.f96024d = seatLegendBottomSheetModel;
            this.f96025e = interfaceC84103o0;
            this.f96026f = c2770l;
        }

        /* renamed from: h */
        public static final Unit m78450h(InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2770l, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m78451g(InterfaceC2039q BottomSheetScaffold, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BottomSheetScaffold, "$this$BottomSheetScaffold");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1397042806, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.LegendFooter.<anonymous> (SeatDetailsSuccess.kt:772)");
            }
            SeatLegendBottomSheetModel seatLegendBottomSheetModel = this.f96024d;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12271u(2020069360);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f96025e) | interfaceC3048a.mo12268t(this.f96026f);
            final InterfaceC84103o0 interfaceC84103o0 = this.f96025e;
            final C2770l c2770l = this.f96026f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: f42.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C26385x.b.m78450h(interfaceC84103o0, c2770l);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C84734n.m266742j(seatLegendBottomSheetModel, modifierM7350m, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m78451g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$c */
    public static final class c implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC26344c> f96029d;

        /* renamed from: e */
        public final /* synthetic */ SelectedSeatState f96030e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC26353g0 f96031f;

        /* renamed from: g */
        public final /* synthetic */ C2770l f96032g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f96033h;

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: f42.x$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<AbstractC26344c> f96034d;

            /* renamed from: e */
            public final /* synthetic */ SelectedSeatState f96035e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC26353g0 f96036f;

            /* renamed from: g */
            public final /* synthetic */ C2770l f96037g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC84103o0 f96038h;

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatCellDetailsBottomSheet$1$1$1$1$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {572}, m123677m = "invokeSuspend")
            /* renamed from: f42.x$c$a$a, reason: collision with other inner class name */
            public static final class C89677a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f96039d;

                /* renamed from: e */
                public final /* synthetic */ C2770l f96040e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89677a(C2770l c2770l, Continuation<? super C89677a> continuation) {
                    super(2, continuation);
                    this.f96040e = c2770l;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89677a(this.f96040e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f96039d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C86656f0 c86656f0 = C86656f0.f357631a;
                        C2770l c2770l = this.f96040e;
                        this.f96039d = 1;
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
                    return ((C89677a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53426d3<? extends AbstractC26344c> interfaceC53426d3, SelectedSeatState selectedSeatState, AbstractC26353g0 abstractC26353g0, C2770l c2770l, InterfaceC84103o0 interfaceC84103o0) {
                this.f96034d = interfaceC53426d3;
                this.f96035e = selectedSeatState;
                this.f96036f = abstractC26353g0;
                this.f96037g = c2770l;
                this.f96038h = interfaceC84103o0;
            }

            /* renamed from: h */
            public static final Unit m78454h(InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C89677a(c2770l, null), 3, null);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m78455g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(350492581, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatCellDetailsBottomSheet.<anonymous>.<anonymous> (SeatDetailsSuccess.kt:549)");
                }
                AbstractC26344c value = this.f96034d.getValue();
                if (value instanceof AbstractC26344c.b) {
                    interfaceC3048a.mo12271u(1675538248);
                    C59471b.m186010b(null, interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12262r();
                } else if (value instanceof AbstractC26344c.Success) {
                    interfaceC3048a.mo12271u(1675714855);
                    AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = ((AbstractC26344c.Success) value).getSeatCellDetailsLoading().getFlightsAncillary().getSeatCellDetails();
                    AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading = seatCellDetails != null ? seatCellDetails.getOnFlightsSeatCellDetailsLoading() : null;
                    if (onFlightsSeatCellDetailsLoading != null) {
                        SelectedSeatState selectedSeatState = this.f96035e;
                        AbstractC26353g0 abstractC26353g0 = this.f96036f;
                        final C2770l c2770l = this.f96037g;
                        final InterfaceC84103o0 interfaceC84103o0 = this.f96038h;
                        interfaceC3048a.mo12271u(1300987114);
                        if (selectedSeatState != null) {
                            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputMo78303p3 = abstractC26353g0.mo78303p3();
                            boolean zM11004f = c2770l.getBottomSheetState().m11004f();
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            AbstractC46506w0.Present presentM146518b = companion.m146518b(i91.f192828g);
                            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(abstractC26353g0.getCom.expedia.flights.shared.FlightsConstants.SHOPPING_CONTEXT java.lang.String());
                            interfaceC3048a.mo12271u(-48747665);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(c2770l);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: f42.z
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C26385x.c.a.m78454h(interfaceC84103o0, c2770l);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C78737i0.m247365b(null, flightsAncillaryCriteriaInputMo78303p3, presentM146518b, abstractC46506w0M146519c, null, null, null, false, null, null, null, zM11004f, onFlightsSeatCellDetailsLoading, true, (Function0) objMo12199O, interfaceC3048a, 0, 3072, 2033);
                        }
                        interfaceC3048a.mo12262r();
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                } else {
                    if (!(value instanceof AbstractC26344c.Error)) {
                        interfaceC3048a.mo12271u(1300974104);
                        interfaceC3048a.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a.mo12271u(1677080498);
                    interfaceC3048a.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m78455g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends AbstractC26344c> interfaceC53426d3, SelectedSeatState selectedSeatState, AbstractC26353g0 abstractC26353g0, C2770l c2770l, InterfaceC84103o0 interfaceC84103o0) {
            this.f96029d = interfaceC53426d3;
            this.f96030e = selectedSeatState;
            this.f96031f = abstractC26353g0;
            this.f96032g = c2770l;
            this.f96033h = interfaceC84103o0;
        }

        /* renamed from: a */
        public final void m78452a(InterfaceC2039q BottomSheetScaffold, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BottomSheetScaffold, "$this$BottomSheetScaffold");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(102583137, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatCellDetailsBottomSheet.<anonymous> (SeatDetailsSuccess.kt:548)");
            }
            C2774l3.m10993a(null, null, 0L, 0L, null, 0.0f, C76975c.m241308e(350492581, true, new a(this.f96029d, this.f96030e, this.f96031f, this.f96032g, this.f96033h), interfaceC3048a, 54), interfaceC3048a, 1572864, 63);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m78452a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f96041d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3673l0 c3673l0) {
            super(1);
            this.f96041d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f96041d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f42.x$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f96042d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f96043e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f96044f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC26353g0 f96045g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7505e.SeatDetailsModel f96046h;

        /* renamed from: i */
        public final /* synthetic */ int f96047i;

        /* renamed from: j */
        public final /* synthetic */ SelectedSeatState f96048j;

        /* renamed from: k */
        public final /* synthetic */ List f96049k;

        /* renamed from: l */
        public final /* synthetic */ boolean f96050l;

        /* renamed from: m */
        public final /* synthetic */ int f96051m;

        /* renamed from: n */
        public final /* synthetic */ Function0 f96052n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AbstractC26353g0 abstractC26353g0, AbstractC7505e.SeatDetailsModel seatDetailsModel, int i15, SelectedSeatState selectedSeatState, List list, boolean z14, int i16, Function0 function02) {
            super(2);
            this.f96043e = constraintLayoutScope;
            this.f96044f = function0;
            this.f96045g = abstractC26353g0;
            this.f96046h = seatDetailsModel;
            this.f96047i = i15;
            this.f96048j = selectedSeatState;
            this.f96049k = list;
            this.f96050l = z14;
            this.f96051m = i16;
            this.f96052n = function02;
            this.f96042d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C3662g c3662g;
            Modifier modifier;
            ConstraintLayoutScope constraintLayoutScope;
            Modifier.Companion companion;
            LegendFloatingButton legendButton;
            FlightsSeatCellFragment selectedSeatInfo;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f96043e.getHelpersHashCode();
            this.f96043e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope2 = this.f96043e;
            interfaceC3048a.mo12271u(-1834975722);
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope2.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i15);
            View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            String tripType = this.f96045g.getTripType();
            interfaceC3048a.mo12271u(-1860302582);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f96046h) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12268t(this.f96045g);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                c3662g = c3662gM15585c;
                objMo12199O = new f(this.f96046h, tracking, this.f96045g, null);
                interfaceC3048a.mo12187I(objMo12199O);
            } else {
                c3662g = c3662gM15585c;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(tripType, (Function2) objMo12199O, interfaceC3048a, 0);
            List<AbstractC7502b> listM31431g = this.f96046h.m31431g();
            int i16 = this.f96047i;
            SelectedSeatState selectedSeatState = this.f96048j;
            String id4 = (selectedSeatState == null || (selectedSeatInfo = selectedSeatState.getSelectedSeatInfo()) == null) ? null : selectedSeatInfo.getId();
            if (id4 == null) {
                id4 = "";
            }
            List list = this.f96049k;
            boolean z14 = this.f96050l;
            List<String> listM31432h = this.f96046h.m31432h();
            String tripType2 = this.f96045g.getTripType();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1860280410);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = g.f96057d;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope2.m15580o(companion2, c3662gM15583a, (Function1) objMo12199O2);
            interfaceC3048a.mo12271u(-1860270138);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f96045g);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new h(this.f96045g);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1860265461);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f96045g) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(view) | interfaceC3048a.mo12283y(this.f96051m);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion3.m12453a()) {
                modifier = modifierM15580o;
                objMo12199O4 = new i(tracking, this.f96045g, view, this.f96051m);
                interfaceC3048a.mo12187I(objMo12199O4);
            } else {
                modifier = modifierM15580o;
            }
            interfaceC3048a.mo12262r();
            C3662g c3662g2 = c3662g;
            C26373q0.m78368i(listM31431g, i16, id4, list, z14, listM31432h, tripType2, modifier, function0, (Function1) objMo12199O4, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(-1860245400);
            if (!this.f96045g.mo78291B3() || (legendButton = this.f96046h.getLegendButton()) == null) {
                constraintLayoutScope = constraintLayoutScope2;
                companion = companion2;
            } else {
                interfaceC3048a.mo12271u(1297567123);
                boolean zMo12277w = interfaceC3048a.mo12277w(fM48120B5);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12277w || objMo12199O5 == companion3.m12453a()) {
                    objMo12199O5 = new j(fM48120B5);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                constraintLayoutScope = constraintLayoutScope2;
                companion = companion2;
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O5);
                interfaceC3048a.mo12271u(1297573534);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f96052n);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O6 == companion3.m12453a()) {
                    objMo12199O6 = new k(this.f96052n);
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                C84727g.m266721i(legendButton, modifierM15580o2, (Function0) objMo12199O6, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7563G(companion, InterfaceC3070c.INSTANCE.m12799b(), false, 2, null), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 10, null);
            interfaceC3048a.mo12271u(-1860218972);
            boolean zMo12277w2 = interfaceC3048a.mo12277w(fM48120B5);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (zMo12277w2 || objMo12199O7 == companion3.m12453a()) {
                objMo12199O7 = new l(fM48120B5);
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            C26385x.m78443u(constraintLayoutScope.m15580o(modifierM7352o, c3662g2, (Function1) objMo12199O7), this.f96045g, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
            if (this.f96043e.getHelpersHashCode() != helpersHashCode) {
                this.f96044f.invoke();
            }
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsBodyView$1$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: f42.x$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f96053d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7505e.SeatDetailsModel f96054e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f96055f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC26353g0 f96056g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC7505e.SeatDetailsModel seatDetailsModel, InterfaceC74590v interfaceC74590v, AbstractC26353g0 abstractC26353g0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f96054e = seatDetailsModel;
            this.f96055f = interfaceC74590v;
            this.f96056g = abstractC26353g0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f96054e, this.f96055f, this.f96056g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f96053d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsSeatAncillaryDetailsLoadedQuery.EgcsDisplayAnalytic> listM31425a = this.f96054e.m31425a();
            if (listM31425a != null) {
                InterfaceC74590v interfaceC74590v = this.f96055f;
                AbstractC26353g0 abstractC26353g0 = this.f96056g;
                Iterator<T> it = listM31425a.iterator();
                while (it.hasNext()) {
                    C21259g.m62427o((FlightsSeatAncillaryDetailsLoadedQuery.EgcsDisplayAnalytic) it.next(), interfaceC74590v, abstractC26353g0.getTripType());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final g f96057d = new g();

        /* renamed from: a */
        public final void m78456a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15655v(companion.m15785a());
            constrainAs.m15652s(companion.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m78456a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$h */
    public static final class h implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC26353g0 f96058d;

        public h(AbstractC26353g0 abstractC26353g0) {
            this.f96058d = abstractC26353g0;
        }

        /* renamed from: a */
        public final void m78457a() {
            AbstractC26353g0 abstractC26353g0 = this.f96058d;
            abstractC26353g0.mo78297H3(abstractC26353g0.mo78295F3() + 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m78457a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$i */
    public static final class i implements Function1<FlightsSeatCellFragment, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f96059d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC26353g0 f96060e;

        /* renamed from: f */
        public final /* synthetic */ View f96061f;

        /* renamed from: g */
        public final /* synthetic */ int f96062g;

        public i(InterfaceC74590v interfaceC74590v, AbstractC26353g0 abstractC26353g0, View view, int i14) {
            this.f96059d = interfaceC74590v;
            this.f96060e = abstractC26353g0;
            this.f96061f = view;
            this.f96062g = i14;
        }

        /* renamed from: a */
        public final void m78458a(FlightsSeatCellFragment seatCellFragment) {
            List<FlightsSeatCellFragment.EgcsOnClickAnalytic> listM24457c;
            Intrinsics.checkNotNullParameter(seatCellFragment, "seatCellFragment");
            FlightsSeatCellFragment.Action action = seatCellFragment.getAction();
            if (action != null && (listM24457c = action.m24457c()) != null) {
                C21259g.m62414b(listM24457c, this.f96059d, this.f96060e.getTripType());
            }
            View view = this.f96061f;
            String id4 = seatCellFragment.getId();
            if (id4 == null) {
                id4 = "";
            }
            String[] strArr = {id4, String.valueOf(this.f96062g)};
            FlightsSeatCellFragment.SelectedSeatAccessibility selectedSeatAccessibility = seatCellFragment.getSelectedSeatAccessibility();
            view.announceForAccessibility(C26340a.m78273b(strArr, selectedSeatAccessibility != null ? selectedSeatAccessibility.getEGDSLocalizedTextFragment() : null));
            this.f96060e.mo78296G3(seatCellFragment);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlightsSeatCellFragment flightsSeatCellFragment) {
            m78458a(flightsSeatCellFragment);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$j */
    public static final class j implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f96063d;

        public j(float f14) {
            this.f96063d = f14;
        }

        /* renamed from: a */
        public final void m78459a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), this.f96063d, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m78459a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$k */
    public static final class k implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f96064d;

        public k(Function0<Unit> function0) {
            this.f96064d = function0;
        }

        /* renamed from: a */
        public final void m78460a() {
            this.f96064d.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m78460a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.x$l */
    public static final class l implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f96065d;

        public l(float f14) {
            this.f96065d = f14;
        }

        /* renamed from: a */
        public final void m78461a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), this.f96065d, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m78461a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsLoaded$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {182}, m123677m = "invokeSuspend")
    /* renamed from: f42.x$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f96066d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f96067e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f96068f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f96067e = interfaceC53426d3;
            this.f96068f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f96067e, this.f96068f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f96066d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (!this.f96067e.getValue().booleanValue()) {
                    C26385x.m78405Q(this.f96068f, false);
                    return Unit.f159932a;
                }
                this.f96066d = 1;
                if (C84143y0.m264760b(50L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C26385x.m78405Q(this.f96068f, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f42.x$n */
    public static final class n implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<SelectedSeatState> f96069d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC26353g0 f96070e;

        /* renamed from: f */
        public final /* synthetic */ C2770l f96071f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<FlightsSeatCellFragment> f96072g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f96073h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Integer> f96074i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<List<SeatSelectionDetails>> f96075j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC7505e.SeatDetailsModel f96076k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f96077l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53426d3<Integer> f96078m;

        /* renamed from: n */
        public final /* synthetic */ Function1<AbstractC81561a, Unit> f96079n;

        /* renamed from: o */
        public final /* synthetic */ C2770l f96080o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC74590v f96081p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f96082q;

        /* renamed from: r */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f96083r;

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.x$n$a */
        public static final class a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f96084d;

            public a(C3662g c3662g) {
                this.f96084d = c3662g;
            }

            /* renamed from: a */
            public final void m78463a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f96084d.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m78463a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: f42.x$n$b */
        public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2770l f96085d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f96086e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC26353g0 f96087f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<Integer> f96088g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<List<SeatSelectionDetails>> f96089h;

            /* renamed from: i */
            public final /* synthetic */ AbstractC7505e.SeatDetailsModel f96090i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f96091j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53426d3<SelectedSeatState> f96092k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC53426d3<Integer> f96093l;

            /* renamed from: m */
            public final /* synthetic */ Function1<AbstractC81561a, Unit> f96094m;

            /* renamed from: n */
            public final /* synthetic */ C2770l f96095n;

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: f42.x$n$b$a */
            public static final class a implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC84103o0 f96096d;

                /* renamed from: e */
                public final /* synthetic */ C2770l f96097e;

                /* compiled from: SeatDetailsSuccess.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsLoaded$2$1$1$2$1$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {230}, m123677m = "invokeSuspend")
                /* renamed from: f42.x$n$b$a$a, reason: collision with other inner class name */
                public static final class C89678a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f96098d;

                    /* renamed from: e */
                    public final /* synthetic */ C2770l f96099e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89678a(C2770l c2770l, Continuation<? super C89678a> continuation) {
                        super(2, continuation);
                        this.f96099e = c2770l;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C89678a(this.f96099e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f96098d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            C86656f0 c86656f0 = C86656f0.f357631a;
                            C2770l c2770l = this.f96099e;
                            this.f96098d = 1;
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
                        return ((C89678a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                public a(InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
                    this.f96096d = interfaceC84103o0;
                    this.f96097e = c2770l;
                }

                /* renamed from: a */
                public final void m78465a() {
                    C84086k.m264625d(this.f96096d, null, null, new C89678a(this.f96097e, null), 3, null);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    m78465a();
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: f42.x$n$b$b, reason: collision with other inner class name */
            public static final class C89679b implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC2006f1 f96100d;

                /* renamed from: e */
                public final /* synthetic */ AbstractC26353g0 f96101e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC53426d3<Integer> f96102f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53426d3<List<SeatSelectionDetails>> f96103g;

                /* renamed from: h */
                public final /* synthetic */ AbstractC7505e.SeatDetailsModel f96104h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC53426d3<Boolean> f96105i;

                /* renamed from: j */
                public final /* synthetic */ InterfaceC53426d3<SelectedSeatState> f96106j;

                /* renamed from: k */
                public final /* synthetic */ InterfaceC53426d3<Integer> f96107k;

                /* renamed from: l */
                public final /* synthetic */ InterfaceC84103o0 f96108l;

                /* renamed from: m */
                public final /* synthetic */ Function1<AbstractC81561a, Unit> f96109m;

                /* renamed from: n */
                public final /* synthetic */ C2770l f96110n;

                /* compiled from: SeatDetailsSuccess.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: f42.x$n$b$b$a */
                public static final class a implements Function0<Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC84103o0 f96111d;

                    /* renamed from: e */
                    public final /* synthetic */ Function1<AbstractC81561a, Unit> f96112e;

                    /* renamed from: f */
                    public final /* synthetic */ C2770l f96113f;

                    /* compiled from: SeatDetailsSuccess.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsLoaded$2$1$1$2$2$1$1$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {SuggestionResultType.REGION}, m123677m = "invokeSuspend")
                    /* renamed from: f42.x$n$b$b$a$a, reason: collision with other inner class name */
                    public static final class C89680a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                        /* renamed from: d */
                        public int f96114d;

                        /* renamed from: e */
                        public final /* synthetic */ Function1<AbstractC81561a, Unit> f96115e;

                        /* renamed from: f */
                        public final /* synthetic */ C2770l f96116f;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C89680a(Function1<? super AbstractC81561a, Unit> function1, C2770l c2770l, Continuation<? super C89680a> continuation) {
                            super(2, continuation);
                            this.f96115e = function1;
                            this.f96116f = c2770l;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C89680a(this.f96115e, this.f96116f, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objM68194g = C23268a.m68194g();
                            int i14 = this.f96114d;
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                this.f96115e.invoke(new AbstractC81561a.TogglePriceSummaryVisibility(false));
                                C86656f0 c86656f0 = C86656f0.f357631a;
                                C2770l c2770l = this.f96116f;
                                this.f96114d = 1;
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
                            return ((C89680a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public a(InterfaceC84103o0 interfaceC84103o0, Function1<? super AbstractC81561a, Unit> function1, C2770l c2770l) {
                        this.f96111d = interfaceC84103o0;
                        this.f96112e = function1;
                        this.f96113f = c2770l;
                    }

                    /* renamed from: a */
                    public final void m78467a() {
                        C84086k.m264625d(this.f96111d, null, null, new C89680a(this.f96112e, this.f96113f, null), 3, null);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        m78467a();
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public C89679b(InterfaceC2006f1 interfaceC2006f1, AbstractC26353g0 abstractC26353g0, InterfaceC53426d3<Integer> interfaceC53426d3, InterfaceC53426d3<? extends List<SeatSelectionDetails>> interfaceC53426d32, AbstractC7505e.SeatDetailsModel seatDetailsModel, InterfaceC53426d3<Boolean> interfaceC53426d33, InterfaceC53426d3<SelectedSeatState> interfaceC53426d34, InterfaceC53426d3<Integer> interfaceC53426d35, InterfaceC84103o0 interfaceC84103o0, Function1<? super AbstractC81561a, Unit> function1, C2770l c2770l) {
                    this.f96100d = interfaceC2006f1;
                    this.f96101e = abstractC26353g0;
                    this.f96102f = interfaceC53426d3;
                    this.f96103g = interfaceC53426d32;
                    this.f96104h = seatDetailsModel;
                    this.f96105i = interfaceC53426d33;
                    this.f96106j = interfaceC53426d34;
                    this.f96107k = interfaceC53426d35;
                    this.f96108l = interfaceC84103o0;
                    this.f96109m = function1;
                    this.f96110n = c2770l;
                }

                /* renamed from: a */
                public final void m78466a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-4442687, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsLoaded.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SeatDetailsSuccess.kt:232)");
                    }
                    Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), this.f96100d);
                    AbstractC26353g0 abstractC26353g0 = this.f96101e;
                    InterfaceC53426d3<Integer> interfaceC53426d3 = this.f96102f;
                    InterfaceC53426d3<List<SeatSelectionDetails>> interfaceC53426d32 = this.f96103g;
                    AbstractC7505e.SeatDetailsModel seatDetailsModel = this.f96104h;
                    InterfaceC53426d3<Boolean> interfaceC53426d33 = this.f96105i;
                    InterfaceC53426d3<SelectedSeatState> interfaceC53426d34 = this.f96106j;
                    InterfaceC53426d3<Integer> interfaceC53426d35 = this.f96107k;
                    InterfaceC84103o0 interfaceC84103o0 = this.f96108l;
                    Function1<AbstractC81561a, Unit> function1 = this.f96109m;
                    C2770l c2770l = this.f96110n;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
                    C26385x.m78396H(abstractC26353g0, interfaceC53426d3.getValue().intValue(), interfaceC53426d32.getValue(), seatDetailsModel, interfaceC3048a, 0);
                    int iIntValue = interfaceC53426d3.getValue().intValue();
                    boolean zBooleanValue = interfaceC53426d33.getValue().booleanValue();
                    SelectedSeatState value = interfaceC53426d34.getValue();
                    List<SeatSelectionDetails> value2 = interfaceC53426d32.getValue();
                    int iIntValue2 = interfaceC53426d35.getValue().intValue();
                    interfaceC3048a.mo12271u(197275321);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(c2770l);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new a(interfaceC84103o0, function1, c2770l);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C26385x.m78394F(seatDetailsModel, iIntValue, abstractC26353g0, value2, zBooleanValue, value, iIntValue2, (Function0) objMo12199O, interfaceC3048a, 0, 0);
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m78466a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(C2770l c2770l, InterfaceC84103o0 interfaceC84103o0, AbstractC26353g0 abstractC26353g0, InterfaceC53426d3<Integer> interfaceC53426d3, InterfaceC53426d3<? extends List<SeatSelectionDetails>> interfaceC53426d32, AbstractC7505e.SeatDetailsModel seatDetailsModel, InterfaceC53426d3<Boolean> interfaceC53426d33, InterfaceC53426d3<SelectedSeatState> interfaceC53426d34, InterfaceC53426d3<Integer> interfaceC53426d35, Function1<? super AbstractC81561a, Unit> function1, C2770l c2770l2) {
                this.f96085d = c2770l;
                this.f96086e = interfaceC84103o0;
                this.f96087f = abstractC26353g0;
                this.f96088g = interfaceC53426d3;
                this.f96089h = interfaceC53426d32;
                this.f96090i = seatDetailsModel;
                this.f96091j = interfaceC53426d33;
                this.f96092k = interfaceC53426d34;
                this.f96093l = interfaceC53426d35;
                this.f96094m = function1;
                this.f96095n = c2770l2;
            }

            /* renamed from: a */
            public final void m78464a(InterfaceC2006f1 innerPadding, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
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
                    C3049b.m12472S(1019161789, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsLoaded.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SeatDetailsSuccess.kt:227)");
                }
                C2775m bottomSheetState = this.f96085d.getBottomSheetState();
                interfaceC3048a.mo12271u(-766976255);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f96086e) | interfaceC3048a.mo12268t(this.f96085d);
                InterfaceC84103o0 interfaceC84103o0 = this.f96086e;
                C2770l c2770l = this.f96085d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(interfaceC84103o0, c2770l);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C78723d1.m247204K(bottomSheetState, 0L, (Function0) objMo12199O, C76975c.m241308e(-4442687, true, new C89679b(innerPadding, this.f96087f, this.f96088g, this.f96089h, this.f96090i, this.f96091j, this.f96092k, this.f96093l, this.f96086e, this.f96094m, this.f96095n), interfaceC3048a, 54), interfaceC3048a, 3072, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m78464a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.x$n$c */
        public static final class c implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final c f96117d = new c();

            /* renamed from: a */
            public final void m78468a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m78468a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.x$n$d */
        public static final class d implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsSeatSelectionFooterFragment f96118d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f96119e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC26353g0 f96120f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f96121g;

            /* renamed from: h */
            public final /* synthetic */ C2770l f96122h;

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsLoaded$2$1$1$4$1$1$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {287}, m123677m = "invokeSuspend")
            /* renamed from: f42.x$n$d$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f96123d;

                /* renamed from: e */
                public final /* synthetic */ C2770l f96124e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2770l c2770l, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f96124e = c2770l;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f96124e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f96123d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C86656f0 c86656f0 = C86656f0.f357631a;
                        C2770l c2770l = this.f96124e;
                        this.f96123d = 1;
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

            public d(FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment, InterfaceC74590v interfaceC74590v, AbstractC26353g0 abstractC26353g0, InterfaceC84103o0 interfaceC84103o0, C2770l c2770l) {
                this.f96118d = flightsSeatSelectionFooterFragment;
                this.f96119e = interfaceC74590v;
                this.f96120f = abstractC26353g0;
                this.f96121g = interfaceC84103o0;
                this.f96122h = c2770l;
            }

            /* renamed from: a */
            public final void m78469a() {
                List<FlightClickActionFragment.EgcsAnalytic> listM67107c;
                FlightClickActionFragment flightClickActionFragment = this.f96118d.getSeatInfo().getSeatInfoFragment().getSeatDetailsTrigger().getFlightsExperienceActionButtonFragment().getClientAction().getFlightClickActionFragment();
                if (flightClickActionFragment != null && (listM67107c = flightClickActionFragment.m67107c()) != null) {
                    C21259g.m62418f(listM67107c, this.f96119e, this.f96120f.getTripType());
                }
                C84086k.m264625d(this.f96121g, null, null, new a(this.f96122h, null), 3, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m78469a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.x$n$e */
        public static final class e implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC26353g0 f96125d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f96126e;

            /* renamed from: f */
            public final /* synthetic */ FlightsSeatSelectionFooterFragment f96127f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f96128g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC81561a, Unit> f96129h;

            /* renamed from: i */
            public final /* synthetic */ C2770l f96130i;

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: f42.x$n$e$a */
            public static final class a implements Function1<AbstractC81561a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function1<AbstractC81561a, Unit> f96131d;

                /* JADX WARN: Multi-variable type inference failed */
                public a(Function1<? super AbstractC81561a, Unit> function1) {
                    this.f96131d = function1;
                }

                /* renamed from: a */
                public final void m78471a(AbstractC81561a viewStateChange) {
                    Intrinsics.checkNotNullParameter(viewStateChange, "viewStateChange");
                    this.f96131d.invoke(viewStateChange);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC81561a abstractC81561a) {
                    m78471a(abstractC81561a);
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsLoaded$2$1$1$4$1$2$1$2", m123675f = "SeatDetailsSuccess.kt", m123676l = {300}, m123677m = "invokeSuspend")
            /* renamed from: f42.x$n$e$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f96132d;

                /* renamed from: e */
                public final /* synthetic */ C2770l f96133e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C2770l c2770l, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f96133e = c2770l;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f96133e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f96132d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C86656f0 c86656f0 = C86656f0.f357631a;
                        C2770l c2770l = this.f96133e;
                        this.f96132d = 1;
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public e(AbstractC26353g0 abstractC26353g0, InterfaceC74590v interfaceC74590v, FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment, InterfaceC84103o0 interfaceC84103o0, Function1<? super AbstractC81561a, Unit> function1, C2770l c2770l) {
                this.f96125d = abstractC26353g0;
                this.f96126e = interfaceC74590v;
                this.f96127f = flightsSeatSelectionFooterFragment;
                this.f96128g = interfaceC84103o0;
                this.f96129h = function1;
                this.f96130i = c2770l;
            }

            /* renamed from: a */
            public final void m78470a() {
                FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;
                FlightsExperienceActionButtonFragment.ClientAction clientAction;
                FlightClickActionFragment flightClickActionFragment;
                List<FlightClickActionFragment.EgcsAnalytic> listM67107c;
                this.f96125d.mo78292C3(this.f96126e, new a(this.f96129h));
                FlightsSeatSelectionFooterFragment.SelectButton selectButton = this.f96127f.getSelectButton();
                if (selectButton != null && (flightsExperienceActionButtonFragment = selectButton.getFlightsExperienceActionButtonFragment()) != null && (clientAction = flightsExperienceActionButtonFragment.getClientAction()) != null && (flightClickActionFragment = clientAction.getFlightClickActionFragment()) != null && (listM67107c = flightClickActionFragment.m67107c()) != null) {
                    C21259g.m62425m(listM67107c, this.f96126e, this.f96125d.getTripType());
                }
                C84086k.m264625d(this.f96128g, null, null, new b(this.f96130i, null), 3, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m78470a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.x$n$f */
        public static final class f implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC26353g0 f96134d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f96135e;

            /* renamed from: f */
            public final /* synthetic */ FlightsSeatSelectionFooterFragment f96136f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f96137g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC81561a, Unit> f96138h;

            /* renamed from: i */
            public final /* synthetic */ C2770l f96139i;

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: f42.x$n$f$a */
            public static final class a implements Function1<AbstractC81561a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function1<AbstractC81561a, Unit> f96140d;

                /* JADX WARN: Multi-variable type inference failed */
                public a(Function1<? super AbstractC81561a, Unit> function1) {
                    this.f96140d = function1;
                }

                /* renamed from: a */
                public final void m78473a(AbstractC81561a viewStateChange) {
                    Intrinsics.checkNotNullParameter(viewStateChange, "viewStateChange");
                    this.f96140d.invoke(viewStateChange);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC81561a abstractC81561a) {
                    m78473a(abstractC81561a);
                    return Unit.f159932a;
                }
            }

            /* compiled from: SeatDetailsSuccess.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsLoaded$2$1$1$4$1$3$1$2", m123675f = "SeatDetailsSuccess.kt", m123676l = {313}, m123677m = "invokeSuspend")
            /* renamed from: f42.x$n$f$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f96141d;

                /* renamed from: e */
                public final /* synthetic */ C2770l f96142e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C2770l c2770l, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f96142e = c2770l;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f96142e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f96141d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C86656f0 c86656f0 = C86656f0.f357631a;
                        C2770l c2770l = this.f96142e;
                        this.f96141d = 1;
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public f(AbstractC26353g0 abstractC26353g0, InterfaceC74590v interfaceC74590v, FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment, InterfaceC84103o0 interfaceC84103o0, Function1<? super AbstractC81561a, Unit> function1, C2770l c2770l) {
                this.f96134d = abstractC26353g0;
                this.f96135e = interfaceC74590v;
                this.f96136f = flightsSeatSelectionFooterFragment;
                this.f96137g = interfaceC84103o0;
                this.f96138h = function1;
                this.f96139i = c2770l;
            }

            /* renamed from: a */
            public final void m78472a() {
                FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;
                FlightsExperienceActionButtonFragment.ClientAction clientAction;
                FlightClickActionFragment flightClickActionFragment;
                List<FlightClickActionFragment.EgcsAnalytic> listM67107c;
                this.f96134d.mo78293D3(this.f96135e, new a(this.f96138h));
                FlightsSeatSelectionFooterFragment.UnselectButton unselectButton = this.f96136f.getUnselectButton();
                if (unselectButton != null && (flightsExperienceActionButtonFragment = unselectButton.getFlightsExperienceActionButtonFragment()) != null && (clientAction = flightsExperienceActionButtonFragment.getClientAction()) != null && (flightClickActionFragment = clientAction.getFlightClickActionFragment()) != null && (listM67107c = flightClickActionFragment.m67107c()) != null) {
                    C21259g.m62424l(listM67107c, this.f96135e, this.f96134d.getTripType());
                }
                C84086k.m264625d(this.f96137g, null, null, new b(this.f96139i, null), 3, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m78472a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatDetailsSuccess.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.x$n$g */
        public static final class g implements Function2<AbstractC24049c.FlightsClickAction, Context, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC26353g0 f96143d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f96144e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC81561a, Unit> f96145f;

            /* renamed from: g */
            public final /* synthetic */ FlightsSeatCellFragment.ExitRowDialog f96146g;

            /* renamed from: h */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f96147h;

            /* JADX WARN: Multi-variable type inference failed */
            public g(AbstractC26353g0 abstractC26353g0, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC81561a, Unit> function1, FlightsSeatCellFragment.ExitRowDialog exitRowDialog, SnapshotStateMap<String, Boolean> snapshotStateMap) {
                this.f96143d = abstractC26353g0;
                this.f96144e = interfaceC74590v;
                this.f96145f = function1;
                this.f96146g = exitRowDialog;
                this.f96147h = snapshotStateMap;
            }

            /* renamed from: a */
            public final void m78474a(AbstractC24049c.FlightsClickAction flightsClickAction, Context context) {
                Intrinsics.checkNotNullParameter(flightsClickAction, "<unused var>");
                Intrinsics.checkNotNullParameter(context, "<unused var>");
                this.f96143d.mo78292C3(this.f96144e, this.f96145f);
                C24080m0.f85030a.m70968a(this.f96146g.getFlightsDialogFragment().getDialogId().name(), this.f96147h);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC24049c.FlightsClickAction flightsClickAction, Context context) {
                m78474a(flightsClickAction, context);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.x$n$h */
        public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f96148d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(C3673l0 c3673l0) {
                super(1);
                this.f96148d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f96148d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: f42.x$n$i */
        public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f96149d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f96150e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f96151f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3 f96152g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC26353g0 f96153h;

            /* renamed from: i */
            public final /* synthetic */ C2770l f96154i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53426d3 f96155j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC84103o0 f96156k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC53426d3 f96157l;

            /* renamed from: m */
            public final /* synthetic */ InterfaceC53426d3 f96158m;

            /* renamed from: n */
            public final /* synthetic */ AbstractC7505e.SeatDetailsModel f96159n;

            /* renamed from: o */
            public final /* synthetic */ InterfaceC53426d3 f96160o;

            /* renamed from: p */
            public final /* synthetic */ InterfaceC53426d3 f96161p;

            /* renamed from: q */
            public final /* synthetic */ Function1 f96162q;

            /* renamed from: r */
            public final /* synthetic */ C2770l f96163r;

            /* renamed from: s */
            public final /* synthetic */ InterfaceC74590v f96164s;

            /* renamed from: t */
            public final /* synthetic */ InterfaceC53449i1 f96165t;

            /* renamed from: u */
            public final /* synthetic */ SnapshotStateMap f96166u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, InterfaceC53426d3 interfaceC53426d3, AbstractC26353g0 abstractC26353g0, C2770l c2770l, InterfaceC53426d3 interfaceC53426d32, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3 interfaceC53426d33, InterfaceC53426d3 interfaceC53426d34, AbstractC7505e.SeatDetailsModel seatDetailsModel, InterfaceC53426d3 interfaceC53426d35, InterfaceC53426d3 interfaceC53426d36, Function1 function1, C2770l c2770l2, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap) {
                super(2);
                this.f96150e = constraintLayoutScope;
                this.f96151f = function0;
                this.f96152g = interfaceC53426d3;
                this.f96153h = abstractC26353g0;
                this.f96154i = c2770l;
                this.f96155j = interfaceC53426d32;
                this.f96156k = interfaceC84103o0;
                this.f96157l = interfaceC53426d33;
                this.f96158m = interfaceC53426d34;
                this.f96159n = seatDetailsModel;
                this.f96160o = interfaceC53426d35;
                this.f96161p = interfaceC53426d36;
                this.f96162q = function1;
                this.f96163r = c2770l2;
                this.f96164s = interfaceC74590v;
                this.f96165t = interfaceC53449i1;
                this.f96166u = snapshotStateMap;
                this.f96149d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f96150e.getHelpersHashCode();
                this.f96150e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f96150e;
                interfaceC3048a.mo12271u(-249015197);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                SelectedSeatState selectedSeatState = (SelectedSeatState) this.f96152g.getValue();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(407611016);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                AbstractC26353g0 abstractC26353g0 = this.f96153h;
                C2770l c2770l = this.f96154i;
                C26385x.m78392D(abstractC26353g0, modifierM15580o, selectedSeatState, c2770l, C76975c.m241308e(1019161789, true, new b(c2770l, this.f96156k, abstractC26353g0, this.f96157l, this.f96158m, this.f96159n, this.f96160o, this.f96152g, this.f96161p, this.f96162q, this.f96163r), interfaceC3048a, 54), interfaceC3048a, 24576);
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(407689218);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = c.f96117d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7573h, c3662gM15584b, (Function1) objMo12199O2);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                FlightsSeatSelectionFooterFragment seatSelectionFooterData = this.f96159n.getSeatSelectionFooterData();
                interfaceC3048a.mo12271u(-766899892);
                if (seatSelectionFooterData != null) {
                    interfaceC3048a.mo12271u(-766898984);
                    if (C26385x.m78404P(this.f96165t)) {
                        C21259g.m62417e(seatSelectionFooterData.getSeatInfo().getSeatInfoFragment().getSeatDetailsTrigger().getFlightsExperienceActionButtonFragment().m24906e(), this.f96164s, this.f96153h.getTripType());
                        SelectedSeatState selectedSeatState2 = (SelectedSeatState) this.f96152g.getValue();
                        SeatSelectionFooter seatSelectionFooterM31411a = C7503c.m31411a(seatSelectionFooterData, selectedSeatState2 != null ? selectedSeatState2.getSelectedSeatInfo() : null);
                        SelectedSeatState selectedSeatState3 = (SelectedSeatState) this.f96152g.getValue();
                        Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
                        interfaceC3048a.mo12271u(2116697909);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(seatSelectionFooterData) | interfaceC3048a.mo12203Q(this.f96164s) | interfaceC3048a.mo12268t(this.f96153h) | interfaceC3048a.mo12203Q(this.f96156k) | interfaceC3048a.mo12268t(this.f96154i);
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                            Object dVar = new d(seatSelectionFooterData, this.f96164s, this.f96153h, this.f96156k, this.f96154i);
                            flightsSeatSelectionFooterFragment = seatSelectionFooterData;
                            interfaceC3048a.mo12187I(dVar);
                            objMo12199O3 = dVar;
                        } else {
                            flightsSeatSelectionFooterFragment = seatSelectionFooterData;
                        }
                        Function0 function0 = (Function0) objMo12199O3;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(2116717913);
                        boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f96153h) | interfaceC3048a.mo12203Q(this.f96164s) | interfaceC3048a.mo12268t(this.f96162q) | interfaceC3048a.mo12203Q(flightsSeatSelectionFooterFragment) | interfaceC3048a.mo12203Q(this.f96156k) | interfaceC3048a.mo12268t(this.f96154i);
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12268t2 || objMo12199O4 == companion2.m12453a()) {
                            Object eVar = new e(this.f96153h, this.f96164s, flightsSeatSelectionFooterFragment, this.f96156k, this.f96162q, this.f96154i);
                            interfaceC3048a.mo12187I(eVar);
                            objMo12199O4 = eVar;
                        }
                        Function0 function02 = (Function0) objMo12199O4;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(2116745055);
                        boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f96153h) | interfaceC3048a.mo12203Q(this.f96164s) | interfaceC3048a.mo12268t(this.f96162q) | interfaceC3048a.mo12203Q(flightsSeatSelectionFooterFragment) | interfaceC3048a.mo12203Q(this.f96156k) | interfaceC3048a.mo12268t(this.f96154i);
                        Object objMo12199O5 = interfaceC3048a.mo12199O();
                        if (zMo12268t3 || objMo12199O5 == companion2.m12453a()) {
                            Object fVar = new f(this.f96153h, this.f96164s, flightsSeatSelectionFooterFragment, this.f96156k, this.f96162q, this.f96154i);
                            interfaceC3048a.mo12187I(fVar);
                            objMo12199O5 = fVar;
                        }
                        interfaceC3048a.mo12262r();
                        C26385x.m78409U(seatSelectionFooterM31411a, selectedSeatState3, modifierM7573h2, function0, function02, (Function0) objMo12199O5, interfaceC3048a, 384);
                    }
                    interfaceC3048a.mo12262r();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                FlightsSeatCellFragment flightsSeatCellFragment = (FlightsSeatCellFragment) this.f96155j.getValue();
                interfaceC3048a.mo12271u(407801417);
                if (flightsSeatCellFragment != null) {
                    FlightsSeatCellFragment.ExitRowDialog exitRowDialog = flightsSeatCellFragment.getExitRowDialog();
                    interfaceC3048a.mo12271u(407803073);
                    if (exitRowDialog != null) {
                        FlightsDialogFragment flightsDialogFragment = exitRowDialog.getFlightsDialogFragment();
                        SnapshotStateMap snapshotStateMap = this.f96166u;
                        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                        interfaceC3048a.mo12271u(2116795546);
                        boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f96153h) | interfaceC3048a.mo12203Q(this.f96164s) | interfaceC3048a.mo12268t(this.f96162q) | interfaceC3048a.mo12203Q(exitRowDialog);
                        Object objMo12199O6 = interfaceC3048a.mo12199O();
                        if (zMo12268t4 || objMo12199O6 == companion2.m12453a()) {
                            Object gVar = new g(this.f96153h, this.f96164s, this.f96162q, exitRowDialog, this.f96166u);
                            interfaceC3048a.mo12187I(gVar);
                            objMo12199O6 = gVar;
                        }
                        interfaceC3048a.mo12262r();
                        C24071j0.m70943x(flightsDialogFragment, snapshotStateMap, new C24064h(context, C63598i.f253778a, null, new FlightsActionHandlerOnActionData(null, null, null, null, null, (Function2) objMo12199O6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048543, null), 4, null), null, null, null, interfaceC3048a, 48, 56);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
                if (this.f96150e.getHelpersHashCode() != helpersHashCode) {
                    this.f96151f.invoke();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public n(InterfaceC53426d3<SelectedSeatState> interfaceC53426d3, AbstractC26353g0 abstractC26353g0, C2770l c2770l, InterfaceC53426d3<FlightsSeatCellFragment> interfaceC53426d32, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3<Integer> interfaceC53426d33, InterfaceC53426d3<? extends List<SeatSelectionDetails>> interfaceC53426d34, AbstractC7505e.SeatDetailsModel seatDetailsModel, InterfaceC53426d3<Boolean> interfaceC53426d35, InterfaceC53426d3<Integer> interfaceC53426d36, Function1<? super AbstractC81561a, Unit> function1, C2770l c2770l2, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap) {
            this.f96069d = interfaceC53426d3;
            this.f96070e = abstractC26353g0;
            this.f96071f = c2770l;
            this.f96072g = interfaceC53426d32;
            this.f96073h = interfaceC84103o0;
            this.f96074i = interfaceC53426d33;
            this.f96075j = interfaceC53426d34;
            this.f96076k = seatDetailsModel;
            this.f96077l = interfaceC53426d35;
            this.f96078m = interfaceC53426d36;
            this.f96079n = function1;
            this.f96080o = c2770l2;
            this.f96081p = interfaceC74590v;
            this.f96082q = interfaceC53449i1;
            this.f96083r = snapshotStateMap;
        }

        /* renamed from: a */
        public final void m78462a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC53426d3<Boolean> interfaceC53426d3;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(996121311, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsLoaded.<anonymous>.<anonymous> (SeatDetailsSuccess.kt:211)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC53426d3<SelectedSeatState> interfaceC53426d32 = this.f96069d;
            AbstractC26353g0 abstractC26353g0 = this.f96070e;
            C2770l c2770l = this.f96071f;
            InterfaceC53426d3<FlightsSeatCellFragment> interfaceC53426d33 = this.f96072g;
            InterfaceC84103o0 interfaceC84103o0 = this.f96073h;
            InterfaceC53426d3<Integer> interfaceC53426d34 = this.f96074i;
            InterfaceC53426d3<List<SeatSelectionDetails>> interfaceC53426d35 = this.f96075j;
            AbstractC7505e.SeatDetailsModel seatDetailsModel = this.f96076k;
            InterfaceC53426d3<Boolean> interfaceC53426d36 = this.f96077l;
            InterfaceC53426d3<Integer> interfaceC53426d37 = this.f96078m;
            Function1<AbstractC81561a, Unit> function1 = this.f96079n;
            C2770l c2770l2 = this.f96080o;
            InterfaceC74590v interfaceC74590v = this.f96081p;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f96082q;
            SnapshotStateMap<String, Boolean> snapshotStateMap = this.f96083r;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                interfaceC53426d3 = interfaceC53426d36;
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            } else {
                interfaceC53426d3 = interfaceC53426d36;
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7569d, false, new h(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new i(constraintLayoutScope, 6, pairM15574j.m122968b(), interfaceC53426d32, abstractC26353g0, c2770l, interfaceC53426d33, interfaceC84103o0, interfaceC53426d34, interfaceC53426d35, seatDetailsModel, interfaceC53426d3, interfaceC53426d37, function1, c2770l2, interfaceC74590v, interfaceC53449i1, snapshotStateMap)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m78462a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccessKt$SeatDetailsSelectionFooter$1$1", m123675f = "SeatDetailsSuccess.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f42.x$o */
    public static final class o extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f96167d;

        /* renamed from: e */
        public final /* synthetic */ SelectedSeatState f96168e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f96169f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(SelectedSeatState selectedSeatState, C3143y c3143y, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f96168e = selectedSeatState;
            this.f96169f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.f96168e, this.f96169f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f96167d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f96168e != null) {
                this.f96169f.m13095g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsSuccess.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f42.x$p */
    public static final class p implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3143y f96170d;

        /* renamed from: e */
        public final /* synthetic */ SeatSelectionFooter f96171e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f96172f;

        /* renamed from: g */
        public final /* synthetic */ SelectedSeatState f96173g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f96174h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f96175i;

        public p(C3143y c3143y, SeatSelectionFooter seatSelectionFooter, Function0<Unit> function0, SelectedSeatState selectedSeatState, Function0<Unit> function02, Function0<Unit> function03) {
            this.f96170d = c3143y;
            this.f96171e = seatSelectionFooter;
            this.f96172f = function0;
            this.f96173g = selectedSeatState;
            this.f96174h = function02;
            this.f96175i = function03;
        }

        /* renamed from: n */
        public static final Unit m78480n(SeatSelectionFooter seatSelectionFooter, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            seatSelectionFooter.getSelectButton().getAccessibility();
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m78481r(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m78482v(SeatSelectionFooter seatSelectionFooter, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            seatSelectionFooter.getUnselectButton().getAccessibility();
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m78483w(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m78484x(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m78485m(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m78485m(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Function0<Unit> function0;
            Function0<Unit> function02;
            Function0<Unit> function03;
            SelectedSeatState selectedSeatState;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-866802829, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSelectionFooter.<anonymous> (SeatDetailsSuccess.kt:653)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM13102a = C3144z.m13102a(C1998d1.m7351n(companion, c18518c.m48144E5(interfaceC3048a2, i15), c18518c.m48144E5(interfaceC3048a2, i15), c18518c.m48144E5(interfaceC3048a2, i15), c18518c.m48493w5(interfaceC3048a2, i15)), this.f96170d);
            final SeatSelectionFooter seatSelectionFooter = this.f96171e;
            Function0<Unit> function04 = this.f96172f;
            SelectedSeatState selectedSeatState2 = this.f96173g;
            Function0<Unit> function05 = this.f96174h;
            Function0<Unit> function06 = this.f96175i;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM13102a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3070c.b bVarM12808k = companion2.m12808k();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a2, i15), 0.0f, 11, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12808k, interfaceC3048a2, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String seatName = seatSelectionFooter.getSeatName();
            interfaceC3048a2.mo12271u(1696368312);
            if (seatName == null) {
                function0 = function04;
                function02 = function06;
                selectedSeatState = selectedSeatState2;
                function03 = function05;
            } else {
                function0 = function04;
                function02 = function06;
                function03 = function05;
                selectedSeatState = selectedSeatState2;
                C18400a1.m45686b(seatName, AbstractC52077e.h.f208223b, null, null, false, EnumC39133a.f151749g, null, 0, interfaceC3048a, 196608 | (AbstractC52077e.h.f208232k << 3), PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            String seatType = seatSelectionFooter.getSeatType();
            interfaceC3048a2.mo12271u(1696379430);
            if (seatType != null) {
                C18465v0.m46468a(seatType, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 1, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 24576, 44);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            String primary = seatSelectionFooter.getSeatDetailsButton().getPrimary();
            AbstractC72106j.c cVar = new AbstractC72106j.c(primary == null ? "" : primary, EnumC72105i.f289076g, false, false, 0.0f, 1, seatSelectionFooter.getSeatDetailsButton().getAccessibility(), 28, null);
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null);
            interfaceC3048a2.mo12271u(1696407412);
            final Function0<Unit> function07 = function0;
            boolean zMo12268t = interfaceC3048a2.mo12268t(function07);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: f42.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C26385x.p.m78484x(function07);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            C18409b0.m45711a(cVar, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048a2, AbstractC72106j.c.f289105k | 3072, 0);
            interfaceC3048a2.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12807j(), interfaceC3048a2, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            if (selectedSeatState == null || !selectedSeatState.getConfirmed()) {
                interfaceC3048a2.mo12271u(1050670399);
                FlightsExperienceActionButtonFragment selectButton = seatSelectionFooter.getSelectButton();
                if (selectButton != null) {
                    C18400a1.m45686b(seatSelectionFooter.getSeatSelectPrice(), AbstractC52077e.h.f208223b, null, null, false, null, null, 0, interfaceC3048a, AbstractC52077e.h.f208232k << 3, 252);
                    Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(c18518c.m48112A5(interfaceC3048a, i15) + c18518c.m48469t5(interfaceC3048a, i15)), 0.0f, 0.0f, 13, null);
                    interfaceC3048a.mo12271u(1100816994);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(seatSelectionFooter);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: f42.d0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C26385x.p.m78480n(seatSelectionFooter, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(modifierM7352o2, false, (Function1) objMo12199O2, 1, null);
                    String primary2 = selectButton.getPrimary();
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, primary2 == null ? "" : primary2, false, true, false, null, 106, null);
                    interfaceC3048a.mo12271u(1100833253);
                    final Function0<Unit> function08 = function02;
                    boolean zMo12268t2 = interfaceC3048a.mo12268t(function08);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: f42.e0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C26385x.p.m78481r(function08);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM241498f, null, interfaceC3048a, 0, 8);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(1049366787);
                C18400a1.m45686b(seatSelectionFooter.getSeatUnselectPrice(), AbstractC52077e.h.f208223b, null, null, false, null, null, 0, interfaceC3048a, AbstractC52077e.h.f208232k << 3, 252);
                FlightsExperienceActionButtonFragment unselectButton = seatSelectionFooter.getUnselectButton();
                if (unselectButton != null) {
                    Modifier modifierM7352o3 = C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(c18518c.m48112A5(interfaceC3048a, i15) + c18518c.m48469t5(interfaceC3048a, i15)), 0.0f, 0.0f, 13, null);
                    interfaceC3048a.mo12271u(1100774532);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(seatSelectionFooter);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: f42.b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C26385x.p.m78482v(seatSelectionFooter, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM241498f2 = C77028m.m241498f(modifierM7352o3, false, (Function1) objMo12199O4, 1, null);
                    String primary3 = unselectButton.getPrimary();
                    EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, primary3 == null ? "" : primary3, false, true, false, null, 106, null);
                    interfaceC3048a.mo12271u(1100792007);
                    final Function0<Unit> function09 = function03;
                    boolean zMo12268t3 = interfaceC3048a.mo12268t(function09);
                    Object objMo12199O5 = interfaceC3048a.mo12199O();
                    if (zMo12268t3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: f42.c0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C26385x.p.m78483w(function09);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O5);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O5, modifierM241498f2, null, interfaceC3048a, 0, 8);
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m78389A(C2770l c2770l, SeatLegendBottomSheetModel seatLegendBottomSheetModel, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78448z(c2770l, seatLegendBottomSheetModel, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m78390B(final AbstractC26353g0 abstractC26353g0, final SnapshotStateMap<String, Boolean> snapshotStateMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1906995162);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC26353g0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateMap) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1906995162, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.ListenFlightsDialogState (SeatDetailsSuccess.kt:515)");
            }
            Pair pair = (Pair) C77246a.m242494b(abstractC26353g0.mo78311x3(), null, null, null, null, interfaceC3048aMo12172C, 48, 14).getValue();
            if (pair != null && (str = (String) pair.m122971f()) != null) {
                C24080m0.f85030a.m70970c(str, snapshotStateMap);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78391C(abstractC26353g0, snapshotStateMap, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m78391C(AbstractC26353g0 abstractC26353g0, SnapshotStateMap snapshotStateMap, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78390B(abstractC26353g0, snapshotStateMap, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m78392D(final AbstractC26353g0 abstractC26353g0, final Modifier modifier, final SelectedSeatState selectedSeatState, final C2770l c2770l, final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1957360110);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC26353g0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            modifier2 = modifier;
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(selectedSeatState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2770l) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1957360110, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatCellDetailsBottomSheet (SeatDetailsSuccess.kt:533)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(C77246a.m242495c(abstractC26353g0.mo78307t3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue(), interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifier3 = modifier2;
            C2765k.m10926b(C76975c.m241308e(102583137, true, new c(interfaceC53426d3M167631r, selectedSeatState, abstractC26353g0, c2770l, coroutineScope), interfaceC3048aMo12172C, 54), modifier3, c2770l, null, null, null, 0, false, C2329e.m8722f(c18518c.m48294X3(interfaceC3048aMo12172C, i16), c18518c.m48294X3(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), 0.0f, 0L, 0L, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0L, 0L, function3, interfaceC3048aMo12172C, (i15 & 112) | 6 | ((i15 >> 3) & 896), (i15 << 3) & 458752, 28408);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78393E(abstractC26353g0, modifier, selectedSeatState, c2770l, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m78393E(AbstractC26353g0 abstractC26353g0, Modifier modifier, SelectedSeatState selectedSeatState, C2770l c2770l, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78392D(abstractC26353g0, modifier, selectedSeatState, c2770l, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0131  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78394F(final c42.AbstractC7505e.SeatDetailsModel r23, final int r24, final f42.AbstractC26353g0 r25, final java.util.List<f42.SeatSelectionDetails> r26, boolean r27, final f42.SelectedSeatState r28, final int r29, final kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f42.C26385x.m78394F(c42.e$b, int, f42.g0, java.util.List, boolean, f42.v0, int, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m78395G(AbstractC7505e.SeatDetailsModel seatDetailsModel, int i14, AbstractC26353g0 abstractC26353g0, List list, boolean z14, SelectedSeatState selectedSeatState, int i15, Function0 function0, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m78394F(seatDetailsModel, i14, abstractC26353g0, list, z14, selectedSeatState, i15, function0, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m78396H(final AbstractC26353g0 abstractC26353g0, final int i14, final List<SeatSelectionDetails> list, final AbstractC7505e.SeatDetailsModel seatDetailsModel, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC53449i1 interfaceC53449i1;
        int i17;
        float f14;
        int i18;
        Object obj;
        FlightsTravelerTabsFragment travelerTabs;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1041681662);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(abstractC26353g0) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(seatDetailsModel) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1041681662, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsHeaderView (SeatDetailsSuccess.kt:353)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(abstractC26353g0.mo78310w3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            Intrinsics.m123813h(interfaceC53426d3M242495c, "null cannot be cast to non-null type androidx.compose.runtime.MutableState<kotlin.Int>");
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) interfaceC53426d3M242495c;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            int i24 = 0;
            C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i19)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2015930670);
            if (seatDetailsModel.m31426b().isEmpty()) {
                interfaceC53449i1 = interfaceC53449i12;
                i17 = i16;
                f14 = 0.0f;
                i18 = 1;
                obj = null;
            } else {
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                List<FlightsPillFragment> listM31426b = seatDetailsModel.m31426b();
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(2015940110);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(seatDetailsModel) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 14) == 4);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: f42.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C26385x.m78397I(seatDetailsModel, tracking, abstractC26353g0, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                int i25 = (i16 & 112) | 384;
                interfaceC53449i1 = interfaceC53449i12;
                i17 = i16;
                obj = null;
                f14 = 0.0f;
                i18 = 1;
                m78400L(listM31426b, i14, modifierM7573h, function1, interfaceC3048aMo12172C, i25, 0);
                i24 = 0;
                C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i19)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2015957181);
            if (abstractC26353g0.mo78291B3() && (travelerTabs = seatDetailsModel.getTravelerTabs()) != null) {
                String tripType = abstractC26353g0.getTripType();
                Modifier modifierM7573h2 = C2043r1.m7573h(companion, f14, i18, obj);
                interfaceC3048aMo12172C.mo12271u(-759279985);
                int i26 = (i17 & 14) == 4 ? i18 : i24;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (i26 != 0 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: f42.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C26385x.m78398J(abstractC26353g0, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m78414Z(travelerTabs, list, interfaceC53449i1, tripType, modifierM7573h2, (Function1) objMo12199O2, interfaceC3048aMo12172C, ((i17 >> 3) & 112) | 24576);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C26385x.m78399K(abstractC26353g0, i14, list, seatDetailsModel, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m78397I(AbstractC7505e.SeatDetailsModel seatDetailsModel, InterfaceC74590v interfaceC74590v, AbstractC26353g0 abstractC26353g0, int i14) {
        C21259g.m62413a(seatDetailsModel.m31426b().get(i14).m166274a(), interfaceC74590v, abstractC26353g0.getTripType());
        abstractC26353g0.mo78297H3(i14);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m78398J(AbstractC26353g0 abstractC26353g0, int i14) {
        abstractC26353g0.mo78298I3(i14);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m78399K(AbstractC26353g0 abstractC26353g0, int i14, List list, AbstractC7505e.SeatDetailsModel seatDetailsModel, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78396H(abstractC26353g0, i14, list, seatDetailsModel, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78400L(final java.util.List<mp.FlightsPillFragment> r15, final int r16, androidx.compose.p019ui.Modifier r17, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f42.C26385x.m78400L(java.util.List, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m78401M(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m78402N(List list, int i14, Modifier modifier, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m78400L(list, i14, modifier, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m78403O(final AbstractC7505e.SeatDetailsModel seatDetailsModel, final AbstractC26353g0 abstractC26353g0, final Function1<? super AbstractC81561a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1299987265);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(seatDetailsModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC26353g0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1299987265, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsLoaded (SeatDetailsSuccess.kt:155)");
            }
            interfaceC3048aMo12172C.mo12271u(803968486);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C24080m0.f85030a.m70969b();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(abstractC26353g0.mo78309v3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(abstractC26353g0.mo78310w3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c3 = C77246a.m242495c(abstractC26353g0.mo78304q3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c4 = C77246a.m242495c(abstractC26353g0.mo78299K1(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            final InterfaceC53426d3 interfaceC53426d3M242495c5 = C77246a.m242495c(abstractC26353g0.mo78312y3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c6 = C77246a.m242495c(abstractC26353g0.mo78305r3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c7 = C77246a.m242495c(abstractC26353g0.mo78301Z0(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            EnumC2780n enumC2780n = EnumC2780n.Collapsed;
            interfaceC3048aMo12172C.mo12271u(803998155);
            int i16 = i15 & 896;
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c5) | (i16 == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: f42.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C26385x.m78408T(interfaceC53426d3M242495c5, function1, (EnumC2780n) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15;
            C2770l c2770lM10935k = C2765k.m10935k(C2765k.m10936l(enumC2780n, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 6, 2), null, interfaceC3048aMo12172C, 0, 2);
            boolean zBooleanValue = ((Boolean) interfaceC53426d3M242495c5.getValue()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(804007720);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zBooleanValue);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O3 == companion.m12453a()) {
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1M167685f);
                objMo12199O3 = interfaceC53449i1M167685f;
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Object value = interfaceC53426d3M242495c5.getValue();
            interfaceC3048aMo12172C.mo12271u(804013572);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c5) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new m(interfaceC53426d3M242495c5, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(804026571);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c5) | (i16 == 256);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: f42.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C26385x.m78406R(interfaceC53426d3M242495c5, function1, (EnumC2780n) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2770l c2770lM10935k2 = C2765k.m10935k(C2765k.m10936l(enumC2780n, null, (Function1) objMo12199O5, interfaceC3048aMo12172C, 6, 2), null, interfaceC3048aMo12172C, 0, 2);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O6).getCoroutineScope();
            function1.invoke(new AbstractC81561a.TogglePriceSummaryVisibility(!((Boolean) interfaceC53426d3M242495c5.getValue()).booleanValue()));
            m78390B(abstractC26353g0, snapshotStateMap, interfaceC3048aMo12172C, ((i17 >> 3) & 14) | 48);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            m78448z(c2770lM10935k2, C26340a.m78277f(seatDetailsModel, ((Number) interfaceC53426d3M242495c.getValue()).intValue()), C76975c.m241308e(996121311, true, new n(interfaceC53426d3M242495c3, abstractC26353g0, c2770lM10935k, interfaceC53426d3M242495c6, coroutineScope, interfaceC53426d3M242495c, interfaceC53426d3M242495c4, seatDetailsModel, interfaceC53426d3M242495c7, interfaceC53426d3M242495c2, function1, c2770lM10935k2, tracking, interfaceC53449i1, snapshotStateMap), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78407S(seatDetailsModel, abstractC26353g0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final boolean m78404P(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: Q */
    public static final void m78405Q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: R */
    public static final boolean m78406R(InterfaceC53426d3 interfaceC53426d3, Function1 function1, EnumC2780n value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value == EnumC2780n.Collapsed && !((Boolean) interfaceC53426d3.getValue()).booleanValue()) {
            function1.invoke(new AbstractC81561a.TogglePriceSummaryVisibility(true));
        }
        return true;
    }

    /* renamed from: S */
    public static final Unit m78407S(AbstractC7505e.SeatDetailsModel seatDetailsModel, AbstractC26353g0 abstractC26353g0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78403O(seatDetailsModel, abstractC26353g0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final boolean m78408T(InterfaceC53426d3 interfaceC53426d3, Function1 function1, EnumC2780n value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value == EnumC2780n.Collapsed && !((Boolean) interfaceC53426d3.getValue()).booleanValue()) {
            function1.invoke(new AbstractC81561a.TogglePriceSummaryVisibility(true));
        }
        return true;
    }

    /* renamed from: U */
    public static final void m78409U(final SeatSelectionFooter seatSelectionFooter, final SelectedSeatState selectedSeatState, final Modifier modifier, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function04;
        Function0<Unit> function05;
        Function0<Unit> function06;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1802551535);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(seatSelectionFooter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(selectedSeatState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function04 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 2048 : 1024;
        } else {
            function04 = function0;
        }
        if ((i14 & 24576) == 0) {
            function05 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function05) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function05 = function02;
        }
        if ((196608 & i14) == 0) {
            function06 = function03;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function06) ? 131072 : 65536;
        } else {
            function06 = function03;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1802551535, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSelectionFooter (SeatDetailsSuccess.kt:641)");
            }
            interfaceC3048aMo12172C.mo12271u(-1950578942);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1950575096);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(selectedSeatState);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new o(selectedSeatState, c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(selectedSeatState, (Function2) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-866802829, true, new p(c3143y, seatSelectionFooter, function04, selectedSeatState, function06, function05), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null);
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(eGDSCardAttributes, C3091s.m12877b(modifierM7573h, c18518c.m48316a4(interfaceC3048aMo12172C, i16), C2329e.m8720d(c18518c.m48115B0(interfaceC3048aMo12172C, i16)), false, 0L, 0L, 24, null), null, interfaceC3048a2, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78410V(seatSelectionFooter, selectedSeatState, modifier, function0, function02, function03, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m78410V(SeatSelectionFooter seatSelectionFooter, SelectedSeatState selectedSeatState, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78409U(seatSelectionFooter, selectedSeatState, modifier, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m78411W(@NotNull final String journeyContinuationId, final String str, @NotNull final AbstractC7505e seatDetailsResult, @NotNull final String tripType, @NotNull final AbstractC26353g0 viewModel, @NotNull final Function1<? super AbstractC81561a, Unit> viewState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(seatDetailsResult, "seatDetailsResult");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1464989112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(journeyContinuationId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(seatDetailsResult) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripType) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(viewModel) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewState) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1464989112, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsSuccess (SeatDetailsSuccess.kt:113)");
            }
            if (seatDetailsResult instanceof AbstractC7505e.SeatDetailsModel) {
                interfaceC3048aMo12172C.mo12271u(-1768704559);
                m78403O((AbstractC7505e.SeatDetailsModel) seatDetailsResult, viewModel, viewState, interfaceC3048aMo12172C, (i15 >> 9) & 1008);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(seatDetailsResult instanceof AbstractC7505e.SeatDetailFailure)) {
                    interfaceC3048aMo12172C.mo12271u(-1303981967);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1768474105);
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                AbstractC7505e.SeatDetailFailure seatDetailFailure = (AbstractC7505e.SeatDetailFailure) seatDetailsResult;
                if (seatDetailFailure.getErrorMessaging().m93413a().isEmpty()) {
                    C21259g.m62423k(null, tracking, viewModel.getTripType());
                } else {
                    Iterator<T> it = seatDetailFailure.getErrorMessaging().m93413a().iterator();
                    while (it.hasNext()) {
                        C21259g.m62423k((FlightsClickStreamAnalyticsFragment) it.next(), tracking, viewModel.getTripType());
                    }
                }
                FlightsInfoSiteErrorModel errorMessaging = seatDetailFailure.getErrorMessaging();
                interfaceC3048aMo12172C.mo12271u(-1303953200);
                boolean zMo12203Q = ((i15 & 14) == 4) | ((57344 & i15) == 16384) | ((i15 & 112) == 32) | ((i15 & 7168) == 2048) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final String str3 = str2;
                    Function0 function0 = new Function0() { // from class: f42.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C26385x.m78412X(viewModel, journeyContinuationId, str3, tripType, seatDetailsResult, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                C26365m0.m78351e(errorMessaging, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 48, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78413Y(journeyContinuationId, str, seatDetailsResult, tripType, viewModel, viewState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m78412X(AbstractC26353g0 abstractC26353g0, String str, String str2, String str3, AbstractC7505e abstractC7505e, InterfaceC74590v interfaceC74590v) {
        abstractC26353g0.mo78302o3(str, str2, str3);
        Iterator<T> it = ((AbstractC7505e.SeatDetailFailure) abstractC7505e).getErrorMessaging().m93414b().iterator();
        while (it.hasNext()) {
            List<FlightClickActionFragment.EgcsAnalytic> listM93407e = ((ErrorButtonData) it.next()).m93407e();
            if (listM93407e != null) {
                Iterator<T> it4 = listM93407e.iterator();
                while (it4.hasNext()) {
                    C21259g.m62422j((FlightClickActionFragment.EgcsAnalytic) it4.next(), interfaceC74590v, abstractC26353g0.getTripType());
                }
            } else {
                C21259g.m62422j(null, interfaceC74590v, abstractC26353g0.getTripType());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m78413Y(String str, String str2, AbstractC7505e abstractC7505e, String str3, AbstractC26353g0 abstractC26353g0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78411W(str, str2, abstractC7505e, str3, abstractC26353g0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m78414Z(final FlightsTravelerTabsFragment flightsTravelerTabsFragment, final List<SeatSelectionDetails> list, final InterfaceC53449i1<Integer> interfaceC53449i1, final String str, final Modifier modifier, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1579388355);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsTravelerTabsFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1579388355, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsTravelerTabs (SeatDetailsSuccess.kt:612)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC77708g abstractC77708g = flightsTravelerTabsFragment.m206639b().size() > 2 ? AbstractC77708g.b.f316989f : AbstractC77708g.a.f316987f;
            List<EGDSTabsText> listM78275d = C26340a.m78275d(flightsTravelerTabsFragment, interfaceC53449i1.getValue(), list);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "SeatDetailsTravelerTabs");
            interfaceC3048aMo12172C.mo12271u(-736349016);
            boolean zMo12203Q = ((458752 & i15) == 131072) | interfaceC3048aMo12172C.mo12203Q(flightsTravelerTabsFragment) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: f42.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C26385x.m78416a0(function1, flightsTravelerTabsFragment, tracking, str, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C77709h.m243744b(abstractC77708g, listM78275d, modifierM15206a, interfaceC53449i1, (Function1) objMo12199O, interfaceC3048aMo12172C, AbstractC77708g.f316982e | ((i15 << 3) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78418b0(flightsTravelerTabsFragment, list, interfaceC53449i1, str, modifier, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m78416a0(Function1 function1, FlightsTravelerTabsFragment flightsTravelerTabsFragment, InterfaceC74590v interfaceC74590v, String str, int i14) {
        function1.invoke(Integer.valueOf(i14));
        FlightsTravelerTabsFragment.Tab tab = (FlightsTravelerTabsFragment.Tab) CollectionsKt.m123365x0(flightsTravelerTabsFragment.m206639b(), i14);
        if (tab != null) {
            C21259g.m62428p(tab, interfaceC74590v, str, "Product Details");
        }
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m78418b0(FlightsTravelerTabsFragment flightsTravelerTabsFragment, List list, InterfaceC53449i1 interfaceC53449i1, String str, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78414Z(flightsTravelerTabsFragment, list, interfaceC53449i1, str, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m78443u(Modifier modifier, @NotNull final AbstractC26353g0 viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1340906084);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(viewModel) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1340906084, i18, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.FlightsSeatSelectionWithAccessibilityToast (SeatDetailsSuccess.kt:487)");
            }
            interfaceC3048aMo12172C.mo12271u(-1435583138);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            final InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(viewModel.mo78313z3(), null, null, null, null, interfaceC3048aMo12172C, 48, 14);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-715165052);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242494b);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: f42.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C26385x.m78445w(interfaceC53426d3M242494b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18467w0.m46480b(C77028m.m241498f(companion3, false, (Function1) objMo12199O3, 1, null), c2749h3, EnumC68193r.f272842d, interfaceC3048aMo12172C, 432, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            Pair<Long, SeatSelectionToastData> pairM78444v = m78444v(interfaceC53426d3M242494b);
            SeatSelectionToastData seatSelectionToastDataM122971f = pairM78444v != null ? pairM78444v.m122971f() : null;
            if (seatSelectionToastDataM122971f != null) {
                interfaceC3048a2.mo12271u(-1435565934);
                if (seatSelectionToastDataM122971f.getToastMessage().length() > 0) {
                    interfaceC3048a2.mo12271u(-715154186);
                    boolean zMo12268t2 = interfaceC3048a2.mo12268t(seatSelectionToastDataM122971f);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new a(c2749h3, seatSelectionToastDataM122971f, null);
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC84046b2 interfaceC84046b2M264625d = C84086k.m264625d(coroutineScope, null, null, (Function2) objMo12199O4, 3, null);
                    interfaceC3048a2.mo12271u(-715150726);
                    boolean z14 = (i18 & 112) == 32;
                    Object objMo12199O5 = interfaceC3048a2.mo12199O();
                    if (z14 || objMo12199O5 == companion.m12453a()) {
                        objMo12199O5 = new Function1() { // from class: f42.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C26385x.m78446x(viewModel, (Throwable) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O5);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC84046b2M264625d.mo264438x((Function1) objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78447y(modifier3, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Pair<Long, SeatSelectionToastData> m78444v(InterfaceC53426d3<Pair<Long, SeatSelectionToastData>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: w */
    public static final Unit m78445w(InterfaceC53426d3 interfaceC53426d3, InterfaceC77038w semantics) {
        SeatSelectionToastData seatSelectionToastDataM122971f;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        Pair<Long, SeatSelectionToastData> pairM78444v = m78444v(interfaceC53426d3);
        String toastAccessibility = (pairM78444v == null || (seatSelectionToastDataM122971f = pairM78444v.m122971f()) == null) ? null : seatSelectionToastDataM122971f.getToastAccessibility();
        if (toastAccessibility == null) {
            toastAccessibility = "";
        }
        C77035t.m241632d0(semantics, toastAccessibility);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m78446x(AbstractC26353g0 abstractC26353g0, Throwable th4) {
        abstractC26353g0.mo78300S1();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m78447y(Modifier modifier, AbstractC26353g0 abstractC26353g0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78443u(modifier, abstractC26353g0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m78448z(final C2770l c2770l, final SeatLegendBottomSheetModel seatLegendBottomSheetModel, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32 = function3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(981725305);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c2770l) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(seatLegendBottomSheetModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(981725305, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.LegendFooter (SeatDetailsSuccess.kt:761)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2765k.m10926b(C76975c.m241308e(-1397042806, true, new b(seatLegendBottomSheetModel, coroutineScope, c2770l), interfaceC3048aMo12172C, 54), null, c2770l, null, null, null, 0, false, C2329e.m8722f(c18518c.m48294X3(interfaceC3048aMo12172C, i16), c18518c.m48294X3(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), 0.0f, 0L, 0L, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0L, 0L, function3, interfaceC3048a2, ((i15 << 6) & 896) | 6, (i15 << 9) & 458752, 28410);
            function32 = function3;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f42.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26385x.m78389A(c2770l, seatLegendBottomSheetModel, function32, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
