package hi2;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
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
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71326e;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import ta2.C72049a;
import va2.C77515b;
import va2.C77517d;
import va2.EnumC77514a;

/* compiled from: FullBleedRewardsCard.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aW\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u0017\u001a+\u0010\u001d\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"", "backgroundImage", "Landroidx/compose/ui/Modifier;", "modifier", "topRightBrandLogo", "bottomLeftLogo", "Lhi2/l;", "textBlock", "Lkotlin/Function0;", "", "onClick", "p", "(ILandroidx/compose/ui/Modifier;Ljava/lang/Integer;Ljava/lang/Integer;Lhi2/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "constraintLayoutScope", "Landroidx/constraintlayout/compose/g;", "topRightBrandLogoRef", "bottomLeftLogoRef", "s", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Ljava/lang/Integer;Landroidx/constraintlayout/compose/g;Ljava/lang/Integer;Landroidx/compose/runtime/a;I)V", "scope", "topScrim", "w", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)V", "bottomScrim", "k", "", "title", "subtitle1", "n", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hi2.k */
/* loaded from: classes18.dex */
public final class C32179k {

    /* compiled from: FullBleedRewardsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi2.k$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f120960d;

        /* renamed from: e */
        public final /* synthetic */ Integer f120961e;

        /* renamed from: f */
        public final /* synthetic */ Integer f120962f;

        /* renamed from: g */
        public final /* synthetic */ TextBlock f120963g;

        /* compiled from: FullBleedRewardsCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hi2.k$a$a, reason: collision with other inner class name */
        public static final class C89758a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C89758a f120964d = new C89758a();

