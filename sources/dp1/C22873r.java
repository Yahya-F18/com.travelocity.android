package dp1;

import android.content.res.Resources;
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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import ge.EgdsStandardBadge;
import hq1.C32718a;
import java.util.List;
import java.util.Locale;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kh3;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p741xi.ProductSummaryQuery;
import p812zi.ProductBadge;
import p812zi.ProductDetailsHeader;
import p812zi.ProductPoliciesSection;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import qp1.C62878c;
import rz2.C66903q;
import s72.C68039o;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.AbstractC74583o;
import uo1.C76115c;
import vb3.AbstractC77610d;
import w12.EnumC78671a;

/* compiled from: ProductSummaryCardContent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u001a\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lxi/a$g;", "productSummary", "", "checkoutSessionId", "Lmd0/xx1;", "lineOfBusinessDomain", "", "isCollapsible", "", "j", "(Lxi/a$g;Ljava/lang/String;Lmd0/xx1;ZLandroidx/compose/runtime/a;II)V", "s", "(Lxi/a$g;Landroidx/compose/runtime/a;I)V", "p", "(Lxi/a$g;ZLandroidx/compose/runtime/a;I)V", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "l", "(Lxi/a$g;Ljava/lang/String;Lmd0/xx1;FLandroidx/compose/runtime/a;I)V", "Lxi/a$e;", "footer", "n", "(Lxi/a$e;Landroidx/compose/runtime/a;I)V", "", "Lxi/a$a;", "body", "h", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dp1.r */
/* loaded from: classes18.dex */
public final class C22873r {

