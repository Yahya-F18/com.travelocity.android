package ym2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.lazy.grid.InterfaceC2097b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import d00.ProductRatingSummaryQuery;
import db3.C21585p;
import db3.EGDSColorTheme;
import f00.ProductRatingCategorySection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ld3.C43635d;
import ld3.EGDSGridColumn;
import ld3.EnumC43634c;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62919e0;
import re.EgdsStylizedTextFragment;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sl2.C69229c;
import ta3.C72050a;
import va3.EnumC77520c;
import va3.EnumC77522e;
import ym2.C85747n0;

/* compiled from: ProductRatingSummaryRedesign.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aK\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042 \u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042 \u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042 \u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001aK\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u00042 \u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\f\u001a\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ld00/c$o;", "productRatingSummaryData", "", "isScoreValid", "Lkotlin/Function3;", "", "Lke/l;", "", "reviewsClicked", "l", "(Landroidx/compose/ui/Modifier;Ld00/c$o;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "isCardViewEnabled", "n", "(Landroidx/compose/ui/Modifier;Ld00/c$o;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "p", "Lf00/d;", "reviewCategoryFragment", "u", "(Lf00/d;Landroidx/compose/runtime/a;I)V", "j", "r", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ym2.n0 */
/* loaded from: classes2.dex */
public final class C85747n0 {

