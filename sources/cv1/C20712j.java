package cv1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42760i;
import p396l2.C42762k;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.CreditCardAwarenessPlacementQuery;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import re.CreditCardPlainText;
import re.CreditCardSpannableText;
import su1.C69760i0;
import su1.C69772m0;
import su1.C69808y0;
import vb3.EnumC77608b;

/* compiled from: AwarenessPlacementContent.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001c\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwb/t$d;", "data", "", "j", "(Lwb/t$d;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lre/lq;", "Lmd3/a;", "defaultTextStyle", "p", "(Landroidx/compose/ui/Modifier;Lre/lq;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Lre/np;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lre/np;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Ll2/k;", "parentContainerSizeDp", "Lke/c2;", "backgroundImage", "overlayImage", "t", "(Landroidx/compose/ui/Modifier;JLke/c2;Lke/c2;Landroidx/compose/runtime/a;II)V", "Lwb/t$f;", "r", "(Landroidx/compose/ui/Modifier;Lwb/t$f;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "parentContainerWidthDp", "z", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", OTUXParamsKeys.OT_UX_WIDTH, "", "B", "(F)F", "containerSizeDp", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cv1.j */
/* loaded from: classes18.dex */
public final class C20712j {

    /* compiled from: AwarenessPlacementContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cv1.j$a */
    public static final class a implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final a f71422d = new a();

        /* renamed from: a */
        public final void m60682a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m60682a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AwarenessPlacementContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cv1.j$b */
    public static final class b implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f71423d;

        public b(C3662g c3662g) {
            this.f71423d = c3662g;
        }

