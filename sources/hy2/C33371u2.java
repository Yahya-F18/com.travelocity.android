package hy2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: RomieToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "enableBackHandler", "Ln0/i1;", "isWebViewOpen", "Lkotlin/Function0;", "", "onCloseClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLn0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy2.u2 */
/* loaded from: classes2.dex */
public final class C33371u2 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f125813d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f125813d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f125813d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.u2$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f125814d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f125815e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f125816f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f125817g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f125818h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Function0 function02, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f125815e = constraintLayoutScope;
            this.f125816f = function0;
            this.f125817g = function02;
            this.f125818h = interfaceC53449i1;
            this.f125814d = i14;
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
            int helpersHashCode = this.f125815e.getHelpersHashCode();
            this.f125815e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f125815e;
            interfaceC3048a.mo12271u(1414578154);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            EnumC82438h enumC82438h = EnumC82438h.f340257k;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__arrow_back, null, 2, null), null, false, false, false, null, 124, null);
            Function0 function0 = this.f125817g;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-231452655);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(-231445287);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = d.f125820d;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C77028m.m241498f(modifierM15580o, false, (Function1) objMo12199O2, 1, null), null, interfaceC3048a, 0, 8);
            int i15 = C18515R.drawable.mark__romie__symbol;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(companion, c18518c.m48247R4(interfaceC3048a, i16)), c18518c.m48247R4(interfaceC3048a, i16));
            interfaceC3048a.mo12271u(-231434551);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new e(c3662gM15583a, c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C18430g0.m45932a(i15, constraintLayoutScope.m15580o(modifierM7574i, c3662gM15584b, (Function1) objMo12199O3), "Romie logo", interfaceC3048a, 384, 0);
            interfaceC3048a.mo12271u(-231423742);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new f(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O4), c18518c.m48120B5(interfaceC3048a, i16), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            C33519j.Companion companion4 = C33519j.INSTANCE;
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d, null, companion4.m99528d(), null, 10, null);
            interfaceC3048a.mo12271u(-862902233);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = g.f125824d;
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a("Romie", dVar, C77028m.m241498f(companion, false, (Function1) objMo12199O5, 1, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.d.f208128f << 3) | 6, 56);
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, EnumC52075c.f208143n, companion4.m99528d(), null, 9, null);
            interfaceC3048a.mo12271u(-862888855);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (objMo12199O6 == companion2.m12453a()) {
                objMo12199O6 = h.f125825d;
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a("Beta", bVar, C77028m.m241498f(companion, false, (Function1) objMo12199O6, 1, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 6, 56);
            interfaceC3048a.mo12244l();
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__info_outline, null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048a.mo12271u(-231378723);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (objMo12199O7 == companion2.m12453a()) {
                objMo12199O7 = i.f125826d;
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15586d, (Function1) objMo12199O7);
            interfaceC3048a.mo12271u(-231372963);
            Object objMo12199O8 = interfaceC3048a.mo12199O();
            if (objMo12199O8 == companion2.m12453a()) {
                objMo12199O8 = j.f125827d;
                interfaceC3048a.mo12187I(objMo12199O8);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15580o2, false, (Function1) objMo12199O8, 1, null);
            interfaceC3048a.mo12271u(-231369347);
            boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f125818h);
            Object objMo12199O9 = interfaceC3048a.mo12199O();
            if (zMo12268t4 || objMo12199O9 == companion2.m12453a()) {
                objMo12199O9 = new k(this.f125818h);
                interfaceC3048a.mo12187I(objMo12199O9);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O9, modifierM241498f, null, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12262r();
            if (this.f125815e.getHelpersHashCode() != helpersHashCode) {
                this.f125816f.invoke();
            }
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f125819d;

        public c(C3662g c3662g) {
            this.f125819d = c3662g;
        }

        /* renamed from: a */
        public final void m98827a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f125819d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98827a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$d */
    public static final class d implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final d f125820d = new d();

        /* renamed from: a */
        public final void m98828a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Romie Trips");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m98828a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f125821d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f125822e;

        public e(C3662g c3662g, C3662g c3662g2) {
            this.f125821d = c3662g;
            this.f125822e = c3662g2;
        }

        /* renamed from: a */
        public final void m98829a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f125821d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f125822e.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98829a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f125823d;

        public f(C3662g c3662g) {
            this.f125823d = c3662g;
        }

        /* renamed from: a */
        public final void m98830a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f125823d.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98830a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$g */
    public static final class g implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final g f125824d = new g();

        /* renamed from: a */
        public final void m98831a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Romie");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m98831a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$h */
    public static final class h implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final h f125825d = new h();

        /* renamed from: a */
        public final void m98832a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Beta");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m98832a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final i f125826d = new i();

        /* renamed from: a */
        public final void m98833a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98833a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$j */
    public static final class j implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final j f125827d = new j();

        /* renamed from: a */
        public final void m98834a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Romie legal disclaimer button");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m98834a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: RomieToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.u2$k */
    public static final class k implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f125828d;

        public k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f125828d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m98835a() {
            this.f125828d.setValue(Boolean.TRUE);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m98835a();
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98824c(androidx.compose.p019ui.Modifier r17, boolean r18, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33371u2.m98824c(androidx.compose.ui.Modifier, boolean, n0.i1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m98825d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m98826e(Modifier modifier, boolean z14, InterfaceC53449i1 interfaceC53449i1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98824c(modifier, z14, interfaceC53449i1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
