package kotlin;

import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3088p;
import androidx.compose.p019ui.graphics.ColorKt;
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
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import io.ably.lib.transport.Defaults;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import xa3.C81911b;
import za3.C87006f;

/* compiled from: CuratedTripsHomeLoadingView.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0003\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u000f\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\u0007\u001a\u000f\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u0007\u001a\u000f\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\f\u0010\u0004\u001a\u000f\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\u0007\u001a\u000f\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u0007\u001a)\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismiss", "D", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "A", "r", "(Landroidx/compose/runtime/a;I)V", "L", "R", "N", "P", "x", Defaults.ABLY_VERSION_PARAM, "t", "Landroidx/compose/ui/Modifier;", "modifier", "H", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.h1, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90442h1 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h1$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f279916d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f279916d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f279916d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.h1$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f279917d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f279918e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f279919f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f279920g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Function0 function02) {
            super(2);
            this.f279918e = constraintLayoutScope;
            this.f279919f = function0;
            this.f279920g = function02;
            this.f279917d = i14;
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
            int helpersHashCode = this.f279918e.getHelpersHashCode();
            this.f279918e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f279918e;
            interfaceC3048a.mo12271u(-975069037);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-31452325);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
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
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(C3088p.m12868a(companion, 180.0f), 0.0f, 1, null), "curated_trips_scrim_1");
            C69853b c69853b = C69853b.f279778a;
            AbstractC6422c.a aVar = new AbstractC6422c.a(new AbstractC6420a.b(c69853b.m217987a()));
            int i15 = AbstractC6422c.a.f33425b;
            C81911b.m259384a(aVar, modifierM15206a, null, interfaceC3048a, i15 | 48, 4);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(-31426599);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = d.f279922d;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O2);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C90442h1.m218095H(C1998d1.m7352o(modifierM15580o2, c18518c.m48120B5(interfaceC3048a, i16), c18518c.m48477u5(interfaceC3048a, i16), 0.0f, c18518c.m48120B5(interfaceC3048a, i16), 4, null), this.f279920g, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(-31414771);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new e(c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o3 = constraintLayoutScope.m15580o(companion, c3662gM15586d, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o3);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69853b.m217988b())), C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "curated_trips_scrim_2"), null, interfaceC3048a, i15 | 48, 4);
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69853b.m217989c())), C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "curated_trips_scrim_3"), null, interfaceC3048a, i15 | 48, 4);
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69853b.m217990d())), C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "curated_trips_scrim_4"), null, interfaceC3048a, i15 | 48, 4);
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69853b.m217991e())), C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "curated_trips_scrim_5"), null, interfaceC3048a, i15 | 48, 4);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(-31374842);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion4.m12453a()) {
                objMo12199O4 = f.f279924d;
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O4), 0.0f, 1, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7561E);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C90442h1.m218129v(interfaceC3048a, 0);
            C90442h1.m218127t(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f279918e.getHelpersHashCode() != helpersHashCode) {
                this.f279919f.invoke();
            }
        }
    }

    /* compiled from: CuratedTripsHomeLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h1$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f279921d;

        public c(C3662g c3662g) {
            this.f279921d = c3662g;
        }

        /* renamed from: a */
        public final void m218134a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f279921d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f279921d.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218134a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHomeLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h1$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final d f279922d = new d();

        /* renamed from: a */
        public final void m218135a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218135a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHomeLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h1$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f279923d;

        public e(C3662g c3662g) {
            this.f279923d = c3662g;
        }

        /* renamed from: a */
        public final void m218136a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f279923d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f279923d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f279923d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f279923d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218136a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHomeLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h1$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final f f279924d = new f();

        /* renamed from: a */
        public final void m218137a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218137a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHomeLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h1$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f279925d;

        public g(Function0<Unit> function0) {
            this.f279925d = function0;
        }

        /* renamed from: a */
        public final void m218138a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1210663426, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHomeLoadingViewSheet.<anonymous> (CuratedTripsHomeLoadingView.kt:78)");
            }
            C90442h1.m218088A(this.f279925d, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218138a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m218088A(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1015427770);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1639043177);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sv1.a1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90442h1.m218089B();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1015427770, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHomeLoadingView (CuratedTripsHomeLoadingView.kt:85)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), "curated_trips_home_loading_view");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m218131x(function0, interfaceC3048aMo12172C, i16 & 14, 0);
            m218125r(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218090C(function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m218089B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m218090C(Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218088A(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m218091D(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1212240631);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-563534514);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sv1.q0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90442h1.m218092E();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1212240631, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHomeLoadingViewSheet (CuratedTripsHomeLoadingView.kt:71)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "curated_trips_home_loading_view_sheet");
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1210663426, true, new g(function0), interfaceC3048aMo12172C, 54));
            interfaceC3048aMo12172C.mo12271u(-563523827);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sv1.y0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90442h1.m218093F();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(modifierM15206a, null, (Function0) objMo12199O2, cVar, false, true, interfaceC3048aMo12172C, (AbstractC7990d.c.f41033d << 9) | 221574, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218094G(function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m218092E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m218093F() {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m218094G(Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218091D(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218095H(androidx.compose.p019ui.Modifier r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90442h1.m218095H(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m218096I() {
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m218097J(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m218098K(Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218095H(modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m218099L(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(657561516);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(657561516, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsTopDivider (CuratedTripsHomeLoadingView.kt:117)");
            }
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_top_divider"), 0.0f, 1, null), C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(1376447289);
            long jM47598h = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C18516a.f60310a.m47598h(interfaceC3048aMo12172C, C18516a.f60311b) : ColorKt.Color(4294618880L);
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C1882e.m6778d(modifierM7574i, jM47598h, null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218100M(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m218100M(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218099L(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m218101N(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(984233364);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(984233364, i14, -1, "com.eg.shareduicomponents.curatedtrips.DescriptionTextLoadingView (CuratedTripsHomeLoadingView.kt:148)");
            }
            int i15 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48493w5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), "curated_trips_description_text_loading_view_1");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            EnumC21643f enumC21643f = EnumC21643f.f74848f;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            float f14 = 10;
            float f15 = i15;
            AbstractC21638a.SizeValue sizeValue = new AbstractC21638a.SizeValue(C42759h.m134762p(f14), C42759h.m134762p(C42759h.m134762p(f15) - c18518c.m48493w5(interfaceC3048aMo12172C, i16)), null);
            int i17 = AbstractC21638a.SizeValue.f74827c;
            C18449p0.m46231a(enumC21643f, enumC21639b, sizeValue, interfaceC3048aMo12172C, (i17 << 6) | 54, 0);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), "curated_trips_description_text_loading_view_2");
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18449p0.m46231a(enumC21643f, enumC21639b, new AbstractC21638a.SizeValue(C42759h.m134762p(f14), C42759h.m134762p(C42759h.m134762p(f15) - c18518c.m48493w5(interfaceC3048aMo12172C, i16)), null), interfaceC3048aMo12172C, (i17 << 6) | 54, 0);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM15206a3 = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), "curated_trips_description_text_loading_view_3");
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a3);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218102O(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m218102O(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218101N(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m218103P(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(505890113);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(505890113, i14, -1, "com.eg.shareduicomponents.curatedtrips.HeaderTextLoadingView (CuratedTripsHomeLoadingView.kt:198)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i15), c18518c.m48501x5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 12, null), "curated_trips_header_text_loading_view_1");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            EnumC21643f enumC21643f = EnumC21643f.f74846d;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            C18449p0.m46231a(enumC21643f, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i15), c18518c.m48517z5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 12, null), "curated_trips_skeleton_box");
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18449p0.m46231a(EnumC21643f.f74847e, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218104Q(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m218104Q(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218103P(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m218105R(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(119009004);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(119009004, i14, -1, "com.eg.shareduicomponents.curatedtrips.MapContainerLoadingView (CuratedTripsHomeLoadingView.kt:129)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_maps_loading_view");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C3080h.m12843a(C2012h.m7455b(C2043r1.m7573h(C1998d1.m7351n(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i15), c18518c.m48477u5(interfaceC3048aMo12172C, i15), c18518c.m48144E5(interfaceC3048aMo12172C, i15), c18518c.m48477u5(interfaceC3048aMo12172C, i15)), 0.0f, 1, null), 1.0f, false, 2, null), C2329e.m8720d(C42759h.m134762p(16))), ColorKt.Color(4289967027L), null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218106S(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m218106S(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218105R(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m218125r(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1988600046);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1988600046, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsBottomLoadingView (CuratedTripsHomeLoadingView.kt:99)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_bottom_loading_view");
            interfaceC3048aMo12172C.mo12271u(1313816817);
            long jM47711l5 = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C18516a.f60310a.m47711l5(interfaceC3048aMo12172C, C18516a.f60311b) : ColorKt.Color(4294965721L);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(modifierM15206a, jM47711l5, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m218099L(interfaceC3048aMo12172C, 0);
            m218103P(interfaceC3048aMo12172C, 0);
            m218101N(interfaceC3048aMo12172C, 0);
            m218105R(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218126s(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m218126s(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218125r(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m218127t(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-545822319);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-545822319, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroDescriptionLoadingView (CuratedTripsHomeLoadingView.kt:351)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_hero_description"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i15), c18518c.m48136D5(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48501x5(interfaceC3048aMo12172C, i15), 4, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218128u(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m218128u(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218127t(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m218129v(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2027394665);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2027394665, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroHeadingLoadingView (CuratedTripsHomeLoadingView.kt:320)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i15), c18518c.m48501x5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 12, null), "curated_trips_hero_heading_1");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i15), c18518c.m48517z5(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i15), 4, null), "curated_trips_hero_heading_2");
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218130w(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m218130w(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218129v(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m218131x(Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Function0<Unit> function02;
        int i16;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(262711807);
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
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1653635132);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sv1.c1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90442h1.m218132y();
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
                C3049b.m12472S(262711807, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroLoadingView (CuratedTripsHomeLoadingView.kt:228)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7574i(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_hero_home_view"), 0.0f, 1, null), C42759h.m134762p(C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp) * 0.9f)), ColorKt.Color(4289967027L), null, 2, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM6778d, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), function03)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function02 = function03;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90442h1.m218133z(function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m218132y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m218133z(Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218131x(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
