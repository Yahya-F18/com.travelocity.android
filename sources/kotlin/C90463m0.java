package kotlin;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18518c;
import db0.TripsUIPlannedItemCardBadge;
import db0.TripsUIScheduleItemCard;
import db0.TripsUIScheduleItemCardSheet;
import db0.TripsUIScheduleItemContent;
import db0.TripsUIScheduleItemReplayCard;
import db0.TripsUITripScheduleTripItemPrimer;
import e60.TripsUISavedBadge;
import ft2.C28004b;
import gb3.C29279h;
import hw2.C33236w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.Image;
import ke.UisPrimeClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90463m0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p60.TripsUIExternalRating;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import rt2.C65974h;
import t50.TripsUIButton;
import t50.TripsUISheetToolbar;
import t50.TripsUITertiaryButton;
import xb3.AbstractC82436f;
import xb3.EnumC82433c;
import xb3.EnumC82438h;
import za3.C87004d;

/* compiled from: SelectPlanBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\t\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0012\u001a\u001f\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0017\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0018\u0010\u0014\u001a!\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u0012\u001a\u0013\u0010\u001b\u001a\u00020\r*\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\r*\u00020\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismiss", "Ldb0/u1;", "scheduleTripItemPrimer", "Lcq1/j;", "bottomSheetDialogHelper", "Lt50/g4;", "toolbar", "B", "(Lkotlin/jvm/functions/Function0;Ldb0/u1;Lcq1/j;Lt50/g4;Landroidx/compose/runtime/a;II)V", "T", "(Lcq1/j;Lkotlin/jvm/functions/Function0;Lt50/g4;Ldb0/u1;Landroidx/compose/runtime/a;I)V", "Lyw2/p0;", "item", "Landroidx/compose/ui/Modifier;", "modifier", "K", "(Lyw2/p0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "M", "(Lyw2/p0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "z", "E", "H", "W", "u", "Ldb0/x;", "e0", "(Ldb0/x;)Lyw2/p0;", "Ldb0/d1;", "f0", "(Ldb0/d1;)Lyw2/p0;", "", "showSelectDateTimeDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yw2.m0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90463m0 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.m0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f356125d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f356125d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f356125d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yw2.m0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f356126d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f356127e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f356128f;

        /* renamed from: g */
        public final /* synthetic */ TripScheduleItemCardData f356129g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f356130h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier) {
            super(2);
            this.f356127e = constraintLayoutScope;
            this.f356128f = function0;
            this.f356129g = tripScheduleItemCardData;
            this.f356130h = modifier;
            this.f356126d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48120B5;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f356127e.getHelpersHashCode();
            this.f356127e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f356127e;
            interfaceC3048a.mo12271u(-1028388381);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            TripScheduleItemCardData tripScheduleItemCardData = this.f356129g;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1280097399);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90463m0.m270804E(tripScheduleItemCardData, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), interfaceC3048a, 0);
            if (this.f356129g.getMedia() == null) {
                interfaceC3048a.mo12271u(-1280088292);
                fM48120B5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-1280087460);
                fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            float f14 = fM48120B5;
            TripScheduleItemCardData tripScheduleItemCardData2 = this.f356129g;
            interfaceC3048a.mo12271u(-1280084883);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new d(c3662gM15584b, c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O2);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C90463m0.m270807H(tripScheduleItemCardData2, C1998d1.m7352o(modifierM15580o, f14, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a, i15), 6, null), interfaceC3048a, 0);
            float fM48517z5 = c18518c.m48517z5(interfaceC3048a, i15);
            TripScheduleItemCardData tripScheduleItemCardData3 = this.f356129g;
            interfaceC3048a.mo12271u(-1280073916);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12203Q(this.f356129g) | interfaceC3048a.mo12277w(fM48517z5) | interfaceC3048a.mo12268t(c3662gM15586d);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object eVar = new e(c3662gM15585c, c3662gM15583a, this.f356129g, fM48517z5, c3662gM15586d);
                interfaceC3048a.mo12187I(eVar);
                objMo12199O3 = eVar;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3), f14, 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048a.mo12271u(-1280060966);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = f.f356139d;
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C90463m0.m270852u(tripScheduleItemCardData3, C3519q2.m15206a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O4, 1, null), "SelectPlanCardBody"), interfaceC3048a, 0, 0);
            TripScheduleItemCardData tripScheduleItemCardData4 = this.f356129g;
            Modifier modifier = this.f356130h;
            interfaceC3048a.mo12271u(-1280053433);
            boolean zMo12277w = interfaceC3048a.mo12277w(fM48517z5) | interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new g(fM48517z5, c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C90463m0.m270822W(tripScheduleItemCardData4, constraintLayoutScope.m15580o(modifier, c3662gM15586d, (Function1) objMo12199O5), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (this.f356127e.getHelpersHashCode() != helpersHashCode) {
                this.f356128f.invoke();
            }
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.m0$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f356131d;

        public c(C3662g c3662g) {
            this.f356131d = c3662g;
        }

        /* renamed from: a */
        public final void m270858a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f356131d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270858a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.m0$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f356132d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f356133e;

        public d(C3662g c3662g, C3662g c3662g2) {
            this.f356132d = c3662g;
            this.f356133e = c3662g2;
        }

        /* renamed from: a */
        public final void m270859a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f356132d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f356133e.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270859a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.m0$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f356134d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f356135e;

        /* renamed from: f */
        public final /* synthetic */ TripScheduleItemCardData f356136f;

        /* renamed from: g */
        public final /* synthetic */ float f356137g;

        /* renamed from: h */
        public final /* synthetic */ C3662g f356138h;

        public e(C3662g c3662g, C3662g c3662g2, TripScheduleItemCardData tripScheduleItemCardData, float f14, C3662g c3662g3) {
            this.f356134d = c3662g;
            this.f356135e = c3662g2;
            this.f356136f = tripScheduleItemCardData;
            this.f356137g = f14;
            this.f356138h = c3662g3;
        }

        /* renamed from: a */
        public final void m270860a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f356134d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f356135e.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            if (this.f356136f.getTrailingButton() == null) {
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), this.f356137g, 0.0f, 4, null);
            } else {
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f356138h.getStart(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270860a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.m0$f */
    public static final class f implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f356139d = new f();

        /* renamed from: a */
        public final void m270861a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, 0.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m270861a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.m0$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f356140d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f356141e;

        public g(float f14, C3662g c3662g) {
            this.f356140d = f14;
            this.f356141e = c3662g;
        }

        /* renamed from: a */
        public final void m270862a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), this.f356140d, 0.0f, 4, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f356141e.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270862a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yw2.m0$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f356142d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f356143e;

        /* renamed from: f */
        public final /* synthetic */ TripsUISheetToolbar f356144f;

        /* renamed from: g */
        public final /* synthetic */ TripsUITripScheduleTripItemPrimer f356145g;

        public h(C20475j c20475j, Function0<Unit> function0, TripsUISheetToolbar tripsUISheetToolbar, TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer) {
            this.f356142d = c20475j;
            this.f356143e = function0;
            this.f356144f = tripsUISheetToolbar;
            this.f356145g = tripsUITripScheduleTripItemPrimer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m270864h(Function0 function0, C20475j c20475j) {
            function0.invoke();
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m270865g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-525068279, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanBottomSheet.<anonymous> (SelectPlanBottomSheet.kt:84)");
            }
            C20475j c20475j = this.f356142d;
            interfaceC3048a.mo12271u(-1201247957);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f356143e) | interfaceC3048a.mo12203Q(this.f356142d);
            final Function0<Unit> function0 = this.f356143e;
            final C20475j c20475j2 = this.f356142d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yw2.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90463m0.h.m270864h(function0, c20475j2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90463m0.m270819T(c20475j, (Function0) objMo12199O, this.f356144f, this.f356145g, interfaceC3048a, C20475j.f70343e);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m270865g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.m0$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripScheduleItemCardData f356146d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f356147e;

        public i(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier) {
            this.f356146d = tripScheduleItemCardData;
            this.f356147e = modifier;
        }

        /* renamed from: a */
        public final void m270866a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-951112915, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanSavedCard.<anonymous> (SelectPlanBottomSheet.kt:159)");
            }
            C90463m0.m270812M(this.f356146d, this.f356147e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m270866a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectPlanBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yw2.m0$j */
    public static final class j implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUITripScheduleTripItemPrimer f356148d;

        /* renamed from: e */
        public final /* synthetic */ TripsUISheetToolbar f356149e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f356150f;

        public j(TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer, TripsUISheetToolbar tripsUISheetToolbar, Function0<Unit> function0) {
            this.f356148d = tripsUITripScheduleTripItemPrimer;
            this.f356149e = tripsUISheetToolbar;
            this.f356150f = function0;
        }

        /* renamed from: h */
        public static final Unit m270868h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m270869g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1351567756, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanSheet.<anonymous> (SelectPlanBottomSheet.kt:110)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(companion, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer = this.f356148d;
            TripsUISheetToolbar tripsUISheetToolbar = this.f356149e;
            final Function0<Unit> function0 = this.f356150f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "TripsScheduleSelectPlanSheetToolbar");
            AbstractC54976y.a aVar = new AbstractC54976y.a(EnumC54973v.f217488e);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String title = tripsUISheetToolbar.getTitle();
            String closeAccessibility = tripsUISheetToolbar.getCloseAccessibility();
            interfaceC3048a.mo12271u(918504437);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yw2.o0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90463m0.j.m270868h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C29279h.m87161b(aVar, enumC54971t, (Function0) objMo12199O, modifierM15206a, title, null, null, false, closeAccessibility, null, null, null, null, interfaceC3048a, AbstractC54976y.a.f217507d | 3120, 0, 7904);
            interfaceC3048a.mo12244l();
            String tripId = tripsUITripScheduleTripItemPrimer.getTripId();
            AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
            C86267g.m270746b(null, companion4.m146518b(tripsUITripScheduleTripItemPrimer.getScheduleDate()), companion4.m146518b(tripsUITripScheduleTripItemPrimer.getItemId()), tripId, null, null, null, false, null, null, null, interfaceC3048a, 0, 0, 2033);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m270869g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m270800A(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270857z(tripScheduleItemCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m270801B(Function0<Unit> function0, @NotNull final TripsUITripScheduleTripItemPrimer scheduleTripItemPrimer, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final TripsUISheetToolbar toolbar, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Function0<Unit> function02;
        int i16;
        Function0<Unit> function03;
        Intrinsics.checkNotNullParameter(scheduleTripItemPrimer, "scheduleTripItemPrimer");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1768156732);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            function02 = function0;
        } else if ((i14 & 6) == 0) {
            function02 = function0;
            i16 = (interfaceC3048aMo12172C.mo12203Q(function02) ? 4 : 2) | i14;
        } else {
            function02 = function0;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(scheduleTripItemPrimer) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(toolbar) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function03 = function02;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(345364124);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: yw2.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90463m0.m270802C();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function03 = (Function0) objMo12199O;
            } else {
                function03 = function02;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1768156732, i16, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanBottomSheet (SelectPlanBottomSheet.kt:80)");
            }
            C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(null, C76975c.m241308e(-525068279, true, new h(bottomSheetDialogHelper, function03, toolbar, scheduleTripItemPrimer), interfaceC3048aMo12172C, 54), 0, 5, null), false, false, 6, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function04 = function03;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90463m0.m270803D(function04, scheduleTripItemPrimer, bottomSheetDialogHelper, toolbar, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m270802C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m270803D(Function0 function0, TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer, C20475j c20475j, TripsUISheetToolbar tripsUISheetToolbar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270801B(function0, tripsUITripScheduleTripItemPrimer, c20475j, tripsUISheetToolbar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m270804E(final TripScheduleItemCardData tripScheduleItemCardData, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(141504560);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripScheduleItemCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(141504560, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanCardImage (SelectPlanBottomSheet.kt:265)");
            }
            Image media = tripScheduleItemCardData.getMedia();
            if (media != null) {
                interfaceC3048aMo12172C.mo12271u(-1664294555);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yw2.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90463m0.m270805F((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C33236w.m98403R(media, C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), "SelectPlanCardImage"), false, interfaceC3048aMo12172C, 0, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90463m0.m270806G(tripScheduleItemCardData, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m270805F(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m270806G(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270804E(tripScheduleItemCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m270807H(final TripScheduleItemCardData tripScheduleItemCardData, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-98859417);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripScheduleItemCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-98859417, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanSavedBadge (SelectPlanBottomSheet.kt:275)");
            }
            final TripsUISavedBadge tripsUISavedBadge = tripScheduleItemCardData.getBadge().getTripsUISavedBadge();
            if (tripsUISavedBadge != null) {
                interfaceC3048aMo12172C.mo12271u(415787780);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUISavedBadge);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yw2.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90463m0.m270808I(tripsUISavedBadge, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C28004b.m83418b(tripsUISavedBadge, C3519q2.m15206a(C77028m.m241497e(modifier, true, (Function1) objMo12199O), "SelectPlanSavedBadge"), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90463m0.m270809J(tripScheduleItemCardData, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m270808I(TripsUISavedBadge tripsUISavedBadge, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsUISavedBadge.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        C77035t.m241600E0(semantics, 0.0f);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m270809J(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270807H(tripScheduleItemCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270810K(@org.jetbrains.annotations.NotNull final kotlin.TripScheduleItemCardData r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90463m0.m270810K(yw2.p0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m270811L(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270810K(tripScheduleItemCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m270812M(final TripScheduleItemCardData tripScheduleItemCardData, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUIScheduleItemCardSheet scheduleItemAction;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1934620429);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripScheduleItemCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1934620429, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanSavedCardContent (SelectPlanBottomSheet.kt:172)");
            }
            interfaceC3048aMo12172C.mo12271u(933971246);
            C20475j c20475j = new C20475j();
            int i16 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(933973310);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(933976448);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripScheduleItemCardData);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: yw2.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90463m0.m270814O(tripScheduleItemCardData, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O2, 7, null);
            interfaceC3048aMo12172C.mo12271u(933980466);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripScheduleItemCardData);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: yw2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90463m0.m270815P(tripScheduleItemCardData, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m270857z(tripScheduleItemCardData, modifier, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (m270818S(interfaceC53449i1) && (scheduleItemAction = tripScheduleItemCardData.getScheduleItemAction()) != null) {
                TripsUISheetToolbar tripsUISheetToolbar = scheduleItemAction.getToolbar().getTripsUISheetToolbar();
                TripsUIScheduleItemContent tripsUIScheduleItemContent = scheduleItemAction.getContent().getTripsUIScheduleItemContent();
                interfaceC3048aMo12172C.mo12271u(-1523064673);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: yw2.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90463m0.m270816Q(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C86269g1.m270778r(tripsUISheetToolbar, tripsUIScheduleItemContent, null, c20475j, (Function0) objMo12199O4, interfaceC3048aMo12172C, (i16 << 9) | 24960);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90463m0.m270817R(tripScheduleItemCardData, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final void m270813N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final Unit m270814O(TripScheduleItemCardData tripScheduleItemCardData, InterfaceC53449i1 interfaceC53449i1) {
        if (tripScheduleItemCardData.getScheduleItemAction() != null) {
            m270813N(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m270815P(TripScheduleItemCardData tripScheduleItemCardData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Schedule " + tripScheduleItemCardData.getPrimary());
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m270816Q(InterfaceC53449i1 interfaceC53449i1) {
        m270813N(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m270817R(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270812M(tripScheduleItemCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final boolean m270818S(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: T */
    public static final void m270819T(@NotNull final C20475j bottomSheetDialogHelper, @NotNull final Function0<Unit> onDismiss, @NotNull final TripsUISheetToolbar toolbar, @NotNull final TripsUITripScheduleTripItemPrimer scheduleTripItemPrimer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(scheduleTripItemPrimer, "scheduleTripItemPrimer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(21204399);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(toolbar) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(scheduleTripItemPrimer) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(21204399, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanSheet (SelectPlanBottomSheet.kt:104)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1351567756, true, new j(scheduleTripItemPrimer, toolbar, onDismiss), interfaceC3048aMo12172C, 54));
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SelectPlanBottomSheet");
                interfaceC3048aMo12172C.mo12271u(1642685265);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yw2.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90463m0.m270820U((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273024e(cVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), c2738f2M10779j, false, false, false, null, interfaceC3048aMo12172C, 196608 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 88);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                bottomSheetDialogHelper.m59708g();
                onDismiss.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90463m0.m270821V(bottomSheetDialogHelper, onDismiss, toolbar, scheduleTripItemPrimer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m270820U(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m270821V(C20475j c20475j, Function0 function0, TripsUISheetToolbar tripsUISheetToolbar, TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270819T(c20475j, function0, tripsUISheetToolbar, tripsUITripScheduleTripItemPrimer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m270822W(final TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-279024647);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripScheduleItemCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-279024647, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanTrailingButton (SelectPlanBottomSheet.kt:288)");
            }
            TripsUITertiaryButton trailingButton = tripScheduleItemCardData.getTrailingButton();
            if (trailingButton == null) {
                modifier2 = modifier;
            } else {
                TripsUIButton.Icon icon2 = trailingButton.getTripsUIButton().getIcon();
                String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(1383388662);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC82436f iconOnly = numM195972m != null ? new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
                EnumC82438h enumC82438h = EnumC82438h.f340257k;
                EnumC82433c enumC82433c = EnumC82433c.f340224f;
                interfaceC3048aMo12172C.mo12271u(-1830746903);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yw2.k0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90463m0.m270823X((UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                C65974h.m207028k(trailingButton, modifier2, enumC82438h, enumC82433c, iconOnly, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 & 112) | 200064, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90463m0.m270824Y(tripScheduleItemCardData, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m270823X(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m270824Y(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270822W(tripScheduleItemCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e0 */
    public static final TripScheduleItemCardData m270835e0(@NotNull TripsUIScheduleItemCard tripsUIScheduleItemCard) {
        Intrinsics.checkNotNullParameter(tripsUIScheduleItemCard, "<this>");
        String background = tripsUIScheduleItemCard.getBackground();
        TripsUIPlannedItemCardBadge tripsUIPlannedItemCardBadge = tripsUIScheduleItemCard.getBadge().getTripsUIPlannedItemCardBadge();
        TripsUIScheduleItemCard.ClickstreamAnalytics clickstreamAnalytics = tripsUIScheduleItemCard.getClickstreamAnalytics();
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = clickstreamAnalytics != null ? clickstreamAnalytics.getTripsUIClickstreamAnalytics() : null;
        String identifier = tripsUIScheduleItemCard.getIdentifier();
        TripsUIScheduleItemCard.Logo logo = tripsUIScheduleItemCard.getLogo();
        Image image = logo != null ? logo.getImage() : null;
        TripsUIScheduleItemCard.Media media = tripsUIScheduleItemCard.getMedia();
        Image image2 = media != null ? media.getImage() : null;
        String primary = tripsUIScheduleItemCard.getPrimary();
        TripsUIScheduleItemCard.Rating rating = tripsUIScheduleItemCard.getRating();
        TripsUIExternalRating tripsUIExternalRating = rating != null ? rating.getTripsUIExternalRating() : null;
        TripsUIScheduleItemCard.ScheduleItemAction scheduleItemAction = tripsUIScheduleItemCard.getScheduleItemAction();
        TripsUIScheduleItemCardSheet tripsUIScheduleItemCardSheet = scheduleItemAction != null ? scheduleItemAction.getTripsUIScheduleItemCardSheet() : null;
        List<TripsUIScheduleItemCard.Secondary> listM63223j = tripsUIScheduleItemCard.m63223j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM63223j, 10));
        Iterator<T> it = listM63223j.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIScheduleItemCard.Secondary) it.next()).getTripsUIEnrichedSecondary());
        }
        TripsUIScheduleItemCard.TrailingButton trailingButton = tripsUIScheduleItemCard.getTrailingButton();
        return new TripScheduleItemCardData(background, tripsUIPlannedItemCardBadge, tripsUIClickstreamAnalytics, identifier, image, image2, primary, tripsUIExternalRating, tripsUIScheduleItemCardSheet, arrayList, trailingButton != null ? trailingButton.getTripsUITertiaryButton() : null);
    }

    @NotNull
    /* renamed from: f0 */
    public static final TripScheduleItemCardData m270837f0(@NotNull TripsUIScheduleItemReplayCard tripsUIScheduleItemReplayCard) {
        Intrinsics.checkNotNullParameter(tripsUIScheduleItemReplayCard, "<this>");
        String background = tripsUIScheduleItemReplayCard.getBackground();
        TripsUIPlannedItemCardBadge tripsUIPlannedItemCardBadge = tripsUIScheduleItemReplayCard.getBadge().getTripsUIPlannedItemCardBadge();
        String identifier = tripsUIScheduleItemReplayCard.getIdentifier();
        TripsUIScheduleItemReplayCard.Logo logo = tripsUIScheduleItemReplayCard.getLogo();
        Image image = logo != null ? logo.getImage() : null;
        TripsUIScheduleItemReplayCard.Media media = tripsUIScheduleItemReplayCard.getMedia();
        Image image2 = media != null ? media.getImage() : null;
        String primary = tripsUIScheduleItemReplayCard.getPrimary();
        TripsUIScheduleItemReplayCard.Rating rating = tripsUIScheduleItemReplayCard.getRating();
        TripsUIExternalRating tripsUIExternalRating = rating != null ? rating.getTripsUIExternalRating() : null;
        List<TripsUIScheduleItemReplayCard.Secondary> listM63038h = tripsUIScheduleItemReplayCard.m63038h();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM63038h, 10));
        Iterator<T> it = listM63038h.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIScheduleItemReplayCard.Secondary) it.next()).getTripsUIEnrichedSecondary());
        }
        return new TripScheduleItemCardData(background, tripsUIPlannedItemCardBadge, null, identifier, image, image2, primary, tripsUIExternalRating, null, arrayList, null, 1284, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270852u(final kotlin.TripScheduleItemCardData r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90463m0.m270852u(yw2.p0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m270853v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m270854w(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m270855x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m270856y(TripScheduleItemCardData tripScheduleItemCardData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270852u(tripScheduleItemCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270857z(final kotlin.TripScheduleItemCardData r15, androidx.compose.p019ui.Modifier r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90463m0.m270857z(yw2.p0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }
}
