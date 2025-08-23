package w22;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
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
import as.EGDSTextIconListFragment;
import as.EGDSTextStandardListItemFragment;
import as.EGDSUnorderedListFragment;
import as.FlightAmenitiesFragment;
import as.FlightsDialogSpannableToolbarFragment;
import as.FlightsExpandableBottomSheetFragment;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import as.FlightsSeatCarouselFragment;
import as.FlightsSeatFeaturesFragment;
import as.ImageFragment;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.C18444n;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ic3.EnumC34049a;
import ik3.C34874g;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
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
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import o62.C57030a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p415lq.ClientSideAnalyticsFragment;
import p607t1.C71323b;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import qq1.C62934o;
import qr1.C62963h;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import s72.C68031g;
import s72.C68042r;
import sa3.EnumC68130c;
import sa3.EnumC68134g;
import sa3.InterfaceC68132e;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uc3.AbstractC75455g;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListItem;
import xa3.C81911b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82433c;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import z22.C86660h0;
import z22.SeatDetailsError;

/* compiled from: FlightsSeatDetailsLoaded.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\n\u001a\u00060\bj\u0002`\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u001a\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001d\u001a\u00020\r2\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aI\u0010 \u001a\u00020\r2\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b \u0010!\u001a%\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b#\u0010$\u001a9\u0010'\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b'\u0010(\u001a#\u0010-\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.\u001a-\u00102\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010/\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0017H\u0003¢\u0006\u0004\b2\u00103\u001a\u0017\u00104\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b4\u00105\u001a\u001d\u00107\u001a\u00020\r2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007¢\u0006\u0004\b7\u00108\u001a%\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0003¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lyr/a$b;", "state", "", "isExpanded", "Liz2/c;", "forceRefresh", "Lro/b$p;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatCellDetailsLoadingData;", "loadingData", "isFISSteppedEnabled", "Lkotlin/Function0;", "", "onToolbarClick", "r", "(Ln0/d3;ZLiz2/c;Lro/b$p;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lz22/g0;", "seatDetailsEmptyError", "A", "(Lz22/g0;Liz2/c;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "isErrorShown", "", "Las/n2$a;", "carouselContent", "U", "(Landroidx/compose/ui/Modifier;ZLjava/util/List;)Landroidx/compose/ui/Modifier;", "isNewFisEnabled", "O", "(Lro/b$p;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onRetryClick", "L", "(Lro/b$p;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "data", "x", "(Lz22/g0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Las/q0;", "toolbar", "Q", "(ZLas/q0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Las/e0;", "seatAmenities", "Las/b4;", "seatFeatures", "F", "(Las/e0;Las/b4;Landroidx/compose/runtime/a;I)V", "hasSeatFeatures", "Las/o$b;", "seatAmenitiesList", Defaults.ABLY_VERSION_PARAM, "(Las/e0;ZLjava/util/List;Landroidx/compose/runtime/a;I)V", "D", "(Las/b4;Landroidx/compose/runtime/a;I)V", "seatImageList", "H", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Las/b6;", "selectedImage", "J", "(Las/b6;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w22.a0 */
/* loaded from: classes19.dex */
public final class C78713a0 {

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatDetailsLoadedKt$FlightsSeatDetailsLoaded$2$1", m123675f = "FlightsSeatDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w22.a0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f322786d;

        /* renamed from: e */
        public final /* synthetic */ boolean f322787e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f322788f;

        /* renamed from: g */
        public final /* synthetic */ FlightsExpandableBottomSheetFragment f322789g;

