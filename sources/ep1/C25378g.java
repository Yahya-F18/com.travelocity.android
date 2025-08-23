package ep1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import dp1.C22851d;
import dp1.C22864j0;
import ge.EgdsHeading;
import ge.EgdsStylizedText;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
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
import md0.um0;
import md0.xx1;
import md3.AbstractC52073a;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p741xi.ProductSummaryQuery;
import p812zi.ProductAmenitiesSection;
import p812zi.ProductBenefitsSection;
import p812zi.ProductDetailsHeader;
import p812zi.ProductPoliciesSection;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import qq1.C62931l;
import sb3.EGDSCardContent;
import sb3.EnumC68180e;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: ProductSummaryCollapsibleCard.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0012\u001a\u00020\t2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lxi/a$g;", "productSummary", "", "checkoutSessionId", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/xx1;", "lineOfBusinessDomain", "Lkotlin/Function0;", "", "onClick", "h", "(Lxi/a$g;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "j", "(Lxi/a$g;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lxi/a$e;", "footer", PhoneLaunchActivity.TAG, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "l", "(Lxi/a$g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "p", "(Lxi/a$g;)Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ep1.g */
/* loaded from: classes18.dex */
public final class C25378g {

    /* compiled from: ProductSummaryCollapsibleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ep1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductSummaryQuery.ProductSummary f91470d;

        /* renamed from: e */
        public final /* synthetic */ String f91471e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f91472f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f91473g;

        public a(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var, Function0<Unit> function0) {
            this.f91470d = productSummary;
            this.f91471e = str;
            this.f91472f = xx1Var;
            this.f91473g = function0;
        }

        /* renamed from: a */
        public final void m75280a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(724111735, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleCard.<anonymous> (ProductSummaryCollapsibleCard.kt:63)");
            }
            C25378g.m75273j(this.f91470d, this.f91471e, this.f91472f, this.f91473g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75280a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryCollapsibleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ep1.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductSummaryQuery.Body> f91474d;

        public b(List<ProductSummaryQuery.Body> list) {
            this.f91474d = list;
        }

        /* renamed from: a */
        public final void m75281a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(338104631, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleCardContent.<anonymous>.<anonymous>.<anonymous> (ProductSummaryCollapsibleCard.kt:101)");
            }
            C25393v.m75311c(this.f91474d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75281a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryCollapsibleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ep1.g$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductPoliciesSection f91475d;

        /* renamed from: e */
        public final /* synthetic */ String f91476e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f91477f;

        public c(ProductPoliciesSection productPoliciesSection, String str, xx1 xx1Var) {
            this.f91475d = productPoliciesSection;
            this.f91476e = str;
            this.f91477f = xx1Var;
        }

        /* renamed from: a */
        public final void m75282a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-525125512, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleCardContent.<anonymous>.<anonymous>.<anonymous> (ProductSummaryCollapsibleCard.kt:114)");
            }
            C22864j0.m66954q(this.f91475d, this.f91476e, null, this.f91477f, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75282a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m75269f(final List<ProductSummaryQuery.Footer> list, InterfaceC3048a interfaceC3048a, final int i14) {
        ProductBenefitsSection productBenefitsSection;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-529546232);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-529546232, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductBenefitSection (ProductSummaryCollapsibleCard.kt:126)");
            }
            for (ProductSummaryQuery.Footer footer : list) {
                List<ProductBenefitsSection.BenefitBadge> listM274560b = (footer == null || (productBenefitsSection = footer.getProductBenefitsSection()) == null) ? null : productBenefitsSection.m274560b();
                interfaceC3048aMo12172C.mo12271u(-383612701);
                if (listM274560b != null) {
                    C22851d.m66911d(listM274560b, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ep1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25378g.m75270g(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m75270g(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75269f(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75271h(@org.jetbrains.annotations.NotNull final p741xi.ProductSummaryQuery.ProductSummary r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final md0.xx1 r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ep1.C25378g.m75271h(xi.a$g, java.lang.String, androidx.compose.ui.Modifier, md0.xx1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m75272i(ProductSummaryQuery.ProductSummary productSummary, String str, Modifier modifier, xx1 xx1Var, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75271h(productSummary, str, modifier, xx1Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static final void m75273j(final ProductSummaryQuery.ProductSummary productSummary, final String str, final xx1 xx1Var, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(389857082);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(389857082, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleCardContent (ProductSummaryCollapsibleCard.kt:80)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17));
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            int i18 = i15;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            m75269f(productSummary.m262092c(), interfaceC3048aMo12172C, 0);
            m75275l(productSummary, function0, interfaceC3048aMo12172C, (i18 & 14) | ((i18 >> 6) & 112));
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            List<ProductSummaryQuery.Body> listM262090a = productSummary.m262090a();
            interfaceC3048aMo12172C.mo12271u(639158238);
            if (listM262090a == null) {
                i16 = 0;
                z14 = true;
            } else {
                z14 = true;
                i16 = 0;
                C18436j.m46011a(new EGDSCardContent(false, EnumC68180e.f272739e, C76975c.m241308e(338104631, true, new b(listM262090a), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), "ProductDetailsLodgingCheckInCheckout"), interfaceC3048aMo12172C, EGDSCardContent.f272734d, 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            ProductSummaryQuery.Element element = productSummary.m262091b().get(i16);
            ProductPoliciesSection productPoliciesSection = element != null ? element.getProductPoliciesSection() : null;
            interfaceC3048aMo12172C.mo12271u(639177881);
            if (productPoliciesSection != null) {
                boolean z15 = i16;
                C18436j.m46011a(new EGDSCardContent(z15, EnumC68180e.f272739e, C76975c.m241308e(-525125512, z14, new c(productPoliciesSection, str, xx1Var), interfaceC3048aMo12172C, 54)), C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, EGDSCardContent.f272734d, z15 ? 1 : 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ep1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25378g.m75274k(productSummary, str, xx1Var, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m75274k(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75273j(productSummary, str, xx1Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m75275l(final ProductSummaryQuery.ProductSummary productSummary, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-812638768);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-812638768, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryHeaderImageSection (ProductSummaryCollapsibleCard.kt:139)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ProductDetailsHeader productDetailsHeader = productSummary.getHeader().getProductDetailsHeader();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7538e, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ProductDetailsHeader.Heading heading = productDetailsHeader.getHeading();
            interfaceC3048aMo12172C.mo12271u(374555637);
            if (heading != null) {
                C62931l.m195906b(null, new EgdsHeading(heading.getEgdsHeading().getText(), um0.f202304k), EnumC39133a.f151751i, null, 0, interfaceC3048aMo12172C, 384, 25);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM75279p = m75279p(productSummary);
            interfaceC3048aMo12172C.mo12271u(374569640);
            if (strM75279p != null) {
                C18465v0.m46468a(strM75279p, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(new AbstractC72106j.c(C71330i.m223057b(C9031R.string.product_summary_collapsible_view_details_link, interfaceC3048aMo12172C, 0), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null), null, function0, false, interfaceC3048a2, ((i15 << 3) & 896) | AbstractC72106j.c.f289105k, 10);
            interfaceC3048a2.mo12244l();
            final ProductDetailsHeader.HeaderImage headerImage = productDetailsHeader.getHeaderImage();
            interfaceC3048a2.mo12271u(1899921308);
            if (headerImage == null) {
                interfaceC3048aMo12172C = interfaceC3048a2;
            } else {
                String url = headerImage.getUrl();
                interfaceC3048a2.mo12271u(1899922848);
                if (url == null) {
                    interfaceC3048aMo12172C = interfaceC3048a2;
                } else {
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7580o(companion, C42759h.m134762p(c18518c.m48412m4(interfaceC3048a2, i16) * 2)), "ProductDetailsImage");
                    interfaceC3048a2.mo12271u(1637671675);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(headerImage);
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ep1.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C25378g.m75276m(headerImage, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    C18399a0.m45666b(new AbstractC62206h.Remote(url, false, null, false, 14, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247572i, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1794048, 0, 8068);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ep1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25378g.m75277n(productSummary, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m75276m(ProductDetailsHeader.HeaderImage headerImage, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String description = headerImage.getDescription();
        if (description == null) {
            description = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, description);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m75277n(ProductSummaryQuery.ProductSummary productSummary, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75275l(productSummary, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final String m75279p(ProductSummaryQuery.ProductSummary productSummary) {
        Object next;
        ProductAmenitiesSection productAmenitiesSection;
        ProductAmenitiesSection.Title title;
        EgdsStylizedText egdsStylizedText;
        Iterator<T> it = productSummary.m262092c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ProductSummaryQuery.Footer footer = (ProductSummaryQuery.Footer) next;
            if ((footer != null ? footer.getProductAmenitiesSection() : null) != null) {
                break;
            }
        }
        ProductSummaryQuery.Footer footer2 = (ProductSummaryQuery.Footer) next;
        if (footer2 == null || (productAmenitiesSection = footer2.getProductAmenitiesSection()) == null || (title = productAmenitiesSection.getTitle()) == null || (egdsStylizedText = title.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedText.getText();
    }
}
