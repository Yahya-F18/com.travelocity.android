package z22;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.platform.C3519q2;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p226f1.C26248j;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import w22.SeatConfirmedDetails;

/* compiled from: FlightsSeatMap.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001as\u0010 \u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b \u0010!\u001a#\u0010&\u001a\u00020%2\b\b\u0002\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0001¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lz22/x;", "data", "", "isFISSteppedEnabled", "Lkotlin/Function1;", "", "", "onSeatButtonClicked", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lz22/x;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lz22/j0;", "cabinDimensionDetails", "", "startX", "seatMapHorizontalPadding", "cabinWidth", "j", "(Landroidx/compose/ui/Modifier;Lz22/j0;FZFFLandroidx/compose/runtime/a;II)V", "Lz22/r0;", "seatMapOutlineData", "l", "(Landroidx/compose/ui/Modifier;FLz22/r0;ZLandroidx/compose/runtime/a;I)V", "", "Lz22/u0;", "seatMapRows", "Lw22/i1;", "seatConfirmedDetails", "seatSelected", "cabinClassName", "seatCellTravelerLabel", "h", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "initial", Element.JSON_PROPERTY_KEY, "Landroidx/compose/foundation/ScrollState;", "o", "(ILjava/lang/Integer;Landroidx/compose/runtime/a;II)Landroidx/compose/foundation/ScrollState;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z22.d0 */
/* loaded from: classes19.dex */
public final class C86652d0 {

    /* compiled from: FlightsSeatMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z22.d0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ScrollState f357592d;

        /* renamed from: e */
        public final /* synthetic */ long f357593e;

        /* renamed from: f */
        public final /* synthetic */ ScrollState f357594f;

        /* renamed from: g */
        public final /* synthetic */ boolean f357595g;

        /* renamed from: h */
        public final /* synthetic */ float f357596h;

        /* renamed from: i */
        public final /* synthetic */ boolean f357597i;

        /* renamed from: j */
        public final /* synthetic */ FlightsSeatMapData f357598j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f357599k;

        /* renamed from: l */
        public final /* synthetic */ float f357600l;

        /* renamed from: m */
        public final /* synthetic */ float f357601m;

        /* renamed from: n */
        public final /* synthetic */ float f357602n;

        /* renamed from: o */
        public final /* synthetic */ Function1<String, Unit> f357603o;

        /* compiled from: FlightsSeatMap.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: z22.d0$a$a, reason: collision with other inner class name */
        public static final class C90351a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3668j.VerticalAnchor f357604d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC3668j.VerticalAnchor f357605e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC3668j.HorizontalAnchor f357606f;

            public C90351a(AbstractC3668j.VerticalAnchor verticalAnchor, AbstractC3668j.VerticalAnchor verticalAnchor2, AbstractC3668j.HorizontalAnchor horizontalAnchor) {
                this.f357604d = verticalAnchor;
                this.f357605e = verticalAnchor2;
                this.f357606f = horizontalAnchor;
            }

            /* renamed from: a */
            public final void m272026a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f357604d, 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f357605e, 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f357606f, 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m272026a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: FlightsSeatMap.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: z22.d0$a$b */
        public static final class b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f357607d;

            public b(C3662g c3662g) {
                this.f357607d = c3662g;
            }