        /* renamed from: h */
        public final /* synthetic */ List<ClientSideAnalytics> f322790h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, InterfaceC74590v interfaceC74590v, FlightsExpandableBottomSheetFragment flightsExpandableBottomSheetFragment, List<ClientSideAnalytics> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f322787e = z14;
            this.f322788f = interfaceC74590v;
            this.f322789g = flightsExpandableBottomSheetFragment;
            this.f322790h = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f322787e, this.f322788f, this.f322789g, this.f322790h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlightsExpandableBottomSheetFragment.CollapseAnalytics collapseAnalytics;
            FlightsExpandableBottomSheetFragment.ExpandAnalytics expandAnalytics;
            C23268a.m68194g();
            if (this.f322786d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f322787e) {
                InterfaceC74590v interfaceC74590v = this.f322788f;
                FlightsExpandableBottomSheetFragment flightsExpandableBottomSheetFragment = this.f322789g;
                C68042r.m213549l(interfaceC74590v, (flightsExpandableBottomSheetFragment == null || (expandAnalytics = flightsExpandableBottomSheetFragment.getExpandAnalytics()) == null) ? null : C86660h0.m272055r(expandAnalytics));
            } else {
                InterfaceC74590v interfaceC74590v2 = this.f322788f;
                FlightsExpandableBottomSheetFragment flightsExpandableBottomSheetFragment2 = this.f322789g;
                C68042r.m213549l(interfaceC74590v2, (flightsExpandableBottomSheetFragment2 == null || (collapseAnalytics = flightsExpandableBottomSheetFragment2.getCollapseAnalytics()) == null) ? null : C86660h0.m272054q(collapseAnalytics));
            }
            List<ClientSideAnalytics> list = this.f322790h;
            List<ClientSideAnalytics> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                list = null;
            }
            if (list != null) {
                InterfaceC74590v interfaceC74590v3 = this.f322788f;
                for (ClientSideAnalytics clientSideAnalytics : list) {
                    C68042r.m213549l(interfaceC74590v3, clientSideAnalytics != null ? ClientSideAnalytics.m120728b(clientSideAnalytics, null, null, vr0.f205001h, 3, null) : null);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w22.a0$b */
    public static final class b implements Function3<InterfaceC68132e, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTextIconListFragment.ListItem> f322791d;

        public b(List<EGDSTextIconListFragment.ListItem> list) {
            this.f322791d = list;
        }

        /* renamed from: a */
        public final void m247167a(InterfaceC68132e EGDSFlexBox, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSFlexBox, "$this$EGDSFlexBox");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1998172925, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatAmenities.<anonymous> (FlightsSeatDetailsLoaded.kt:474)");
            }
            List<EGDSTextIconListFragment.ListItem> list = this.f322791d;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (EGDSTextIconListFragment.ListItem listItem : list) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                C62934o.m195910c(null, new EgdsIconText(C86660h0.m272045h(listItem.getIcon().getFlightsIconFragment()), listItem.getText(), ""), 0.0f, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048a2, AbstractC52073a.b.f208126f << 9, 5);
                arrayList.add(Unit.f159932a);
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC68132e interfaceC68132e, InterfaceC3048a interfaceC3048a, Integer num) {
            m247167a(interfaceC68132e, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatDetailsLoadedKt$SeatDetailsError$1$1", m123675f = "FlightsSeatDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w22.a0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f322792d;

        /* renamed from: e */
        public final /* synthetic */ SeatDetailsError f322793e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f322794f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SeatDetailsError seatDetailsError, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f322793e = seatDetailsError;
            this.f322794f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f322793e, this.f322794f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f322792d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<ClientSideAnalytics> listM272033a = this.f322793e.m272033a();
            List<ClientSideAnalytics> list = listM272033a;
            if (list == null || list.isEmpty()) {
                listM272033a = null;
            }
            if (listM272033a != null) {
                InterfaceC74590v interfaceC74590v = this.f322794f;
                Iterator<T> it = listM272033a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, (ClientSideAnalytics) it.next());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatDetailsLoadedKt$SeatDetailsFeaturesAmenities$1$1", m123675f = "FlightsSeatDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w22.a0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f322795d;

        /* renamed from: e */
        public final /* synthetic */ FlightsSeatFeaturesFragment f322796e;

        /* renamed from: f */
        public final /* synthetic */ FlightAmenitiesFragment f322797f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f322798g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FlightsSeatFeaturesFragment flightsSeatFeaturesFragment, FlightAmenitiesFragment flightAmenitiesFragment, InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f322796e = flightsSeatFeaturesFragment;
            this.f322797f = flightAmenitiesFragment;
            this.f322798g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f322796e, this.f322797f, this.f322798g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<FlightAmenitiesFragment.DisplayAnalytic> listM24379b;
            List<FlightsSeatFeaturesFragment.DisplayAnalytic> listM24317a;
            C23268a.m68194g();
            if (this.f322795d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsSeatFeaturesFragment flightsSeatFeaturesFragment = this.f322796e;
            if (flightsSeatFeaturesFragment != null && (listM24317a = flightsSeatFeaturesFragment.m24317a()) != null) {
                if (listM24317a.isEmpty()) {
                    listM24317a = null;
                }
                if (listM24317a != null) {
                    List<FlightsSeatFeaturesFragment.DisplayAnalytic> list = listM24317a;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C57030a.m177845e(((FlightsSeatFeaturesFragment.DisplayAnalytic) it.next()).getClientSideAnalyticsFragment(), vr0.f205001h));
                    }
                    InterfaceC74590v interfaceC74590v = this.f322798g;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        C68042r.m213549l(interfaceC74590v, (ClientSideAnalytics) it4.next());
                        arrayList2.add(Unit.f159932a);
                    }
                }
            }
            FlightAmenitiesFragment flightAmenitiesFragment = this.f322797f;
            if (flightAmenitiesFragment != null && (listM24379b = flightAmenitiesFragment.m24379b()) != null) {
                List<FlightAmenitiesFragment.DisplayAnalytic> list2 = listM24379b.isEmpty() ? null : listM24379b;
                if (list2 != null) {
                    List<FlightAmenitiesFragment.DisplayAnalytic> list3 = list2;
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator<T> it5 = list3.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(C57030a.m177845e(((FlightAmenitiesFragment.DisplayAnalytic) it5.next()).getClientSideAnalyticsFragment(), vr0.f205001h));
                    }
                    InterfaceC74590v interfaceC74590v2 = this.f322798g;
                    ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList3, 10));
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        C68042r.m213549l(interfaceC74590v2, (ClientSideAnalytics) it6.next());
                        arrayList4.add(Unit.f159932a);
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.a0$e */
    public static final class e implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<FlightsSeatCarouselFragment.Item> f322799d;

        /* compiled from: FlightsSeatDetailsLoaded.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.a0$e$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ImageFragment f322800d;

            /* renamed from: e */
            public final /* synthetic */ List<FlightsSeatCarouselFragment.Item> f322801e;

            public a(ImageFragment imageFragment, List<FlightsSeatCarouselFragment.Item> list) {
                this.f322800d = imageFragment;
                this.f322801e = list;
            }

            /* renamed from: a */
            public final void m247169a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-595073845, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsImageCarousel.<anonymous>.<anonymous>.<anonymous> (FlightsSeatDetailsLoaded.kt:526)");
                }
                C78713a0.m247129J(this.f322800d, this.f322801e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m247169a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: FlightsSeatDetailsLoaded.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.a0$e$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f322802d;

            /* renamed from: e */
            public final /* synthetic */ ImageFragment f322803e;

            public b(String str, ImageFragment imageFragment) {
                this.f322802d = str;
                this.f322803e = imageFragment;
            }

            /* renamed from: a */
            public final void m247170a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(282949949, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsImageCarousel.<anonymous>.<anonymous>.<anonymous> (FlightsSeatDetailsLoaded.kt:530)");
                }
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                C18399a0.m45666b(new AbstractC62206h.Remote(this.f322802d, false, null, false, 14, null), modifierM7573h, this.f322803e.getDescription(), new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247570g, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a, 1597488, 0, 8096);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m247170a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public e(List<FlightsSeatCarouselFragment.Item> list) {
            this.f322799d = list;
        }

        /* renamed from: a */
        public final void m247168a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1219819703, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsImageCarousel.<anonymous> (FlightsSeatDetailsLoaded.kt:521)");
            }
            FlightsSeatCarouselFragment.OnEGDSMediaCarouselItem onEGDSMediaCarouselItem = this.f322799d.get(i14).getOnEGDSMediaCarouselItem();
            ImageFragment imageFragmentM272046i = onEGDSMediaCarouselItem != null ? C86660h0.m272046i(onEGDSMediaCarouselItem) : null;
            String url = imageFragmentM272046i != null ? imageFragmentM272046i.getUrl() : null;
            if (url != null) {
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(-595073845, true, new a(imageFragmentM272046i, this.f322799d), interfaceC3048a, 54))), null, C76975c.m241308e(282949949, true, new b(url, imageFragmentM272046i), interfaceC3048a, 54), interfaceC3048a, AbstractC6422c.a.f33425b | 384, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m247168a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.a0$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f322804d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C3673l0 c3673l0) {
            super(1);
            this.f322804d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f322804d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w22.a0$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f322805d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f322806e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f322807f;

        /* renamed from: g */
        public final /* synthetic */ ImageFragment f322808g;

        /* renamed from: h */
        public final /* synthetic */ List f322809h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, ImageFragment imageFragment, List list) {
            super(2);
            this.f322806e = constraintLayoutScope;
            this.f322807f = function0;
            this.f322808g = imageFragment;
            this.f322809h = list;
            this.f322805d = i14;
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
            int helpersHashCode = this.f322806e.getHelpersHashCode();
            this.f322806e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f322806e;
            interfaceC3048a.mo12271u(-1408404494);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            String description = this.f322808g.getDescription();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, EnumC52075c.f208141l, C33519j.INSTANCE.m99530f(), null, 9, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(93125569);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(description, cVar, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            List list = this.f322809h;
            if (list.size() <= 1) {
                list = null;
            }
            String strValueOf = list != null ? String.valueOf(this.f322809h.size() - 1) : null;
            interfaceC3048a.mo12271u(93139171);
            if (strValueOf != null) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Overlay(EnumC82438h.f340253g), new AbstractC82436f.Leading(C18515R.drawable.icon__photo_library, null, 2, null), strValueOf, true, false, false, null, 112, null);
                interfaceC3048a.mo12271u(-968414947);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = i.f322811d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-968411818);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = j.f322812d;
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3), null, interfaceC3048a, 48, 8);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f322806e.getHelpersHashCode() != helpersHashCode) {
                this.f322807f.invoke();
            }
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.a0$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f322810d;

        public h(C3662g c3662g) {
            this.f322810d = c3662g;
        }

        /* renamed from: a */
        public final void m247171a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f322810d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m247171a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.a0$j */
    public static final class j implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final j f322812d = new j();

        /* renamed from: a */
        public final void m247173a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m247173a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatDetailsLoadedKt$SeatDetailsLoadedError$1$1$1", m123675f = "FlightsSeatDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w22.a0$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f322813d;

        /* renamed from: e */
        public final /* synthetic */ AndroidFlightsAncillarySummaryLoadingQuery.Error f322814e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f322815f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(AndroidFlightsAncillarySummaryLoadingQuery.Error error, InterfaceC74590v interfaceC74590v, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f322814e = error;
            this.f322815f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f322814e, this.f322815f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f322813d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic> listM206122a = this.f322814e.getOnFlightsSeatAncillaryMediaContentError().m206122a();
            List<AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic> list = listM206122a;
            if (list == null || list.isEmpty()) {
                listM206122a = null;
            }
            if (listM206122a != null) {
                List<AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic> list2 = listM206122a;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic) it.next()).getClientSideAnalyticsFragment());
                }
                InterfaceC74590v interfaceC74590v = this.f322815f;
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C57030a.m177845e((ClientSideAnalyticsFragment) it4.next(), vr0.f205001h));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatDetailsLoadedKt$SeatDetailsLoadingSkeleton$1$1", m123675f = "FlightsSeatDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.a0$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f322816d;

        /* renamed from: e */
        public final /* synthetic */ boolean f322817e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f322818f;

        /* renamed from: g */
        public final /* synthetic */ FlightsExpandableBottomSheetFragment f322819g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z14, InterfaceC74590v interfaceC74590v, FlightsExpandableBottomSheetFragment flightsExpandableBottomSheetFragment, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f322817e = z14;
            this.f322818f = interfaceC74590v;
            this.f322819g = flightsExpandableBottomSheetFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f322817e, this.f322818f, this.f322819g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlightsExpandableBottomSheetFragment.CollapseAnalytics collapseAnalytics;
            FlightsExpandableBottomSheetFragment.ExpandAnalytics expandAnalytics;
            C23268a.m68194g();
            if (this.f322816d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideAnalytics clientSideAnalyticsM272054q = null;
            if (this.f322817e) {
                InterfaceC74590v interfaceC74590v = this.f322818f;
                FlightsExpandableBottomSheetFragment flightsExpandableBottomSheetFragment = this.f322819g;
                if (flightsExpandableBottomSheetFragment != null && (expandAnalytics = flightsExpandableBottomSheetFragment.getExpandAnalytics()) != null) {
                    clientSideAnalyticsM272054q = C86660h0.m272055r(expandAnalytics);
                }
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM272054q);
            } else {
                InterfaceC74590v interfaceC74590v2 = this.f322818f;
                FlightsExpandableBottomSheetFragment flightsExpandableBottomSheetFragment2 = this.f322819g;
                if (flightsExpandableBottomSheetFragment2 != null && (collapseAnalytics = flightsExpandableBottomSheetFragment2.getCollapseAnalytics()) != null) {
                    clientSideAnalyticsM272054q = C86660h0.m272054q(collapseAnalytics);
                }
                C68042r.m213549l(interfaceC74590v2, clientSideAnalyticsM272054q);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m247120A(final SeatDetailsError seatDetailsError, final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-216516023);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(seatDetailsError) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-216516023, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsErrorContainer (FlightsSeatDetailsLoaded.kt:189)");
            }
            if (seatDetailsError != null) {
                interfaceC3048aMo12172C.mo12271u(535827159);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: w22.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C78713a0.m247121B(interfaceC35841c);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m247164x(seatDetailsError, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78713a0.m247122C(seatDetailsError, interfaceC35841c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m247121B(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m247122C(SeatDetailsError seatDetailsError, InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247120A(seatDetailsError, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m247123D(final FlightsSeatFeaturesFragment flightsSeatFeaturesFragment, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        EGDSUnorderedListFragment eGDSUnorderedListFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-755368280);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsSeatFeaturesFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-755368280, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsFeatures (FlightsSeatDetailsLoaded.kt:488)");
            }
            List listM123527n = null;
            C62931l.m195906b(null, new EgdsHeading(flightsSeatFeaturesFragment.getTitle().getEGDSSpannableTextFragment().getText(), um0.f202306m), null, null, 0, interfaceC3048aMo12172C, 0, 29);
            FlightsSeatFeaturesFragment.Features features = flightsSeatFeaturesFragment.getFeatures();
            List<EGDSUnorderedListFragment.ListItem> listM24289a = (features == null || (eGDSUnorderedListFragment = features.getEGDSUnorderedListFragment()) == null) ? null : eGDSUnorderedListFragment.m24289a();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            AbstractC75457i.List3 list3 = new AbstractC75457i.List3(false, 1, null);
            if (listM24289a != null) {
                List<EGDSUnorderedListFragment.ListItem> list = listM24289a;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    EGDSTextStandardListItemFragment eGDSTextStandardListItemFragment = ((EGDSUnorderedListFragment.ListItem) it.next()).getEGDSTextListItemFragment().getEGDSTextStandardListItemFragment();
                    String text = eGDSTextStandardListItemFragment != null ? eGDSTextStandardListItemFragment.getText() : null;
                    if (text == null) {
                        text = "";
                    }
                    arrayList.add(new EGDSListItem(text, AbstractC75455g.e.f305540a));
                }
                listM123527n = arrayList;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            C18412c0.m45799e(list3, new AbstractC75458j.a(listM123527n), modifierM7352o, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78713a0.m247124E(flightsSeatFeaturesFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m247124E(FlightsSeatFeaturesFragment flightsSeatFeaturesFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m247123D(flightsSeatFeaturesFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m247125F(final FlightAmenitiesFragment flightAmenitiesFragment, final FlightsSeatFeaturesFragment flightsSeatFeaturesFragment, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        List<EGDSUnorderedListFragment.ListItem> listM24289a;
        FlightAmenitiesFragment.Amenities amenities;
        EGDSTextIconListFragment eGDSTextIconListFragment;
        List<EGDSTextIconListFragment.ListItem> listM24680b;
        FlightsSeatFeaturesFragment.Features features;
        EGDSUnorderedListFragment eGDSUnorderedListFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1480388238);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightAmenitiesFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsSeatFeaturesFragment) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1480388238, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsFeaturesAmenities (FlightsSeatDetailsLoaded.kt:402)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(1626664863);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightsSeatFeaturesFragment) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(flightAmenitiesFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            List<EGDSTextIconListFragment.ListItem> list = null;
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(flightsSeatFeaturesFragment, flightAmenitiesFragment, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16)), "SeatDetailsFeaturesAmenities");
            boolean z14 = false;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            if (flightsSeatFeaturesFragment == null || (features = flightsSeatFeaturesFragment.getFeatures()) == null || (eGDSUnorderedListFragment = features.getEGDSUnorderedListFragment()) == null || (listM24289a = eGDSUnorderedListFragment.m24289a()) == null || listM24289a.isEmpty()) {
                listM24289a = null;
            }
            interfaceC3048aMo12172C.mo12271u(2047015205);
            if (listM24289a != null) {
                m247123D(flightsSeatFeaturesFragment, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                z14 = true;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (flightAmenitiesFragment != null && (amenities = flightAmenitiesFragment.getAmenities()) != null && (eGDSTextIconListFragment = amenities.getEGDSTextIconListFragment()) != null && (listM24680b = eGDSTextIconListFragment.m24680b()) != null && !listM24680b.isEmpty()) {
                list = listM24680b;
            }
            interfaceC3048aMo12172C.mo12271u(2047022289);
            if (list != null) {
                m247162v(flightAmenitiesFragment, z14, list, interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78713a0.m247126G(flightAmenitiesFragment, flightsSeatFeaturesFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m247126G(FlightAmenitiesFragment flightAmenitiesFragment, FlightsSeatFeaturesFragment flightsSeatFeaturesFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m247125F(flightAmenitiesFragment, flightsSeatFeaturesFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m247127H(@NotNull final List<FlightsSeatCarouselFragment.Item> seatImageList, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(seatImageList, "seatImageList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1658531049);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(seatImageList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1658531049, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsImageCarousel (FlightsSeatDetailsLoaded.kt:513)");
            }
            C18444n.m46137e(seatImageList.size(), C3519q2.m15206a(Modifier.INSTANCE, "SeatDetailsImageCarousel"), C34874g.m104334a(0, interfaceC3048aMo12172C, 0, 1), null, EnumC34049a.f129295d, 0.0f, false, false, false, C76975c.m241308e(1219819703, true, new e(seatImageList), interfaceC3048aMo12172C, 54), null, interfaceC3048aMo12172C, 805330992, 0, 1512);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78713a0.m247128I(seatImageList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m247128I(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247127H(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m247129J(final ImageFragment imageFragment, final List<FlightsSeatCarouselFragment.Item> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-439578961);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(imageFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-439578961, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsImageCarouselFooter (FlightsSeatDetailsLoaded.kt:548)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new f(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new g(constraintLayoutScope, 6, pairM15574j.m122968b(), imageFragment, list)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78713a0.m247130K(imageFragment, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m247130K(ImageFragment imageFragment, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247129J(imageFragment, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247131L(final ro.AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading r26, final boolean r27, boolean r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, final kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78713a0.m247131L(ro.b$p, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m247132M(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m247133N(AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, boolean z14, boolean z15, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247131L(onFlightsSeatCellDetailsLoading, z14, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0249  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247134O(ro.AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading r25, final boolean r26, boolean r27, final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78713a0.m247134O(ro.b$p, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m247135P(AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, boolean z14, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247134O(onFlightsSeatCellDetailsLoading, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0159  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247136Q(final boolean r25, final as.FlightsDialogSpannableToolbarFragment r26, boolean r27, final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78713a0.m247136Q(boolean, as.q0, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: R */
    public static final Unit m247137R(boolean z14, InterfaceC74590v interfaceC74590v, FlightsDialogSpannableToolbarFragment.Action action, FlightsDialogSpannableToolbarFragment.Action action2, Function0 function0) {
        if (z14) {
            C68042r.m213549l(interfaceC74590v, action != null ? C86660h0.m272038a(action) : null);
        } else {
            C68042r.m213549l(interfaceC74590v, action2 != null ? C86660h0.m272038a(action2) : null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m247138S(boolean z14, FlightsDialogSpannableToolbarFragment flightsDialogSpannableToolbarFragment, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247136Q(z14, flightsDialogSpannableToolbarFragment, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Modifier m247140U(Modifier modifier, boolean z14, List<FlightsSeatCarouselFragment.Item> list) {
        Modifier modifierM7568c;
        if (z14) {
            return C2043r1.m7568c(modifier, 0.7f);
        }
        if (list != null) {
            if (list.size() <= 1) {
                list = null;
            }
            if (list != null && (modifierM7568c = C2043r1.m7568c(modifier, 0.95f)) != null) {
                return modifierM7568c;
            }
        }
        return modifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011a  */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247158r(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p786yr.AndroidSeatCellDetailsLoadedQuery.Data>> r28, final boolean r29, @org.jetbrains.annotations.NotNull final iz2.InterfaceC35841c r30, @org.jetbrains.annotations.NotNull final ro.AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading r31, boolean r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78713a0.m247158r(n0.d3, boolean, iz2.c, ro.b$p, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m247159s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m247160t(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m247161u(InterfaceC53426d3 interfaceC53426d3, boolean z14, InterfaceC35841c interfaceC35841c, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m247158r(interfaceC53426d3, z14, interfaceC35841c, onFlightsSeatCellDetailsLoading, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m247162v(final FlightAmenitiesFragment flightAmenitiesFragment, final boolean z14, final List<EGDSTextIconListFragment.ListItem> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1090783146);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightAmenitiesFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1090783146, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatAmenities (FlightsSeatDetailsLoaded.kt:453)");
            }
            EgdsHeading egdsHeading = new EgdsHeading(flightAmenitiesFragment.getTitle().getEGDSSpannableTextFragment().getText(), um0.f202306m);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1089843700);
            float fM48120B5 = z14 ? C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b) : C42759h.m134762p(0);
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C1998d1.m7352o(companion, 0.0f, fM48120B5, 0.0f, 0.0f, 13, null), egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 28);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            EGDSFlexBoxKt.m45903a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), null, EnumC68134g.f272530d, EnumC68130c.f272520i, c18518c.m48144E5(interfaceC3048aMo12172C, i16), null, 0.0f, null, C76975c.m241308e(1998172925, true, new b(list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 100666752, 226);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78713a0.m247163w(flightAmenitiesFragment, z14, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m247163w(FlightAmenitiesFragment flightAmenitiesFragment, boolean z14, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247162v(flightAmenitiesFragment, z14, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m247164x(final SeatDetailsError seatDetailsError, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        boolean z14;
        int i16;
        Modifier.Companion companion;
        float f14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1372388437);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(seatDetailsError) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1372388437, i17, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatDetailsError (FlightsSeatDetailsLoaded.kt:294)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(385430375);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(seatDetailsError) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(seatDetailsError, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c2.m48309Z4(interfaceC3048aMo12172C, i18), c18518c2.m48477u5(interfaceC3048aMo12172C, i18), c18518c2.m48309Z4(interfaceC3048aMo12172C, i18), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1170533923);
            FlightsIconFragment iconFragment = seatDetailsError.getIconFragment();
            Integer numM195972m = C62963h.m195972m(iconFragment.getToken(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(1170535556);
            if (numM195972m == null) {
                companion = companion2;
                c18518c = c18518c2;
                i16 = i18;
                z14 = false;
                f14 = 0.0f;
            } else {
                c18518c = c18518c2;
                z14 = false;
                i16 = i18;
                companion = companion2;
                f14 = 0.0f;
                C18470y.m46502c(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), C68031g.m213507b(iconFragment.getSize()), C71323b.m223039a(C18376R.color.accent__1__500, interfaceC3048aMo12172C, 0), null, iconFragment.getDescription(), interfaceC3048aMo12172C, 0, 8);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            EgdsHeading egdsHeading = new EgdsHeading(seatDetailsError.getTitle(), um0.f202304k);
            Modifier.Companion companion4 = companion;
            Modifier modifierM7573h2 = C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 5, null), f14, 1, null);
            C33519j.Companion companion5 = C33519j.INSTANCE;
            C62931l.m195906b(modifierM7573h2, egdsHeading, null, null, companion5.m99525a(), interfaceC3048aMo12172C, 0, 12);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C18465v0.m46468a(seatDetailsError.getMessage(), new AbstractC52073a.b(null, null, companion5.m99525a(), null, 11, null), C2043r1.m7573h(companion4, f14, 1, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            FlightsExperienceActionButtonFragment retryButton = seatDetailsError.getRetryButton();
            interfaceC3048aMo12172C.mo12271u(1170567057);
            if (retryButton != null) {
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, EnumC82433c.f340223e);
                AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
                String primary = retryButton.getPrimary();
                Modifier modifierM7352o2 = C1998d1.m7352o(companion4, 0.0f, c18518c.m48309Z4(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-889403325);
                boolean z15 = (i17 & 112) == 32 ? true : z14;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: w22.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C78713a0.m247165y(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O2, modifierM7352o2, dVar, primary, null, false, false, false, null, interfaceC3048aMo12172C, 3078, 992);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78713a0.m247166z(seatDetailsError, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m247165y(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m247166z(SeatDetailsError seatDetailsError, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247164x(seatDetailsError, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* compiled from: FlightsSeatDetailsLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.a0$i */
    public static final class i implements Function0<Unit> {

        /* renamed from: d */
        public static final i f322811d = new i();

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m247172a();
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m247172a() {
        }
    }
}