            /* renamed from: a */
            public final void m95255a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                C3660f.m15637p(constrainAs, constrainAs.getParent().getStart(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m95255a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hi2.k$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f120965d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3673l0 c3673l0) {
                super(1);
                this.f120965d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f120965d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hi2.k$a$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f120966d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f120967e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f120968f;

            /* renamed from: g */
            public final /* synthetic */ Integer f120969g;

            /* renamed from: h */
            public final /* synthetic */ Integer f120970h;

            /* renamed from: i */
            public final /* synthetic */ TextBlock f120971i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Integer num, Integer num2, TextBlock textBlock) {
                super(2);
                this.f120967e = constraintLayoutScope;
                this.f120968f = function0;
                this.f120969g = num;
                this.f120970h = num2;
                this.f120971i = textBlock;
                this.f120966d = i14;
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
                int iM15681k = this.f120967e.getHelpersHashCode();
                this.f120967e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f120967e;
                interfaceC3048a.mo12271u(-639293144);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                interfaceC3048a.mo12271u(-1544641320);
                if (this.f120969g != null) {
                    C32179k.m95250w(constraintLayoutScope, c3662gM15583a, interfaceC3048a, ConstraintLayoutScope.f20191i | 8);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1544637712);
                if (this.f120970h != null || this.f120971i != null) {
                    C32179k.m95238k(constraintLayoutScope, c3662gM15584b, interfaceC3048a, ConstraintLayoutScope.f20191i | 8);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
                if (this.f120967e.getHelpersHashCode() != iM15681k) {
                    this.f120968f.invoke();
                }
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hi2.k$a$d */
        public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f120972d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C3673l0 c3673l0) {
                super(1);
                this.f120972d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f120972d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hi2.k$a$e */
        public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f120973d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f120974e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f120975f;

            /* renamed from: g */
            public final /* synthetic */ Integer f120976g;

            /* renamed from: h */
            public final /* synthetic */ Integer f120977h;

            /* renamed from: i */
            public final /* synthetic */ TextBlock f120978i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Integer num, Integer num2, TextBlock textBlock) {
                super(2);
                this.f120974e = constraintLayoutScope;
                this.f120975f = function0;
                this.f120976g = num;
                this.f120977h = num2;
                this.f120978i = textBlock;
                this.f120973d = i14;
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
                int iM15681k = this.f120974e.getHelpersHashCode();
                this.f120974e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f120974e;
                interfaceC3048a.mo12271u(-638928832);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                C32179k.m95246s(constraintLayoutScope, c3662gM15583a, this.f120976g, c3662gM15584b, this.f120977h, interfaceC3048a, ConstraintLayoutScope.f20191i | 8);
                interfaceC3048a.mo12271u(-1544622891);
                TextBlock textBlock = this.f120978i;
                if (textBlock != null) {
                    String title = textBlock.getTitle();
                    String subtitle = textBlock.getSubtitle();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(866385127);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = C89758a.f120964d;
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C32179k.m95241n(title, subtitle, constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12262r();
                if (this.f120974e.getHelpersHashCode() != iM15681k) {
                    this.f120975f.invoke();
                }
            }
        }

        public a(int i14, Integer num, Integer num2, TextBlock textBlock) {
            this.f120960d = i14;
            this.f120961e = num;
            this.f120962f = num2;
            this.f120963g = textBlock;
        }

        /* renamed from: a */
        public final void m95254a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1928369152, i14, -1, "com.eg.shareduicomponents.loyalty.rewards.FullBleedRewardsCard.<anonymous> (FullBleedRewardsCard.kt:61)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(this.f120960d, interfaceC3048a, 0);
            InterfaceC3323l interfaceC3323lM14103a = InterfaceC3323l.INSTANCE.m14103a();
            Modifier.Companion companion = Modifier.INSTANCE;
            ImageKt.m6659a(abstractC31158cM223049c, null, C3519q2.m15206a(companion, "rewards card background image"), null, interfaceC3323lM14103a, 0.0f, null, interfaceC3048a, 25008, 104);
            Integer num = this.f120961e;
            Integer num2 = this.f120962f;
            TextBlock textBlock = this.f120963g;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new c(constraintLayoutScope, 0, pairM15574j.m122968b(), num, num2, textBlock)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            Integer num3 = this.f120961e;
            Integer num4 = this.f120962f;
            TextBlock textBlock2 = this.f120963g;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l02 = (C3673l0) objMo12199O4;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope2 = (ConstraintLayoutScope) objMo12199O5;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (objMo12199O6 == companion2.m12453a()) {
                objMo12199O6 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j2 = ConstraintLayoutKt.m15574j(257, constraintLayoutScope2, (InterfaceC53449i1) objMo12199O6, c3673l02, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new d(c3673l02), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new e(constraintLayoutScope2, 0, pairM15574j2.m122968b(), num3, num4, textBlock2)), pairM15574j2.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m95254a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: k */
    public static final void m95238k(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-597249608);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-597249608, i15, -1, "com.eg.shareduicomponents.loyalty.rewards.BottomScrim (FullBleedRewardsCard.kt:167)");
            }
            Modifier modifierM243247d = C77517d.m243247d(C2043r1.m7571f(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(104)), 0.0f, 1, null), C72049a.m224845b(AbstractC3154b0.INSTANCE, C77517d.m243245b(interfaceC3048aMo12172C, 0)), 0.0f, 0, 6, null);
            interfaceC3048aMo12172C.mo12271u(1370108230);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hi2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32179k.m95239l((C3660f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(constraintLayoutScope.m15580o(modifierM243247d, c3662g, (Function1) objMo12199O), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32179k.m95240m(constraintLayoutScope, c3662g, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m95239l(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m95240m(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95238k(constraintLayoutScope, c3662g, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m95241n(final String str, String str2, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(468534412);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(468534412, i15, -1, "com.eg.shareduicomponents.loyalty.rewards.BottomText (FullBleedRewardsCard.kt:184)");
            }
            Modifier modifierM7351n = C1998d1.m7351n(modifier, C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_horiz, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_top, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_horiz, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_bottom, interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1118636991);
            if (str != null) {
                int i16 = i15;
                C2711a4.m10603b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C77515b.m243243b(EnumC77514a.f316049g, interfaceC3048aMo12172C, 6), interfaceC3048aMo12172C, i15 & 14, 0, 65534);
                if (str2 != null) {
                    TextStyle textStyleM243243b = C77515b.m243243b(EnumC77514a.f316050h, interfaceC3048aMo12172C, 6);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    str3 = str2;
                    C2711a4.m10603b(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM243243b, interfaceC3048a2, (i16 >> 3) & 14, 0, 65534);
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    str3 = str2;
                }
            } else {
                str3 = str2;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32179k.m95242o(str, str3, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m95242o(String str, String str2, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95241n(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0151  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m95243p(final int r23, androidx.compose.p019ui.Modifier r24, java.lang.Integer r25, java.lang.Integer r26, hi2.TextBlock r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hi2.C32179k.m95243p(int, androidx.compose.ui.Modifier, java.lang.Integer, java.lang.Integer, hi2.l, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m95244q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m95245r(int i14, Modifier modifier, Integer num, Integer num2, TextBlock textBlock, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m95243p(i14, modifier, num, num2, textBlock, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m95246s(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, final Integer num, final C3662g c3662g2, final Integer num2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1925170100);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1925170100, i15, -1, "com.eg.shareduicomponents.loyalty.rewards.LogoBlock (FullBleedRewardsCard.kt:117)");
            }
            interfaceC3048aMo12172C.mo12271u(-92661193);
            if (num == null) {
                i16 = i15;
            } else {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(num.intValue(), interfaceC3048aMo12172C, (i15 >> 6) & 14);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-290078063);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hi2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32179k.m95248u((C3660f) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i15;
                ImageKt.m6659a(abstractC31158cM223049c, "", C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662g, (Function1) objMo12199O), "rewards card brand logo drawable"), null, null, 0.0f, null, interfaceC3048aMo12172C, 48, Constants.SWIPE_MIN_DISTANCE);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-92646886);
            if (num2 != null) {
                AbstractC31158c abstractC31158cM223049c2 = C71326e.m223049c(num2.intValue(), interfaceC3048aMo12172C, (i16 >> 12) & 14);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-290064593);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: hi2.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32179k.m95249v((C3660f) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                ImageKt.m6659a(abstractC31158cM223049c2, "", C3519q2.m15206a(constraintLayoutScope.m15580o(companion2, c3662g2, (Function1) objMo12199O2), "rewards card brand text drawable"), null, null, 0.0f, null, interfaceC3048aMo12172C, 48, Constants.SWIPE_MIN_DISTANCE);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32179k.m95247t(constraintLayoutScope, c3662g, num, c3662g2, num2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m95247t(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, Integer num, C3662g c3662g2, Integer num2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95246s(constraintLayoutScope, c3662g, num, c3662g2, num2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m95248u(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        float f14 = 12;
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), C42759h.m134762p(f14), 0.0f, 4, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), C42759h.m134762p(f14), 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m95249v(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        float f14 = 12;
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), C42759h.m134762p(f14), 0.0f, 4, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), C42759h.m134762p(f14), 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m95250w(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1927765190);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1927765190, i15, -1, "com.eg.shareduicomponents.loyalty.rewards.TopScrim (FullBleedRewardsCard.kt:147)");
            }
            Modifier modifierM243247d = C77517d.m243247d(C2043r1.m7571f(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(74)), 0.0f, 1, null), C72049a.m224845b(AbstractC3154b0.INSTANCE, C77517d.m243249f(interfaceC3048aMo12172C, 0)), 0.0f, 0, 6, null);
            interfaceC3048aMo12172C.mo12271u(-1442255334);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hi2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32179k.m95251x((C3660f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(constraintLayoutScope.m15580o(modifierM243247d, c3662g, (Function1) objMo12199O), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32179k.m95252y(constraintLayoutScope, c3662g, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m95251x(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m95252y(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95250w(constraintLayoutScope, c3662g, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
