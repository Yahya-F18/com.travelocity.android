package tr2;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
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
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import dq1.C22960f;
import js2.C37957e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EGDSCardContent;
import sb3.EnumC68180e;
import z20.AdTransparencyTrigger;
import z20.SponsoredContentAdBadge;

/* compiled from: BrandResultsListingLodgingAdPhone.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001a\u009d\u0001\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a9\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "heading", "paragraph", "imageUrl", "imageDescription", "standardLogoUrl", "standardLogoDescription", "darkModeLogoUrl", "darkLogoDescription", "Lz20/x1;", "badge", "Lz20/d;", "adTransparencyTrigger", "Lkotlin/Function0;", "", "onClick", "onImageClick", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz20/x1;Lz20/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "url", "contentDescription", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tr2.y */
/* loaded from: classes2.dex */
public final class C74079y {

    /* compiled from: BrandResultsListingLodgingAdPhone.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tr2.y$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f299312d;

        /* renamed from: e */
        public final /* synthetic */ String f299313e;

        /* renamed from: f */
        public final /* synthetic */ String f299314f;

        /* renamed from: g */
        public final /* synthetic */ String f299315g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f299316h;

        /* renamed from: i */
        public final /* synthetic */ AdTransparencyTrigger f299317i;

        /* renamed from: j */
        public final /* synthetic */ SponsoredContentAdBadge f299318j;

        /* renamed from: k */
        public final /* synthetic */ String f299319k;

        /* renamed from: l */
        public final /* synthetic */ String f299320l;

        /* renamed from: m */
        public final /* synthetic */ String f299321m;

        /* renamed from: n */
        public final /* synthetic */ String f299322n;

        /* renamed from: o */
        public final /* synthetic */ String f299323o;

        /* compiled from: BrandResultsListingLodgingAdPhone.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tr2.y$a$a, reason: collision with other inner class name */
        public static final class C90163a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f299324d;

            public C90163a(C3662g c3662g) {
                this.f299324d = c3662g;
            }