            /* renamed from: a */
            public final void m272027a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f357607d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f357607d.getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f357607d.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f357607d.getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m272027a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: z22.d0$a$c */
        public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f357608d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3673l0 c3673l0) {
                super(1);
                this.f357608d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f357608d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: z22.d0$a$d */
        public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f357609d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f357610e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f357611f;

            /* renamed from: g */
            public final /* synthetic */ float f357612g;

            /* renamed from: h */
            public final /* synthetic */ boolean f357613h;

            /* renamed from: i */
            public final /* synthetic */ FlightsSeatMapData f357614i;

            /* renamed from: j */
            public final /* synthetic */ Modifier f357615j;

            /* renamed from: k */
            public final /* synthetic */ float f357616k;

            /* renamed from: l */
            public final /* synthetic */ float f357617l;

            /* renamed from: m */
            public final /* synthetic */ float f357618m;

            /* renamed from: n */
            public final /* synthetic */ Function1 f357619n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, float f14, boolean z14, FlightsSeatMapData flightsSeatMapData, Modifier modifier, float f15, float f16, float f17, Function1 function1) {
                super(2);
                this.f357610e = constraintLayoutScope;
                this.f357611f = function0;
                this.f357612g = f14;
                this.f357613h = z14;
                this.f357614i = flightsSeatMapData;
                this.f357615j = modifier;
                this.f357616k = f15;
                this.f357617l = f16;
                this.f357618m = f17;
                this.f357619n = function1;
                this.f357609d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f357610e.getHelpersHashCode();
                this.f357610e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f357610e;
                interfaceC3048a.mo12271u(-1157145346);
                AbstractC3668j.VerticalAnchor verticalAnchorM15676e = constraintLayoutScope.m15676e(C42759h.m134762p(this.f357612g));
                AbstractC3668j.VerticalAnchor verticalAnchorM15674c = constraintLayoutScope.m15674c(C42759h.m134762p(this.f357612g));
                AbstractC3668j.HorizontalAnchor horizontalAnchorM15673b = constraintLayoutScope.m15673b(C42759h.m134762p(C86688v0.m272165l(this.f357613h) * 2));
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                SeatMapCabinDetails cabinDimensionDetails = this.f357614i.getSeatMapResult().getCabinDimensionDetails();
                Modifier modifier = this.f357615j;
                interfaceC3048a.mo12271u(-1838420464);
                boolean zMo12268t = interfaceC3048a.mo12268t(verticalAnchorM15676e) | interfaceC3048a.mo12268t(verticalAnchorM15674c) | interfaceC3048a.mo12268t(horizontalAnchorM15673b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90351a(verticalAnchorM15676e, verticalAnchorM15674c, horizontalAnchorM15673b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C86652d0.m272019j(constraintLayoutScope.m15580o(modifier, c3662gM15583a, (Function1) objMo12199O), cabinDimensionDetails, this.f357616k, this.f357613h, this.f357617l, this.f357618m, interfaceC3048a, 0, 0);
                String cabinClassName = this.f357614i.getCabinClassName();
                List<SeatMapRow> listM272152e = this.f357614i.getSeatMapResult().m272152e();
                List<SeatConfirmedDetails> listM272184c = this.f357614i.m272184c();
                String seatSelected = this.f357614i.getSeatSelected();
                List<String> listM272183b = this.f357614i.m272183b();
                Modifier modifier2 = this.f357615j;
                interfaceC3048a.mo12271u(-1838396522);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C86652d0.m272017h(constraintLayoutScope.m15580o(modifier2, c3662gM15584b, (Function1) objMo12199O2), listM272152e, listM272184c, this.f357613h, seatSelected, cabinClassName, listM272183b, this.f357619n, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
                if (this.f357610e.getHelpersHashCode() != helpersHashCode) {
                    this.f357611f.invoke();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(ScrollState scrollState, long j14, ScrollState scrollState2, boolean z14, float f14, boolean z15, FlightsSeatMapData flightsSeatMapData, Modifier modifier, float f15, float f16, float f17, Function1<? super String, Unit> function1) {
            this.f357592d = scrollState;
            this.f357593e = j14;
            this.f357594f = scrollState2;
            this.f357595g = z14;
            this.f357596h = f14;
            this.f357597i = z15;
            this.f357598j = flightsSeatMapData;
            this.f357599k = modifier;
            this.f357600l = f15;
            this.f357601m = f16;
            this.f357602n = f17;
            this.f357603o = function1;
        }

        /* renamed from: a */
        public final void m272025a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1797974699, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.FlightsSeatMap.<anonymous> (FlightsSeatMap.kt:68)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(ScrollKt.m6663b(C1882e.m6778d(ScrollKt.m6667f(Modifier.INSTANCE, this.f357592d, false, null, false, 14, null), this.f357593e, null, 2, null), this.f357594f, this.f357595g, null, false, 12, null), 0.0f, 1, null);
            float f14 = this.f357596h;
            boolean z14 = this.f357597i;
            FlightsSeatMapData flightsSeatMapData = this.f357598j;
            Modifier modifier = this.f357599k;
            float f15 = this.f357600l;
            float f16 = this.f357601m;
            float f17 = this.f357602n;
            Function1<String, Unit> function1 = this.f357603o;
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
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new c(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new d(constraintLayoutScope, 0, pairM15574j.m122968b(), f14, z14, flightsSeatMapData, modifier, f15, f16, f17, function1)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272025a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272015f(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final z22.FlightsSeatMapData r21, boolean r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z22.C86652d0.m272015f(androidx.compose.ui.Modifier, z22.x, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m272016g(Modifier modifier, FlightsSeatMapData flightsSeatMapData, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272015f(modifier, flightsSeatMapData, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272017h(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final java.util.List<z22.SeatMapRow> r24, @org.jetbrains.annotations.NotNull final java.util.List<w22.SeatConfirmedDetails> r25, final boolean r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, final java.lang.String r28, java.util.List<java.lang.String> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z22.C86652d0.m272017h(androidx.compose.ui.Modifier, java.util.List, java.util.List, boolean, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m272018i(Modifier modifier, List list, List list2, boolean z14, String str, String str2, List list3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m272017h(modifier, list, list2, z14, str, str2, list3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m272019j(Modifier modifier, @NotNull final SeatMapCabinDetails cabinDimensionDetails, final float f14, final boolean z14, final float f15, final float f16, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        float f17;
        boolean z15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(cabinDimensionDetails, "cabinDimensionDetails");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1591986358);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(cabinDimensionDetails) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            f17 = f14;
        } else {
            f17 = f14;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12277w(f17) ? 256 : 128;
            }
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            z15 = z14;
        } else {
            z15 = z14;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
            }
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f16) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1591986358, i16, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.SeatMapCabinLayout (FlightsSeatMap.kt:122)");
            }
            interfaceC3048aMo12172C.mo12271u(1838025354);
            boolean z16 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C86688v0.m272158e(f15, f16, cabinDimensionDetails);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m272021l(modifier3, f17, (SeatMapOutlineData) objMo12199O, z15, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112) | (i16 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z22.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86652d0.m272020k(modifier2, cabinDimensionDetails, f14, z14, f15, f16, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m272020k(Modifier modifier, SeatMapCabinDetails seatMapCabinDetails, float f14, boolean z14, float f15, float f16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272019j(modifier, seatMapCabinDetails, f14, z14, f15, f16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m272021l(@NotNull final Modifier modifier, final float f14, @NotNull final SeatMapOutlineData seatMapOutlineData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(seatMapOutlineData, "seatMapOutlineData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(318831864);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(seatMapOutlineData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        } else {
            z15 = z14;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(318831864, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.SeatMapOutline (FlightsSeatMap.kt:137)");
            }
            C18516a c18516a = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            final long jM47096Nn = c18516a.m47096Nn(interfaceC3048aMo12172C, i17);
            final float fM48238Q3 = C18518c.f60317a.m48238Q3(interfaceC3048aMo12172C, C18518c.f60318b);
            final long jM47122On = c18516a.m47122On(interfaceC3048aMo12172C, i17);
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(C3519q2.m15206a(modifier, "Seat Map Canvas"), C42759h.m134762p(seatMapOutlineData.getTotalCanvasWidth())), C42759h.m134762p(seatMapOutlineData.getTotalCanvasHeight()));
            interfaceC3048aMo12172C.mo12271u(1060804039);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(seatMapOutlineData) | interfaceC3048aMo12172C.mo12286z(jM47096Nn) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12286z(jM47122On) | interfaceC3048aMo12172C.mo12277w(fM48238Q3);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final boolean z16 = z15;
                modifier2 = modifierM7574i;
                i16 = 0;
                Function1 function1 = new Function1() { // from class: z22.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86652d0.m272022m(jM47096Nn, z16, jM47122On, fM48238Q3, f14, seatMapOutlineData, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            } else {
                modifier2 = modifierM7574i;
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C1965l.m7193a(modifier2, (Function1) objMo12199O, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z22.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86652d0.m272023n(modifier, f14, seatMapOutlineData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m272022m(long j14, boolean z14, long j15, float f14, float f15, SeatMapOutlineData seatMapOutlineData, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        interfaceC3195l1M13537a.reset();
        interfaceC3195l1M13537a.mo13464a(Canvas.mo6765w1(C42759h.m134762p(f15)), Canvas.mo6765w1(C42759h.m134762p(0.0f)));
        for (SeatMapPoints seatMapPoints : seatMapOutlineData.m272143a()) {
            interfaceC3195l1M13537a.mo13465b(Canvas.mo6765w1(C42759h.m134762p(seatMapPoints.getX())), Canvas.mo6765w1(C42759h.m134762p(seatMapPoints.getY())));
        }
        interfaceC3195l1M13537a.close();
        InterfaceC26244f.m77891r1(Canvas, interfaceC3195l1M13537a, j14, 0.0f, C26248j.f95199a, null, 0, 52, null);
        if (!z14) {
            InterfaceC26244f.m77891r1(Canvas, interfaceC3195l1M13537a, j15, 0.0f, new Stroke(f14, 0.0f, C3180h2.INSTANCE.m13360b(), 0, null, 26, null), null, 0, 52, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m272023n(Modifier modifier, float f14, SeatMapOutlineData seatMapOutlineData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272021l(modifier, f14, seatMapOutlineData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: o */
    public static final ScrollState m272024o(int i14, Integer num, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        String string;
        interfaceC3048a.mo12271u(-157172527);
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-157172527, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.seatmap.rememberSeatMapScrollState (FlightsSeatMap.kt:221)");
        }
        if (num == null || (string = num.toString()) == null) {
            string = "scroll_key";
        }
        interfaceC3048a.mo12271u(-651042771);
        boolean zMo12268t = interfaceC3048a.mo12268t(string);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new ScrollState(i14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        ScrollState scrollState = (ScrollState) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return scrollState;
    }
}
