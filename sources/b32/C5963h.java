package b32;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import gd3.EGDSIconSpotlightAttributes;
import io.ably.lib.transport.Defaults;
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
import md0.vh1;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsActionLinkFragment;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsCarryOverFiltersCard;
import pc3.EnumC59868b;
import qr1.C62963h;
import s72.C68032h;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightCarryOverFilterCard.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b#\u0010$\u001a%\u0010'\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0 H\u0002¢\u0006\u0004\b'\u0010$¨\u0006("}, m122960d2 = {"Lb32/a;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Llq/j;", "Lkotlin/ParameterName;", "name", "clientActionFragment", "", "action", "m", "(Lb32/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", GrowthMobileProviderImpl.MESSAGE, "k", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Llq/d2;", "linkAction", "g", "(Llq/d2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "o", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lmd0/vh1;", "theme", "Lpc3/b;", "t", "(Lmd0/vh1;)Lpc3/b;", "Ltz2/v;", "tracking", "", "Lwr/k4$b;", "displayAnalytics", Defaults.ABLY_VERSION_PARAM, "(Ltz2/v;Ljava/util/List;)V", "Llq/j$a;", "analyticsList", "u", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b32.h */
/* loaded from: classes19.dex */
public final class C5963h {

    /* compiled from: FlightCarryOverFilterCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: b32.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f31256d;

        /* renamed from: e */
        public final /* synthetic */ CarryOverFilterData f31257e;

        /* renamed from: f */
        public final /* synthetic */ Function1<ClientActionFragment, Unit> f31258f;

        /* compiled from: FlightCarryOverFilterCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: b32.h$a$a, reason: collision with other inner class name */
        public static final class C89311a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C89311a f31259d = new C89311a();

            /* renamed from: a */
            public final void m26707a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m26707a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: FlightCarryOverFilterCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: b32.h$a$b */
        public static final class b implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final b f31260d = new b();

