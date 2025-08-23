package lj2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cj2.C8290c;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import db3.C21584o;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj2.C44120v;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: VideoExperiencePostFooter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lod0/a$v;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lcj2/c;", "intentLauncher", "", "b", "(Lod0/a$v;Landroidx/compose/ui/Modifier;Lcj2/c;Landroidx/compose/runtime/a;II)V", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lj2.v */
/* loaded from: classes2.dex */
public final class C44120v {

    /* compiled from: VideoExperiencePostFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lj2.v$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f176903d;

        /* renamed from: e */
        public final /* synthetic */ VideoExperienceCarousalQuery.ImmersiveViewElement f176904e;

        /* renamed from: f */
        public final /* synthetic */ C8290c f176905f;

        public a(Modifier modifier, VideoExperienceCarousalQuery.ImmersiveViewElement immersiveViewElement, C8290c c8290c) {
            this.f176903d = modifier;
            this.f176904e = immersiveViewElement;
            this.f176905f = c8290c;
        }

        /* renamed from: m */
        public static final Unit m138639m(VideoExperienceCarousalQuery.ImmersiveViewElement immersiveViewElement, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String contentOverlayAccessibility = immersiveViewElement.getContentOverlayAccessibility();
            if (contentOverlayAccessibility == null) {
                contentOverlayAccessibility = "";
            }
            C77035t.m241632d0(semantics, contentOverlayAccessibility);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m138640n(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m138641r(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m138642v(VideoExperienceCarousalQuery.ImmersiveViewElement immersiveViewElement, InterfaceC77038w semantics) {
            String accessibility;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            VideoExperienceCarousalQuery.PostSummary postSummary = immersiveViewElement.getPostSummary();
            if (postSummary == null || (accessibility = postSummary.getAccessibility()) == null) {
                accessibility = "";
            }
            C77035t.m241632d0(semantics, accessibility);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m138643k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m138643k(InterfaceC3048a interfaceC3048a, int i14) {
            C18518c c18518c;
            int i15;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1772836869, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.VideoExperiencePostFooter.<anonymous> (VideoExperiencePostFooter.kt:33)");
            }
            Modifier modifier = this.f176903d;
            interfaceC3048a.mo12271u(1981276686);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f176904e);
            final VideoExperienceCarousalQuery.ImmersiveViewElement immersiveViewElement = this.f176904e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44120v.a.m138639m(immersiveViewElement, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(modifier, true, (Function1) objMo12199O), "VideoExperiencePostFooter");
            final VideoExperienceCarousalQuery.ImmersiveViewElement immersiveViewElement2 = this.f176904e;
            C8290c c8290c = this.f176905f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c2.m48112A5(interfaceC3048a, i16), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            VideoExperienceCarousalQuery.AffiliateProfile affiliateProfile = immersiveViewElement2.getAffiliateProfile();
            interfaceC3048a.mo12271u(-924108329);
            if (affiliateProfile != null) {
                C44125x0.m138652i(immersiveViewElement2.getAffiliateProfile(), c8290c, interfaceC3048a, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            Modifier modifierM7352o2 = C1998d1.m7352o(companion3, 0.0f, 0.0f, c18518c2.m48112A5(interfaceC3048a, i16), 0.0f, 11, null);
            interfaceC3048a.mo12271u(1674081108);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(immersiveViewElement2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lj2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44120v.a.m138642v(immersiveViewElement2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(FocusableKt.m6657c(C77028m.m241497e(modifierM7352o2, true, (Function1) objMo12199O2), true, null, 2, null), "VideoExperiencePostSummaryPrimaryText");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            VideoExperienceCarousalQuery.PostSummary postSummary = immersiveViewElement2.getPostSummary();
            String primaryText = postSummary != null ? postSummary.getPrimaryText() : null;
            interfaceC3048a.mo12271u(-924087552);
            if (primaryText == null) {
                c18518c = c18518c2;
                i15 = i16;
            } else {
                AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
                int iM99604b = C33529t.INSTANCE.m99604b();
                Modifier modifierM6657c = FocusableKt.m6657c(companion3, false, null, 2, null);
                interfaceC3048a.mo12271u(-71879157);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: lj2.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C44120v.a.m138641r((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                c18518c = c18518c2;
                i15 = i16;
                C18465v0.m46468a(primaryText, eVar, C1998d1.m7352o(C77028m.m241495c(modifierM6657c, (Function1) objMo12199O3), 0.0f, 0.0f, 0.0f, c18518c2.m48517z5(interfaceC3048a, i16), 7, null), iM99604b, 2, null, interfaceC3048a, (AbstractC52073a.e.f208129f << 3) | 27648, 32);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            VideoExperienceCarousalQuery.PostSummary postSummary2 = immersiveViewElement2.getPostSummary();
            String secondaryText = postSummary2 != null ? postSummary2.getSecondaryText() : null;
            interfaceC3048a.mo12271u(-924065677);
            if (secondaryText != null) {
                AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null);
                Modifier modifierM6657c2 = FocusableKt.m6657c(C3519q2.m15206a(C1998d1.m7352o(companion3, 0.0f, c18518c.m48469t5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), "VideoExperiencePostSummarySecondaryText"), false, null, 2, null);
                interfaceC3048a.mo12271u(-71853525);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: lj2.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C44120v.a.m138640n((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(secondaryText, bVar, C77028m.m241495c(modifierM6657c2, (Function1) objMo12199O4), 0, 1, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 24576, 40);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048a, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, companion3);
            Function0<InterfaceC3377c> function0M14357a4 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion2.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion2.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, C1998d1.m7352o(companion3, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 11, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a5 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion2.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion2.m14362f());
            VideoExperienceCarousalQuery.PostSummary postSummary3 = immersiveViewElement2.getPostSummary();
            interfaceC3048a.mo12271u(-71844088);
            if (postSummary3 != null) {
                C44099k0.m138546G(immersiveViewElement2.getPostSummary(), interfaceC3048a, 0);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: b */
    public static final void m138633b(@NotNull final VideoExperienceCarousalQuery.ImmersiveViewElement data, Modifier modifier, C8290c c8290c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1931506233);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c8290c) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                c8290c = C8290c.f42521a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1931506233, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.VideoExperiencePostFooter (VideoExperiencePostFooter.kt:31)");
            }
            C21575f.m63405d(C21584o.m63419a(interfaceC3048aMo12172C, 0), C76975c.m241308e(1772836869, true, new a(modifier, data, c8290c), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final C8290c c8290c2 = c8290c;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44120v.m138634c(data, modifier2, c8290c2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m138634c(VideoExperienceCarousalQuery.ImmersiveViewElement immersiveViewElement, Modifier modifier, C8290c c8290c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138633b(immersiveViewElement, modifier, c8290c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