    /* compiled from: ProductSummaryCardContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dp1.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductSummaryQuery.Body> f79206d;

        public a(List<ProductSummaryQuery.Body> list) {
            this.f79206d = list;
        }

        /* renamed from: a */
        public final void m66989a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(653768261, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductSummaryBodyContent.<anonymous> (ProductSummaryCardContent.kt:193)");
            }
            C22863j.m66926c(this.f79206d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m66989a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryCardContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dp1.r$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductSummaryQuery.Body> f79207d;

        public b(List<ProductSummaryQuery.Body> list) {
            this.f79207d = list;
        }

        /* renamed from: a */
        public final void m66990a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1478224565, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductSummaryBodyContent.<anonymous> (ProductSummaryCardContent.kt:207)");
            }
            C22857g.m66920c(this.f79207d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m66990a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryCardContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dp1.r$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductSummaryQuery.Footer f79208d;

        public c(ProductSummaryQuery.Footer footer) {
            this.f79208d = footer;
        }

        /* renamed from: a */
        public final void m66991a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1710103178, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductSummaryFooter.<anonymous> (ProductSummaryCardContent.kt:173)");
            }
            C22851d.m66915h(this.f79208d.getProductBenefitsSection(), null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m66991a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m66976h(@NotNull final List<ProductSummaryQuery.Body> body, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(body, "body");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-536110818);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(body) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-536110818, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductSummaryBodyContent (ProductSummaryCardContent.kt:182)");
            }
            if (((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322405I3.getId()).isVariant2()) {
                interfaceC3048aMo12172C.mo12271u(-1109205);
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(653768261, true, new a(body), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "ProductDetailsLodgingCheckInCheckoutCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-625264);
                C18436j.m46011a(new EGDSCardContent(false, EnumC68180e.f272739e, C76975c.m241308e(1478224565, true, new b(body), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48247R4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "ProductDetailsLodgingCheckInCheckout"), interfaceC3048aMo12172C, EGDSCardContent.f272734d, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dp1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22873r.m66977i(body, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m66977i(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66976h(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m66978j(@org.jetbrains.annotations.NotNull final p741xi.ProductSummaryQuery.ProductSummary r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, @org.jetbrains.annotations.NotNull final md0.xx1 r19, boolean r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dp1.C22873r.m66978j(xi.a$g, java.lang.String, md0.xx1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m66979k(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m66978j(productSummary, str, xx1Var, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m66980l(ProductSummaryQuery.ProductSummary productSummary, final String str, final xx1 xx1Var, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        final ProductSummaryQuery.ProductSummary productSummary2;
        int i15;
        float fM48128C5;
        float fM48144E5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(880565672);
        if ((i14 & 6) == 0) {
            productSummary2 = productSummary;
            i15 = (interfaceC3048aMo12172C.mo12203Q(productSummary2) ? 4 : 2) | i14;
        } else {
            productSummary2 = productSummary;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(880565672, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductSummaryCardSections (ProductSummaryCardContent.kt:114)");
            }
            boolean zIsVariant2 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322405I3.getId()).isVariant2();
            if (zIsVariant2) {
                interfaceC3048aMo12172C.mo12271u(356913964);
                fM48128C5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(356915052);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (zIsVariant2) {
                interfaceC3048aMo12172C.mo12271u(356918924);
                fM48144E5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(356920140);
                fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7349l = C1998d1.m7349l(companion, f14, fM48144E5);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(fM48128C5), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C22880y.m66998g(productSummary2.getHeader(), null, interfaceC3048aMo12172C, 0, 2);
            ProductSummaryQuery.Element element = (ProductSummaryQuery.Element) CollectionsKt.firstOrNull(productSummary2.m262091b());
            ProductPoliciesSection productPoliciesSection = element != null ? element.getProductPoliciesSection() : null;
            interfaceC3048aMo12172C.mo12271u(-2134764747);
            if (productPoliciesSection != null) {
                C22864j0.m66954q(productPoliciesSection, str, null, xx1Var, interfaceC3048aMo12172C, (i15 & 112) | ((i15 << 3) & 7168), 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<ProductSummaryQuery.Body> listM262090a = productSummary2.m262090a();
            interfaceC3048aMo12172C.mo12271u(-2134756187);
            if (listM262090a != null) {
                m66976h(listM262090a, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2134753004);
            for (ProductSummaryQuery.Footer footer : productSummary2.m262092c()) {
                interfaceC3048aMo12172C.mo12271u(-2134751774);
                if (footer != null) {
                    m66982n(footer, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C76115c.m238280f((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                C62878c.m195782b(null, str, kh3.f194338i, null, null, null, false, null, null, null, xx1Var, C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "ProductDetailsSpecialRequestSection"), f14, 0.0f, 2, null), true, interfaceC3048aMo12172C, (i15 & 112) | 384, ((i15 >> 6) & 14) | 384, 1017);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dp1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22873r.m66981m(productSummary2, str, xx1Var, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m66981m(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66980l(productSummary, str, xx1Var, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m66982n(@NotNull final ProductSummaryQuery.Footer footer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(footer, "footer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2140918579);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(footer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2140918579, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ProductSummaryFooter (ProductSummaryCardContent.kt:164)");
            }
            if (footer.getProductBenefitsSection() != null) {
                C18436j.m46011a(new EGDSCardContent(false, EnumC68180e.f272739e, C76975c.m241308e(1710103178, true, new c(footer), interfaceC3048aMo12172C, 54)), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48247R4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, EGDSCardContent.f272734d, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dp1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22873r.m66983o(footer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m66983o(ProductSummaryQuery.Footer footer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66982n(footer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m66984p(final ProductSummaryQuery.ProductSummary productSummary, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(457075490);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(457075490, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ShowHeaderImage (ProductSummaryCardContent.kt:86)");
            }
            final ProductDetailsHeader.HeaderImage headerImage = productSummary.getHeader().getProductDetailsHeader().getHeaderImage();
            if (headerImage == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                String url = headerImage.getUrl();
                interfaceC3048aMo12172C.mo12271u(-782097492);
                if (url == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ProductDetailsImage");
                    interfaceC3048aMo12172C.mo12271u(-261604569);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(headerImage);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: dp1.l
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C22873r.m66985q(headerImage, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18399a0.m45666b(new AbstractC62206h.Remote(url, false, null, false, 14, null), modifierM241495c, null, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), C32718a.m96931e(headerImage.getAspectRatio(), null, 1, null), z14 ? new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null) : new EGDSImageRoundCorner(null, null, 3, null), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8068);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dp1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22873r.m66986r(productSummary, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m66985q(ProductDetailsHeader.HeaderImage headerImage, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String description = headerImage.getDescription();
        if (description == null) {
            description = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, description);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m66986r(ProductSummaryQuery.ProductSummary productSummary, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66984p(productSummary, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m66987s(final ProductSummaryQuery.ProductSummary productSummary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductDetailsHeader.Badge badge;
        ProductBadge productBadge;
        ProductBadge.OnEGDSStandardBadge onEGDSStandardBadge;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(821191128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(821191128, i15, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.common.ShowVIPBadge (ProductSummaryCardContent.kt:61)");
            }
            List<ProductDetailsHeader.Badge> listM274594a = productSummary.getHeader().getProductDetailsHeader().m274594a();
            AbstractC77610d abstractC77610dM213524d = null;
            EgdsStandardBadge egdsStandardBadge = (listM274594a == null || (badge = (ProductDetailsHeader.Badge) CollectionsKt.firstOrNull(listM274594a)) == null || (productBadge = badge.getProductBadge()) == null || (onEGDSStandardBadge = productBadge.getOnEGDSStandardBadge()) == null) ? null : onEGDSStandardBadge.getEgdsStandardBadge();
            if (egdsStandardBadge != null) {
                String theme = egdsStandardBadge.getTheme();
                if (theme != null) {
                    String lowerCase = theme.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        abstractC77610dM213524d = C68039o.m213524d(lowerCase, null, 1, null);
                    }
                }
                AbstractC77610d abstractC77610d = abstractC77610dM213524d;
                interfaceC3048aMo12172C.mo12271u(-520087770);
                if (abstractC77610d != null) {
                    String text = egdsStandardBadge.getText();
                    interfaceC3048aMo12172C.mo12271u(-1264686120);
                    if (text != null) {
                        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ProductSummaryBenefitsSectionBadge - " + text);
                        C18518c c18518c = C18518c.f60317a;
                        int i16 = C18518c.f60318b;
                        C7810a.m32195a(abstractC77610d, C1998d1.m7349l(modifierM15206a, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), text, null, null, interfaceC3048aMo12172C, AbstractC77610d.f316499b, 24);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dp1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22873r.m66988t(productSummary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m66988t(ProductSummaryQuery.ProductSummary productSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66987s(productSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