            /* renamed from: a */
            public final void m26708a(InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m26708a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: FlightCarryOverFilterCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: b32.h$a$c */
        public static final class c implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f31261d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f31262e;

            public c(C3662g c3662g, C3662g c3662g2) {
                this.f31261d = c3662g;
                this.f31262e = c3662g2;
            }

            /* renamed from: a */
            public final void m26709a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f31261d.getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f31262e.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m26709a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: FlightCarryOverFilterCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: b32.h$a$d */
        public static final class d implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final d f31263d = new d();

            /* renamed from: a */
            public final void m26710a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m26710a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: b32.h$a$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f31264d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3673l0 c3673l0) {
                super(1);
                this.f31264d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f31264d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: b32.h$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f31265d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f31266e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f31267f;

            /* renamed from: g */
            public final /* synthetic */ CarryOverFilterData f31268g;

            /* renamed from: h */
            public final /* synthetic */ Function1 f31269h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, CarryOverFilterData carryOverFilterData, Function1 function1) {
                super(2);
                this.f31266e = constraintLayoutScope;
                this.f31267f = function0;
                this.f31268g = carryOverFilterData;
                this.f31269h = function1;
                this.f31265d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f31266e.getHelpersHashCode();
                this.f31266e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f31266e;
                interfaceC3048a.mo12271u(-855164325);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                Icon icon = this.f31268g.getIcon();
                interfaceC3048a.mo12271u(-2105794652);
                if (icon != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(45269680);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion2.m12453a()) {
                        objMo12199O = C89311a.f31259d;
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                    interfaceC3048a.mo12271u(45278325);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (objMo12199O2 == companion2.m12453a()) {
                        objMo12199O2 = b.f31260d;
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C5963h.m26698o(icon, FocusableKt.m6657c(C77028m.m241495c(modifierM15580o, (Function1) objMo12199O2), false, null, 2, null), interfaceC3048a, 0, 0);
                }
                interfaceC3048a.mo12262r();
                String message = this.f31268g.getMessage();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-2105772192);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15585c);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new c(c3662gM15583a, c3662gM15585c);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C5963h.m26694k(message, constraintLayoutScope.m15580o(companion3, c3662gM15584b, (Function1) objMo12199O3), interfaceC3048a, 0, 0);
                FlightsActionLinkFragment action = this.f31268g.getAction();
                interfaceC3048a.mo12271u(-2105760619);
                if (action == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a.mo12271u(45302780);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = d.f31263d;
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    C5963h.m26690g(action, constraintLayoutScope.m15580o(companion3, c3662gM15585c, (Function1) objMo12199O4), this.f31269h, interfaceC3048a2, 0, 0);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12262r();
                if (this.f31266e.getHelpersHashCode() != helpersHashCode) {
                    this.f31267f.invoke();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, CarryOverFilterData carryOverFilterData, Function1<? super ClientActionFragment, Unit> function1) {
            this.f31256d = modifier;
            this.f31257e = carryOverFilterData;
            this.f31258f = function1;
        }

        /* renamed from: a */
        public final void m26706a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1482187214, i14, -1, "com.eg.shareduicomponents.flights.carryoverfilter.FlightCarryOverFilterCard.<anonymous> (FlightCarryOverFilterCard.kt:58)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(C2043r1.m7561E(this.f31256d, null, false, 3, null), 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            CarryOverFilterData carryOverFilterData = this.f31257e;
            Function1<ClientActionFragment, Unit> function1 = this.f31258f;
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
            C3297c0.m13978a(C77028m.m241498f(modifierM7348k, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new f(constraintLayoutScope, 0, pairM15574j.m122968b(), carryOverFilterData, function1)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26706a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26690g(final p415lq.FlightsActionLinkFragment r21, androidx.compose.p019ui.Modifier r22, final kotlin.jvm.functions.Function1<? super p415lq.ClientActionFragment, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.C5963h.m26690g(lq.d2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m26691h(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241640h0(semantics, true);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m26692i(Function1 function1, FlightsActionLinkFragment flightsActionLinkFragment, InterfaceC74590v interfaceC74590v) {
        function1.invoke(flightsActionLinkFragment.getClientAction().getClientActionFragment());
        m26704u(interfaceC74590v, flightsActionLinkFragment.getClientAction().getClientActionFragment().m140951b());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m26693j(FlightsActionLinkFragment flightsActionLinkFragment, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26690g(flightsActionLinkFragment, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26694k(final java.lang.String r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            r0 = r19
            r9 = r22
            r10 = r23
            r1 = -1470258720(0xffffffffa85da1e0, float:-1.23030655E-14)
            r2 = r21
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r10 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
        L2c:
            r4 = r20
            goto L41
        L2f:
            r4 = r9 & 48
            if (r4 != 0) goto L2c
            r4 = r20
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3e:
            r5 = 16
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L53
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r11 = r4
            goto Lac
        L53:
            if (r3 == 0) goto L59
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r11 = r3
            goto L5a
        L59:
            r11 = r4
        L5a:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L66
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.flights.carryoverfilter.FilterMessage (FlightCarryOverFilterCard.kt:113)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L66:
            md3.a$c r12 = new md3.a$c
            md3.d r13 = md3.EnumC52076d.f208148e
            r17 = 14
            r18 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r1 = r12
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r4 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r12 = r3.m48128C5(r6, r4)
            float r14 = r3.m48128C5(r6, r4)
            r16 = 10
            r17 = 0
            r13 = 0
            r15 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.C1998d1.m7352o(r11, r12, r13, r14, r15, r16, r17)
            java.lang.String r4 = "Filter Card text"
            androidx.compose.ui.Modifier r3 = androidx.compose.p019ui.platform.C3519q2.m15206a(r3, r4)
            r2 = r2 & 14
            int r4 = md3.AbstractC52073a.c.f208127f
            int r4 = r4 << 3
            r7 = r2 | r4
            r8 = 56
            r2 = r3
            r3 = 0
            r4 = 0
            r5 = 0
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lac
            androidx.compose.runtime.C3049b.m12471R()
        Lac:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Lba
            b32.d r2 = new b32.d
            r2.<init>()
            r1.mo12535a(r2)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.C5963h.m26694k(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m26695l(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26694k(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26696m(@org.jetbrains.annotations.NotNull final b32.CarryOverFilterData r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p415lq.ClientActionFragment, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.C5963h.m26696m(b32.a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m26697n(CarryOverFilterData carryOverFilterData, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26696m(carryOverFilterData, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m26698o(final Icon icon, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1966166838);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1966166838, i16, -1, "com.eg.shareduicomponents.flights.carryoverfilter.SpotlightIcon (FlightCarryOverFilterCard.kt:155)");
            }
            Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048aMo12172C, 0, 1);
            if (numM195972m != null) {
                C18472z.m46564b(new EGDSIconSpotlightAttributes(numM195972m.intValue(), true, icon.getDescription(), m26703t(icon.getSpotLight())), FocusableKt.m6657c(C3519q2.m15206a(modifier, "Filter Card Icon"), false, null, 2, null), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b32.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5963h.m26699p(icon, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m26699p(Icon icon, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26698o(icon, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final EnumC59868b m26703t(vh1 vh1Var) {
        EnumC59868b enumC59868bM213510a = C68032h.m213510a(vh1Var);
        return enumC59868bM213510a == null ? EnumC59868b.f237984f : enumC59868bM213510a;
    }

    /* renamed from: u */
    public static final void m26704u(InterfaceC74590v interfaceC74590v, List<ClientActionFragment.AnalyticsList> list) {
        for (ClientActionFragment.AnalyticsList analyticsList : list) {
            C68042r.m213550m(interfaceC74590v, analyticsList.getClientSideAnalytics(), analyticsList.getClientSideAnalytics().getEventType());
        }
    }

    /* renamed from: v */
    public static final void m26705v(InterfaceC74590v interfaceC74590v, List<FlightsCarryOverFiltersCard.DisplayAnalytic> list) {
        for (FlightsCarryOverFiltersCard.DisplayAnalytic displayAnalytic : list) {
            C68042r.m213550m(interfaceC74590v, displayAnalytic.getClientSideAnalytics(), displayAnalytic.getClientSideAnalytics().getEventType());
        }
    }
}