        /* renamed from: a */
        public final void m60683a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f71423d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m60683a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cv1.j$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f71424d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3673l0 c3673l0) {
            super(1);
            this.f71424d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f71424d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cv1.j$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f71425d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f71426e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f71427f;

        /* renamed from: g */
        public final /* synthetic */ long f71428g;

        /* renamed from: h */
        public final /* synthetic */ Image f71429h;

        /* renamed from: i */
        public final /* synthetic */ float f71430i;

        /* renamed from: j */
        public final /* synthetic */ Image f71431j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, long j14, Image image, float f14, Image image2) {
            super(2);
            this.f71426e = constraintLayoutScope;
            this.f71427f = function0;
            this.f71428g = j14;
            this.f71429h = image;
            this.f71430i = f14;
            this.f71431j = image2;
            this.f71425d = i14;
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
            int helpersHashCode = this.f71426e.getHelpersHashCode();
            this.f71426e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f71426e;
            interfaceC3048a.mo12271u(1187445080);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "awarenessPlacementBackgroundImage");
            interfaceC3048a.mo12271u(-931521222);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = a.f71422d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM60681z = C20712j.m60681z(C3080h.m12844b(constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O)), C42762k.m134793j(this.f71428g));
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            C18399a0.m45666b(new AbstractC62206h.Remote(this.f71429h.m120543g(), false, null, false, 14, null), modifierM60681z, null, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8100);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "awarenessPlacementOverlayImage");
            interfaceC3048a.mo12271u(-931499641);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new b(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7591z = C2043r1.m7591z(C1998d1.m7350m(constraintLayoutScope.m15580o(modifierM15206a2, c3662gM15584b, (Function1) objMo12199O2), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 1, null), 0.0f, 0.0f, 0.0f, this.f71430i, 7, null);
            EnumC62201c enumC62201c2 = EnumC62201c.f247586d;
            C18399a0.m45666b(new AbstractC62206h.Remote(this.f71431j.m120543g(), false, null, false, 12, null), modifierM7591z, null, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), enumC62199a, null, enumC62201c2, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8100);
            interfaceC3048a.mo12262r();
            if (this.f71426e.getHelpersHashCode() != helpersHashCode) {
                this.f71427f.invoke();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m60654A(float f14, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float fM60655B = m60655B(f14);
        float density = graphicsLayer.getDensity() * 60.0f;
        graphicsLayer.mo13171j(fM60655B);
        graphicsLayer.mo13174l(fM60655B);
        graphicsLayer.mo13176m(((-density) * fM60655B) + density);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final float m60655B(float f14) {
        if (f14 < 520.0f) {
            return 1.7f;
        }
        if (f14 < 780.0f) {
            return 1.6f;
        }
        return f14 < 880.0f ? 1.5f : 1.0f;
    }

    /* renamed from: j */
    public static final void m60665j(@NotNull final CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(271577372);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(271577372, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.awareness.AwarenessPlacementContent (AwarenessPlacementContent.kt:50)");
            }
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(678741048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42762k.m134786c(C42762k.INSTANCE.m134798b()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(430702681);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: cv1.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C20712j.m60667l((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion2, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(430708383);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC42755d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: cv1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C20712j.m60668m(interfaceC42755d, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM241495c, (Function1) objMo12199O3);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14150a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m60675t(null, m60666k(interfaceC53449i1), data.getBackgroundImage().getImage(), data.getImage().getImage(), interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7538e, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), companion3.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            CreditCardAwarenessPlacementQuery.Badge badge = data.getBadge();
            C69772m0.m217853b(null, badge != null ? badge.getEgdsStandardBadge() : null, EnumC77608b.f316456j, interfaceC3048aMo12172C, 384, 1);
            m60671p(null, data.getStylizedHeading().getCreditCardSpannableText(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 6, 1);
            CreditCardAwarenessPlacementQuery.SubHeading subHeading = data.getSubHeading();
            m60677v(null, subHeading != null ? subHeading.getCreditCardPlainText() : null, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 6, 1);
            interfaceC3048aMo12172C.mo12244l();
            m60673r(null, data.getCtaIcon(), interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cv1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20712j.m60669n(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final long m60666k(InterfaceC53449i1<C42762k> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: l */
    public static final Unit m60667l(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "awarenessPlacementContent");
        C77035t.m241632d0(clearAndSetSemantics, "");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m60668m(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m60670o(interfaceC53449i1, C42760i.m134774b(interfaceC42755d.mo6764w(C42769r.m134846g(it.mo14052b())), interfaceC42755d.mo6764w(C42769r.m134845f(it.mo14052b()))));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m60669n(CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement creditCardAwarenessPlacement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60665j(creditCardAwarenessPlacement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m60670o(InterfaceC53449i1<C42762k> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42762k.m134786c(j14));
    }

    /* renamed from: p */
    public static final void m60671p(Modifier modifier, final CreditCardSpannableText creditCardSpannableText, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(330852730);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(creditCardSpannableText) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(330852730, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.awareness.Heading (AwarenessPlacementContent.kt:106)");
            }
            C69808y0.m217908j(C3519q2.m15206a(modifier3, "awarenessPlacementHeading"), creditCardSpannableText, true, null, abstractC52073a, null, interfaceC3048aMo12172C, (i16 & 112) | 384 | (AbstractC52073a.f208120e << 12) | (57344 & (i16 << 6)), 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cv1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20712j.m60672q(modifier2, creditCardSpannableText, abstractC52073a, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m60672q(Modifier modifier, CreditCardSpannableText creditCardSpannableText, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60671p(modifier, creditCardSpannableText, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m60673r(final Modifier modifier, final CreditCardAwarenessPlacementQuery.CtaIcon ctaIcon, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-265853587);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(ctaIcon) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-265853587, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.awareness.Icon (AwarenessPlacementContent.kt:200)");
            }
            Icon icon = ctaIcon != null ? ctaIcon.getIcon() : null;
            if (icon != null) {
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "awarenessPlacementIcon");
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C69760i0.m217830c(C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18), 1, null), icon, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cv1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20712j.m60674s(modifier, ctaIcon, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m60674s(Modifier modifier, CreditCardAwarenessPlacementQuery.CtaIcon ctaIcon, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60673r(modifier, ctaIcon, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60675t(androidx.compose.p019ui.Modifier r25, final long r26, final ke.Image r28, final ke.Image r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cv1.C20712j.m60675t(androidx.compose.ui.Modifier, long, ke.c2, ke.c2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m60676u(Modifier modifier, long j14, Image image, Image image2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60675t(modifier, j14, image, image2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m60677v(Modifier modifier, final CreditCardPlainText creditCardPlainText, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1748091434);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(creditCardPlainText) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1748091434, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.awareness.SubHeading (AwarenessPlacementContent.kt:120)");
            }
            if (creditCardPlainText != null && !StringsKt.m130339n0(creditCardPlainText.getText())) {
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(modifier3, false, null, 3, null), "awarenessPlacementSubHeading");
                interfaceC3048aMo12172C.mo12271u(1769397367);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cv1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C20712j.m60678w(creditCardPlainText, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(creditCardPlainText.getText(), abstractC52073a, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | ((i16 >> 3) & 112), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cv1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20712j.m60679x(modifier2, creditCardPlainText, abstractC52073a, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m60678w(CreditCardPlainText creditCardPlainText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = creditCardPlainText.getAccessibility();
        if (accessibility == null) {
            accessibility = creditCardPlainText.getText();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m60679x(Modifier modifier, CreditCardPlainText creditCardPlainText, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60677v(modifier, creditCardPlainText, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Modifier m60681z(Modifier modifier, final float f14) {
        return C3244y0.m13758a(modifier, new Function1() { // from class: cv1.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20712j.m60654A(f14, (InterfaceC3247z0) obj);
            }
        });
    }
}