            /* renamed from: a */
            public final void m233582a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                constrainAs.m15651q(constrainAs.getParent().getStart(), this.f299324d.getTop(), this.f299324d.getStart(), this.f299324d.getBottom(), (16128 & 16) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 32) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 64) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 128) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
                InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
                constrainAs.m15652s(companion.m15785a());
                constrainAs.m15655v(companion.m15789e(0.33f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m233582a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: BrandResultsListingLodgingAdPhone.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: tr2.y$a$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f299325d;

            /* renamed from: e */
            public final /* synthetic */ String f299326e;

            /* renamed from: f */
            public final /* synthetic */ String f299327f;

            /* renamed from: g */
            public final /* synthetic */ String f299328g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f299329h;

            /* renamed from: i */
            public final /* synthetic */ AdTransparencyTrigger f299330i;

            /* renamed from: j */
            public final /* synthetic */ SponsoredContentAdBadge f299331j;

            /* compiled from: BrandResultsListingLodgingAdPhone.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: tr2.y$a$b$a, reason: collision with other inner class name */
            public static final class C90164a implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ String f299332d;

                /* renamed from: e */
                public final /* synthetic */ String f299333e;

                public C90164a(String str, String str2) {
                    this.f299332d = str;
                    this.f299333e = str2;
                }

                /* renamed from: a */
                public final void m233584a(InterfaceC77038w clearAndSetSemantics) {
                    Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                    String str = this.f299332d;
                    String str2 = this.f299333e;
                    if (str.length() == 0) {
                        str = str2;
                    }
                    C77035t.m241632d0(clearAndSetSemantics, str);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    m233584a(interfaceC77038w);
                    return Unit.f159932a;
                }
            }

            /* compiled from: BrandResultsListingLodgingAdPhone.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: tr2.y$a$b$b, reason: collision with other inner class name */
            public static final class C90165b implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ SponsoredContentAdBadge f299334d;

                public C90165b(SponsoredContentAdBadge sponsoredContentAdBadge) {
                    this.f299334d = sponsoredContentAdBadge;
                }

                /* renamed from: a */
                public final void m233585a(InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C77035t.m241632d0(semantics, C37957e.m113772b(this.f299334d));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    m233585a(interfaceC77038w);
                    return Unit.f159932a;
                }
            }

            /* compiled from: BrandResultsListingLodgingAdPhone.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: tr2.y$a$b$c */
            public static final class c implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ SponsoredContentAdBadge f299335d;

                public c(SponsoredContentAdBadge sponsoredContentAdBadge) {
                    this.f299335d = sponsoredContentAdBadge;
                }

                /* renamed from: a */
                public final void m233586a(InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C77035t.m241632d0(semantics, C37957e.m113772b(this.f299335d));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    m233586a(interfaceC77038w);
                    return Unit.f159932a;
                }
            }

            public b(Modifier modifier, String str, String str2, String str3, Function0<Unit> function0, AdTransparencyTrigger adTransparencyTrigger, SponsoredContentAdBadge sponsoredContentAdBadge) {
                this.f299325d = modifier;
                this.f299326e = str;
                this.f299327f = str2;
                this.f299328g = str3;
                this.f299329h = function0;
                this.f299330i = adTransparencyTrigger;
                this.f299331j = sponsoredContentAdBadge;
            }

            /* renamed from: a */
            public final void m233583a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2105743805, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.lodging.BrandResultsListingLodgingAdPhone.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrandResultsListingLodgingAdPhone.kt:83)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "ImageSection");
                Modifier modifier = this.f299325d;
                String str = this.f299326e;
                String str2 = this.f299327f;
                String str3 = this.f299328g;
                Function0<Unit> function0 = this.f299329h;
                AdTransparencyTrigger adTransparencyTrigger = this.f299330i;
                SponsoredContentAdBadge sponsoredContentAdBadge = this.f299331j;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                interfaceC3048a.mo12271u(-1322596754);
                boolean zMo12268t = interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12268t(str2);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90164a(str, str2);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C74079y.m233579i(C77028m.m241495c(modifier, (Function1) objMo12199O), str3, str, function0, interfaceC3048a, 0, 0);
                String text = sponsoredContentAdBadge != null ? sponsoredContentAdBadge.getText() : null;
                interfaceC3048a.mo12271u(-1322578370);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(sponsoredContentAdBadge);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C90165b(sponsoredContentAdBadge);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierMo7508d = c2024l.mo7508d(C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), companion2.m12801d());
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierMo7508d, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 6, null);
                interfaceC3048a.mo12271u(-1322563714);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(sponsoredContentAdBadge);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new c(sponsoredContentAdBadge);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C22960f.m67283b(adTransparencyTrigger, text, modifierM7352o, C1998d1.m7352o(c2024l.mo7508d(C77028m.m241498f(companion, false, (Function1) objMo12199O3, 1, null), companion2.m12801d()), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m233583a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: BrandResultsListingLodgingAdPhone.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tr2.y$a$c */
        public static final class c implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f299336d;

            public c(C3662g c3662g) {
                this.f299336d = c3662g;
            }

            /* renamed from: a */
            public final void m233587a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                AbstractC3668j.HorizontalAnchor top = constrainAs.getParent().getTop();
                AbstractC3668j.HorizontalAnchor bottom = constrainAs.getParent().getBottom();
                constrainAs.m15651q(this.f299336d.getEnd(), top, constrainAs.getParent().getEnd(), bottom, (16128 & 16) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 32) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 64) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 128) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
                InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
                constrainAs.m15652s(companion.m15788d());
                constrainAs.m15655v(companion.m15789e(0.67f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m233587a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: BrandResultsListingLodgingAdPhone.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: tr2.y$a$d */
        public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f299337d;

            /* renamed from: e */
            public final /* synthetic */ String f299338e;

            /* renamed from: f */
            public final /* synthetic */ String f299339f;

            /* renamed from: g */
            public final /* synthetic */ String f299340g;

            /* renamed from: h */
            public final /* synthetic */ String f299341h;

            /* renamed from: i */
            public final /* synthetic */ String f299342i;

            /* compiled from: BrandResultsListingLodgingAdPhone.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: tr2.y$a$d$a, reason: collision with other inner class name */
            public static final class C90166a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ String f299343d;

                /* renamed from: e */
                public final /* synthetic */ String f299344e;

                /* renamed from: f */
                public final /* synthetic */ String f299345f;

                /* renamed from: g */
                public final /* synthetic */ String f299346g;

                /* renamed from: h */
                public final /* synthetic */ String f299347h;

                /* renamed from: i */
                public final /* synthetic */ String f299348i;

                public C90166a(String str, String str2, String str3, String str4, String str5, String str6) {
                    this.f299343d = str;
                    this.f299344e = str2;
                    this.f299345f = str3;
                    this.f299346g = str4;
                    this.f299347h = str5;
                    this.f299348i = str6;
                }

                /* renamed from: a */
                public final void m233589a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1251122451, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.lodging.BrandResultsListingLodgingAdPhone.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrandResultsListingLodgingAdPhone.kt:135)");
                    }
                    C74074t.m233561q(!C2654u.m10476a(interfaceC3048a, 0) ? this.f299343d : this.f299344e, !C2654u.m10476a(interfaceC3048a, 0) ? this.f299345f : this.f299346g, this.f299347h, this.f299348i, C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), false, false, null, interfaceC3048a, 0, 224);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m233589a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public d(String str, String str2, String str3, String str4, String str5, String str6) {
                this.f299337d = str;
                this.f299338e = str2;
                this.f299339f = str3;
                this.f299340g = str4;
                this.f299341h = str5;
                this.f299342i = str6;
            }

            /* renamed from: a */
            public final void m233588a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2058362107, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.lodging.BrandResultsListingLodgingAdPhone.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrandResultsListingLodgingAdPhone.kt:127)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(companion, 0.0f, 1, null), "DetailsSection");
                String str = this.f299337d;
                String str2 = this.f299338e;
                String str3 = this.f299339f;
                String str4 = this.f299340g;
                String str5 = this.f299341h;
                String str6 = this.f299342i;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
                C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(1251122451, true, new C90166a(str, str2, str3, str4, str5, str6), interfaceC3048a, 54), 2, null), C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048a, EGDSCardContent.f272734d | 48, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m233588a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tr2.y$a$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f299349d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3673l0 c3673l0) {
                super(1);
                this.f299349d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f299349d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: tr2.y$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f299350d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f299351e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f299352f;

            /* renamed from: g */
            public final /* synthetic */ Modifier f299353g;

            /* renamed from: h */
            public final /* synthetic */ String f299354h;

            /* renamed from: i */
            public final /* synthetic */ String f299355i;

            /* renamed from: j */
            public final /* synthetic */ String f299356j;

            /* renamed from: k */
            public final /* synthetic */ Function0 f299357k;

            /* renamed from: l */
            public final /* synthetic */ AdTransparencyTrigger f299358l;

            /* renamed from: m */
            public final /* synthetic */ SponsoredContentAdBadge f299359m;

            /* renamed from: n */
            public final /* synthetic */ String f299360n;

            /* renamed from: o */
            public final /* synthetic */ String f299361o;

            /* renamed from: p */
            public final /* synthetic */ String f299362p;

            /* renamed from: q */
            public final /* synthetic */ String f299363q;

            /* renamed from: r */
            public final /* synthetic */ String f299364r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Modifier modifier, String str, String str2, String str3, Function0 function02, AdTransparencyTrigger adTransparencyTrigger, SponsoredContentAdBadge sponsoredContentAdBadge, String str4, String str5, String str6, String str7, String str8) {
                super(2);
                this.f299351e = constraintLayoutScope;
                this.f299352f = function0;
                this.f299353g = modifier;
                this.f299354h = str;
                this.f299355i = str2;
                this.f299356j = str3;
                this.f299357k = function02;
                this.f299358l = adTransparencyTrigger;
                this.f299359m = sponsoredContentAdBadge;
                this.f299360n = str4;
                this.f299361o = str5;
                this.f299362p = str6;
                this.f299363q = str7;
                this.f299364r = str8;
                this.f299350d = i14;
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
                int helpersHashCode = this.f299351e.getHelpersHashCode();
                this.f299351e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f299351e;
                interfaceC3048a.mo12271u(-1197960406);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(1208283486);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90163a(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                EGDSCardContent eGDSCardContent = new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(2105743805, true, new b(this.f299353g, this.f299354h, this.f299355i, this.f299356j, this.f299357k, this.f299358l, this.f299359m), interfaceC3048a, 54));
                int i15 = EGDSCardContent.f272734d;
                C18436j.m46011a(eGDSCardContent, modifierM15580o, interfaceC3048a, i15, 0);
                interfaceC3048a.mo12271u(1208360140);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new c(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(2058362107, true, new d(this.f299360n, this.f299361o, this.f299362p, this.f299363q, this.f299355i, this.f299364r), interfaceC3048a, 54), 2, null), constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O2), interfaceC3048a, i15, 0);
                interfaceC3048a.mo12262r();
                if (this.f299351e.getHelpersHashCode() != helpersHashCode) {
                    this.f299352f.invoke();
                }
            }
        }

        public a(Modifier modifier, String str, String str2, String str3, Function0<Unit> function0, AdTransparencyTrigger adTransparencyTrigger, SponsoredContentAdBadge sponsoredContentAdBadge, String str4, String str5, String str6, String str7, String str8) {
            this.f299312d = modifier;
            this.f299313e = str;
            this.f299314f = str2;
            this.f299315g = str3;
            this.f299316h = function0;
            this.f299317i = adTransparencyTrigger;
            this.f299318j = sponsoredContentAdBadge;
            this.f299319k = str4;
            this.f299320l = str5;
            this.f299321m = str6;
            this.f299322n = str7;
            this.f299323o = str8;
        }

        /* renamed from: a */
        public final void m233581a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(324801720, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.lodging.BrandResultsListingLodgingAdPhone.<anonymous> (BrandResultsListingLodgingAdPhone.kt:62)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            Modifier modifier = this.f299312d;
            String str = this.f299313e;
            String str2 = this.f299314f;
            String str3 = this.f299315g;
            Function0<Unit> function0 = this.f299316h;
            AdTransparencyTrigger adTransparencyTrigger = this.f299317i;
            SponsoredContentAdBadge sponsoredContentAdBadge = this.f299318j;
            String str4 = this.f299319k;
            String str5 = this.f299320l;
            String str6 = this.f299321m;
            String str7 = this.f299322n;
            String str8 = this.f299323o;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new f(constraintLayoutScope, 6, pairM15574j.m122968b(), modifier, str, str2, str3, function0, adTransparencyTrigger, sponsoredContentAdBadge, str4, str5, str6, str7, str8)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m233581a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0132  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233575e(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, @org.jetbrains.annotations.NotNull final java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, z20.SponsoredContentAdBadge r41, final z20.AdTransparencyTrigger r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tr2.C74079y.m233575e(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, z20.x1, z20.d, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m233576f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m233577g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m233578h(Modifier modifier, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger adTransparencyTrigger, Function0 function0, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m233575e(modifier, str, str2, str3, str4, str5, str6, str7, str8, sponsoredContentAdBadge, adTransparencyTrigger, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233579i(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tr2.C74079y.m233579i(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m233580j(Modifier modifier, String str, String str2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233579i(modifier, str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