    /* compiled from: ProductRatingSummaryRedesign.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ym2.n0$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductRatingSummaryQuery.ProductRatingSummary f353674d;

        /* renamed from: e */
        public final /* synthetic */ Function3<String, String, ClientSideAnalytics, Unit> f353675e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function3) {
            this.f353674d = productRatingSummary;
            this.f353675e = function3;
        }

        /* renamed from: a */
        public final void m269297a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            String theme;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2125630181, i14, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryMobileView.<anonymous>.<anonymous> (ProductRatingSummaryRedesign.kt:249)");
            }
            ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary = this.f353674d;
            String sectionHeadingAccessibilityText = productRatingSummary != null ? productRatingSummary.getSectionHeadingAccessibilityText() : null;
            ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary2 = this.f353674d;
            ProductRatingSummaryQuery.Summary summary = productRatingSummary2 != null ? productRatingSummary2.getSummary() : null;
            if (summary == null || (theme = summary.getTheme()) == null || !(!StringsKt.m130339n0(theme))) {
                interfaceC3048a.mo12271u(554274650);
                C85725c0.m269248n0(summary, sectionHeadingAccessibilityText, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(554153533);
                C85725c0.m269236h0(summary, sectionHeadingAccessibilityText, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierMo7513c = FlowRow.mo7513c(companion, companion2.m12806i());
            ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary3 = this.f353674d;
            C85725c0.m269224b0(productRatingSummary3 != null ? productRatingSummary3.getInfo() : null, false, modifierMo7513c, interfaceC3048a, 48, 0);
            C85725c0.m269218X(summary, this.f353675e, false, FlowRow.mo7513c(companion, companion2.m12806i()), interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m269297a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductRatingSummaryRedesign.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ym2.n0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductRatingSummaryQuery.ProductRatingSummary f353676d;

        /* renamed from: e */
        public final /* synthetic */ boolean f353677e;

        /* renamed from: f */
        public final /* synthetic */ Function3<String, String, ClientSideAnalytics, Unit> f353678f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, boolean z14, Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function3) {
            this.f353676d = productRatingSummary;
            this.f353677e = z14;
            this.f353678f = function3;
        }

        /* renamed from: a */
        public final void m269298a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2093377327, i14, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryRedesign.<anonymous> (ProductRatingSummaryRedesign.kt:66)");
            }
            C85747n0.m269286n(Modifier.INSTANCE, this.f353676d, this.f353677e, true, this.f353678f, interfaceC3048a, 3078);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269298a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductRatingSummaryRedesign.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ym2.n0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f353679d;

        /* renamed from: e */
        public final /* synthetic */ ProductRatingCategorySection f353680e;

        /* renamed from: f */
        public final /* synthetic */ ProductRatingCategorySection.Category f353681f;

        public c(int i14, ProductRatingCategorySection productRatingCategorySection, ProductRatingCategorySection.Category category) {
            this.f353679d = i14;
            this.f353680e = productRatingCategorySection;
            this.f353681f = category;
        }

        /* renamed from: h */
        public static final Unit m269300h(ProductRatingCategorySection.Category category, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            String accessibility = category.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            C77035t.m241632d0(clearAndSetSemantics, accessibility);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m269301g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1762288777, i14, -1, "com.eg.shareduicomponents.product.rating.ProductReviewSubScoreMobileView.<anonymous>.<anonymous> (ProductRatingSummaryRedesign.kt:299)");
            }
            interfaceC3048a.mo12271u(-1290480911);
            Modifier modifierM7352o = this.f353679d < this.f353680e.m77543a().size() - 2 ? C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 7, null) : Modifier.INSTANCE;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1290472999);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f353681f);
            final ProductRatingCategorySection.Category category = this.f353681f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ym2.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85747n0.c.m269300h(category, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            ProductRatingCategorySection.Category category2 = this.f353681f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241495c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ProductRatingCategorySection.CategoryScore categoryScore = category2.getCategoryScore();
            EgdsStylizedTextFragment egdsStylizedTextFragment = categoryScore != null ? categoryScore.getEgdsStylizedTextFragment() : null;
            interfaceC3048a.mo12271u(-1008296293);
            if (egdsStylizedTextFragment != null) {
                EgdsStylizedTextFragment egdsStylizedTextFragment2 = egdsStylizedTextFragment;
                C18465v0.m46468a(egdsStylizedTextFragment2.getText(), new AbstractC52073a.c(EnumC52076d.f208149f, C62919e0.m195866m(egdsStylizedTextFragment2.getTheme()), C33519j.INSTANCE.m99525a(), null, 8, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C18465v0.m46468a(category2.getCategoryType().getEgdsStylizedTextFragment().getText(), new AbstractC52073a.c(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269301g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m269282j(@NotNull final Modifier modifier, final ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, final boolean z14, @NotNull final Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> reviewsClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductRatingSummaryQuery.CategorySection categorySection;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(reviewsClicked, "reviewsClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1770186250);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productRatingSummary) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewsClicked) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1770186250, i15, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryMobileView (ProductRatingSummaryRedesign.kt:236)");
            }
            interfaceC3048aMo12172C.mo12271u(-1271415074);
            Modifier modifierM7348k = z14 ? C1998d1.m7348k(modifier, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)) : modifier;
            interfaceC3048aMo12172C.mo12262r();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C1997d0.m7318a(null, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), c2008g.m7421b(), 0, 0, null, C76975c.m241308e(2125630181, true, new a(productRatingSummary, reviewsClicked), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1573248, 57);
            ProductRatingCategorySection productRatingCategorySection = (productRatingSummary == null || (categorySection = productRatingSummary.getCategorySection()) == null) ? null : categorySection.getProductRatingCategorySection();
            interfaceC3048aMo12172C.mo12271u(-721971059);
            if (productRatingCategorySection != null) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                m269290r(productRatingCategorySection, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85747n0.m269283k(modifier, productRatingSummary, z14, reviewsClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m269283k(Modifier modifier, ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, boolean z14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269282j(modifier, productRatingSummary, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m269284l(@NotNull final Modifier modifier, final ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, final boolean z14, @NotNull final Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> reviewsClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductRatingSummaryQuery.CategorySection categorySection;
        ProductRatingCategorySection productRatingCategorySection;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(reviewsClicked, "reviewsClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(767583616);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productRatingSummary) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewsClicked) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(767583616, i15, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryRedesign (ProductRatingSummaryRedesign.kt:52)");
            }
            List<ProductRatingCategorySection.Category> listM77543a = (productRatingSummary == null || (categorySection = productRatingSummary.getCategorySection()) == null || (productRatingCategorySection = categorySection.getProductRatingCategorySection()) == null) ? null : productRatingCategorySection.m77543a();
            boolean z15 = listM77543a == null || listM77543a.isEmpty();
            C69229c.m216329c(C3519q2.m15206a(Modifier.INSTANCE, "ProductRatingInvisibleHeader"), productRatingSummary != null ? productRatingSummary.getSectionHeadingAccessibilityText() : null, true, interfaceC3048aMo12172C, 390, 0);
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(199576457);
                m269286n(modifier, productRatingSummary, z14, false, reviewsClicked, interfaceC3048aMo12172C, (i15 & 14) | 3072 | (i15 & 112) | (i15 & 896) | ((i15 << 3) & 57344));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(198792901);
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-2093377327, true, new b(productRatingSummary, z14, reviewsClicked), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(modifier, "ProductRatingRedesignCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85747n0.m269285m(modifier, productRatingSummary, z14, reviewsClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m269285m(Modifier modifier, ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, boolean z14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269284l(modifier, productRatingSummary, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m269286n(@NotNull final Modifier modifier, ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, boolean z14, boolean z15, @NotNull Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> reviewsClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary2;
        Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function3;
        final boolean z16;
        final boolean z17;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(reviewsClicked, "reviewsClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(351114685);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productRatingSummary) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewsClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            productRatingSummary2 = productRatingSummary;
            function3 = reviewsClicked;
            z16 = z15;
            z17 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(351114685, i15, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryRedesignContent (ProductRatingSummaryRedesign.kt:98)");
            }
            EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
            if (enumC43634cM137068a == EnumC43634c.f174739e || enumC43634cM137068a == EnumC43634c.f174738d) {
                productRatingSummary2 = productRatingSummary;
                function3 = reviewsClicked;
                z16 = z15;
                z17 = z14;
                interfaceC3048aMo12172C.mo12271u(-404340706);
                int i16 = i15 >> 3;
                m269282j(C3519q2.m15206a(modifier, "ProductRatingRedesignMobileView"), productRatingSummary2, z16, function3, interfaceC3048aMo12172C, (i15 & 112) | (i16 & 896) | (i16 & 7168));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-404705669);
                productRatingSummary2 = productRatingSummary;
                m269288p(C3519q2.m15206a(modifier, "ProductRatingRedesignTabView"), productRatingSummary2, z14, z15, reviewsClicked, interfaceC3048aMo12172C, i15 & 65520);
                z17 = z14;
                z16 = z15;
                function3 = reviewsClicked;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary3 = productRatingSummary2;
            final Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function32 = function3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85747n0.m269287o(modifier, productRatingSummary3, z17, z16, function32, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m269287o(Modifier modifier, ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, boolean z14, boolean z15, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269286n(modifier, productRatingSummary, z14, z15, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m269288p(@NotNull final Modifier modifier, final ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, final boolean z14, final boolean z15, @NotNull final Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> reviewsClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z16;
        Modifier modifierM7351n;
        ProductRatingSummaryQuery.CategorySection categorySection;
        String theme;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(reviewsClicked, "reviewsClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1272801579);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productRatingSummary) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            z16 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 256 : 128;
        } else {
            z16 = z14;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewsClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1272801579, i16, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryTabView (ProductRatingSummaryRedesign.kt:128)");
            }
            interfaceC3048aMo12172C.mo12271u(183684659);
            if (z15) {
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                modifierM7351n = C1998d1.m7351n(modifier, c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17));
            } else {
                modifierM7351n = modifier;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c2.m48120B5(interfaceC3048aMo12172C, i18));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ProductRatingCategorySection productRatingCategorySection = null;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i18), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String sectionHeadingAccessibilityText = productRatingSummary != null ? productRatingSummary.getSectionHeadingAccessibilityText() : null;
            ProductRatingSummaryQuery.Summary summary = productRatingSummary != null ? productRatingSummary.getSummary() : null;
            if (summary == null || (theme = summary.getTheme()) == null || !(!StringsKt.m130339n0(theme))) {
                interfaceC3048aMo12172C.mo12271u(1729140799);
                C85725c0.m269248n0(summary, sectionHeadingAccessibilityText, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1729019682);
                C85725c0.m269236h0(summary, sectionHeadingAccessibilityText, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            C85725c0.m269224b0(productRatingSummary != null ? productRatingSummary.getInfo() : null, z16, null, interfaceC3048aMo12172C, (i16 >> 3) & 112, 4);
            C85725c0.m269218X(summary, reviewsClicked, z14, null, interfaceC3048aMo12172C, ((i16 >> 9) & 112) | (i16 & 896), 8);
            interfaceC3048aMo12172C.mo12244l();
            if (productRatingSummary != null && (categorySection = productRatingSummary.getCategorySection()) != null) {
                productRatingCategorySection = categorySection.getProductRatingCategorySection();
            }
            interfaceC3048aMo12172C.mo12271u(-1440507392);
            if (productRatingCategorySection != null) {
                m269293u(productRatingCategorySection, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85747n0.m269289q(modifier, productRatingSummary, z14, z15, reviewsClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m269289q(Modifier modifier, ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, boolean z14, boolean z15, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269288p(modifier, productRatingSummary, z14, z15, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m269290r(final ProductRatingCategorySection productRatingCategorySection, InterfaceC3048a interfaceC3048a, final int i14) {
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1562345722);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(productRatingCategorySection) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1562345722, i15, -1, "com.eg.shareduicomponents.product.rating.ProductReviewSubScoreMobileView (ProductRatingSummaryRedesign.kt:282)");
            }
            if (productRatingCategorySection.m77543a() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.l0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C85747n0.m269291s(productRatingCategorySection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ProductRatingSubScoreInvisibleHeader");
            ProductRatingCategorySection.Heading heading = productRatingCategorySection.getHeading();
            C69229c.m216329c(modifierM15206a, (heading == null || (egdsStylizedTextFragment = heading.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getText(), true, interfaceC3048aMo12172C, 390, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "ProductRatingSubscoreMobileView");
            InterfaceC2097b.b bVar = new InterfaceC2097b.b(2);
            EnumC77522e enumC77522e = EnumC77522e.f316090f;
            EnumC77520c enumC77520c = EnumC77520c.f316078f;
            interfaceC3048aMo12172C.mo12271u(447850158);
            List<ProductRatingCategorySection.Category> listM77543a = productRatingCategorySection.m77543a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM77543a, 10));
            int i16 = 0;
            for (Object obj : listM77543a) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                ProductRatingCategorySection.Category category = (ProductRatingCategorySection.Category) obj;
                arrayList.add(new EGDSGridColumn(1, category.getCategoryType().getEgdsStylizedTextFragment().getText(), C76975c.m241308e(1762288777, true, new c(i16, productRatingCategorySection, category), interfaceC3048aMo12172C, 54)));
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            C72050a.m224846a(bVar, arrayList, modifierM15206a2, null, false, false, enumC77522e, enumC77520c, interfaceC3048aMo12172C, 14156160, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ym2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C85747n0.m269292t(productRatingCategorySection, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m269291s(ProductRatingCategorySection productRatingCategorySection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269290r(productRatingCategorySection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m269292t(ProductRatingCategorySection productRatingCategorySection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269290r(productRatingCategorySection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m269293u(@NotNull final ProductRatingCategorySection reviewCategoryFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        EgdsStylizedTextFragment egdsStylizedTextFragment2;
        Intrinsics.checkNotNullParameter(reviewCategoryFragment, "reviewCategoryFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1880185847);
        int i17 = 2;
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(reviewCategoryFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1880185847, i15, -1, "com.eg.shareduicomponents.product.rating.ProductReviewSubScoreTabView (ProductRatingSummaryRedesign.kt:176)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ProductRatingSubScoreInvisibleHeader");
            ProductRatingCategorySection.Heading heading = reviewCategoryFragment.getHeading();
            C69229c.m216329c(modifierM15206a, (heading == null || (egdsStylizedTextFragment2 = heading.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment2.getText(), true, interfaceC3048aMo12172C, 390, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7348k(C2042r0.m7555a(companion, EnumC2048t0.Min), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), "ProductRatingSubscoreTabView");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7425f(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int i18 = 0;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            List<ProductRatingCategorySection.Category> listM77543a = reviewCategoryFragment.m77543a();
            interfaceC3048aMo12172C.mo12271u(-372077672);
            if (listM77543a != null) {
                Iterator it = listM77543a.iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i24 = i19 + 1;
                    if (i19 < 0) {
                        C41063f.m123537x();
                    }
                    final ProductRatingCategorySection.Category category = (ProductRatingCategorySection.Category) next;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i25 = C18518c.f60318b;
                    Modifier modifierM7350m = C1998d1.m7350m(companion3, c18518c.m48120B5(interfaceC3048aMo12172C, i25), 0.0f, i17, null);
                    interfaceC3048aMo12172C.mo12271u(-104986925);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion4.m12453a()) {
                        objMo12199O = new Function1() { // from class: ym2.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C85747n0.m269294v((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241497e = C77028m.m241497e(modifierM7350m, true, (Function1) objMo12199O);
                    interfaceC3048aMo12172C.mo12271u(-104985386);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(category);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: ym2.j0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C85747n0.m269295w(category, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i25)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i18);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
                    InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion5.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    ProductRatingCategorySection.CategoryScore categoryScore = category.getCategoryScore();
                    String text = (categoryScore == null || (egdsStylizedTextFragment = categoryScore.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getText();
                    if (text == null) {
                        text = "";
                    }
                    EnumC52076d enumC52076d = EnumC52076d.f208149f;
                    EnumC52075c enumC52075c = EnumC52075c.f208136g;
                    C33519j.Companion companion6 = C33519j.INSTANCE;
                    Iterator it4 = it;
                    C18465v0.m46468a(text, new AbstractC52073a.c(enumC52076d, enumC52075c, companion6.m99525a(), null, 8, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                    C18465v0.m46468a(category.getCategoryType().getEgdsStylizedTextFragment().getText(), new AbstractC52073a.b(enumC52076d, null, companion6.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12271u(-372038932);
                    if (i19 < reviewCategoryFragment.m77543a().size() - 1) {
                        i16 = 0;
                        BoxKt.m7200a(C1882e.m6778d(C2043r1.m7557A(C2043r1.m7569d(companion3, 0.0f, 1, null), c18518c.m48396k4(interfaceC3048aMo12172C, i25)), ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getOutlineVariant(), null, 2, null), interfaceC3048aMo12172C, 0);
                    } else {
                        i16 = 0;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    it = it4;
                    i18 = i16;
                    i19 = i24;
                    i17 = 2;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85747n0.m269296x(reviewCategoryFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m269294v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m269295w(ProductRatingCategorySection.Category category, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = category.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m269296x(ProductRatingCategorySection productRatingCategorySection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269293u(productRatingCategorySection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
