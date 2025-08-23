package an2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.expediagroup.egds.components.core.composables.C18441l0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsExpandoPeekFragment;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import mn2.C52638a;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p793yz.ProductReviewDetailsQuery;
import rz2.C66903q;
import s72.C68042r;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;

/* compiled from: ProductCategoryRatings.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\t\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lyz/a$a;", "data", "", "isNativePLVC", "", "h", "(Lyz/a$a;ZLandroidx/compose/runtime/a;II)V", "", "maxItems", "o", "(Lyz/a$a;IZLandroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: an2.h */
/* loaded from: classes2.dex */
public final class C1407h {

    /* compiled from: ProductCategoryRatings.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: an2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductReviewDetailsQuery.Categories f7006d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoPeekFragment f7007e;

        /* renamed from: f */
        public final /* synthetic */ boolean f7008f;

        public a(ProductReviewDetailsQuery.Categories categories, EgdsExpandoPeekFragment egdsExpandoPeekFragment, boolean z14) {
            this.f7006d = categories;
            this.f7007e = egdsExpandoPeekFragment;
            this.f7008f = z14;
        }

        /* renamed from: a */
        public final void m4461a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1852828270, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.ProductCategoryRatings.<anonymous>.<anonymous> (ProductCategoryRatings.kt:85)");
            }
            C1407h.m4458o(this.f7006d, C52638a.m165377e(this.f7007e.getItems()), this.f7008f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m4461a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductCategoryRatings.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: an2.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductReviewDetailsQuery.Categories f7009d;

        /* renamed from: e */
        public final /* synthetic */ boolean f7010e;

        public b(ProductReviewDetailsQuery.Categories categories, boolean z14) {
            this.f7009d = categories;
            this.f7010e = z14;
        }

        /* renamed from: a */
        public final void m4462a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1848650355, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.ProductCategoryRatings.<anonymous>.<anonymous> (ProductCategoryRatings.kt:89)");
            }
            C1407h.m4458o(this.f7009d, 0, this.f7010e, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m4462a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4451h(final p793yz.ProductReviewDetailsQuery.Categories r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: an2.C1407h.m4451h(yz.a$a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m4452i(ProductReviewDetailsQuery.Categories categories, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4451h(categories, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m4453j(ProductReviewDetailsQuery.Categories categories, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4451h(categories, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m4454k(InterfaceC53449i1 interfaceC53449i1, EgdsExpandoPeekFragment egdsExpandoPeekFragment, InterfaceC74590v interfaceC74590v, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        ClientSideAnalytics clientSideAnalytics = null;
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            EgdsExpandoPeekFragment.ExpandAnalytics expandAnalytics = egdsExpandoPeekFragment.getExpandAnalytics();
            if (expandAnalytics != null) {
                clientSideAnalytics = expandAnalytics.getClientSideAnalytics();
            }
        } else {
            EgdsExpandoPeekFragment.CollapseAnalytics collapseAnalytics = egdsExpandoPeekFragment.getCollapseAnalytics();
            if (collapseAnalytics != null) {
                clientSideAnalytics = collapseAnalytics.getClientSideAnalytics();
            }
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m4455l(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -1.0f);
        C77035t.m241598D0(semantics, true);
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m4456m(ProductReviewDetailsQuery.Categories categories, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4451h(categories, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m4457n(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m4458o(final ProductReviewDetailsQuery.Categories categories, int i14, final boolean z14, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        float fM48112A5;
        float fM48112A52;
        ProductReviewDetailsQuery.ProgressBarGroup progressBarGroup;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1079435464);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(categories) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        int i18 = i16 & 2;
        if (i18 != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i18 != 0) {
                i14 = Integer.MAX_VALUE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1079435464, i17, -1, "com.eg.shareduicomponents.product.reviewDetails.ProductCategoryRatingsProgressBar (ProductCategoryRatings.kt:102)");
            }
            if (C6738a.m29132b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(1151811492);
                fM48112A5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1151853156);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(fM48112A5);
            Modifier.Companion companion = Modifier.INSTANCE;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(729900163);
                fM48112A52 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(729900995);
                fM48112A52 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(companion, 0.0f, fM48112A52, 1, null), "progressBars");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            List<ProductReviewDetailsQuery.ProgressBar> listM271110a = (categories == null || (progressBarGroup = categories.getProgressBarGroup()) == null) ? null : progressBarGroup.m271110a();
            List<ProductReviewDetailsQuery.ProgressBar> listSubList = listM271110a != null ? listM271110a.subList(0, C41123b.m123974l(i14, listM271110a.size())) : null;
            interfaceC3048aMo12172C.mo12271u(-880361690);
            if (listSubList != null) {
                for (ProductReviewDetailsQuery.ProgressBar progressBar : listSubList) {
                    String title = progressBar.getProgressBar().getTitle();
                    if (title == null) {
                        title = "";
                    }
                    String progressDescription = progressBar.getProgressBar().getProgressDescription();
                    if (progressDescription == null) {
                        progressDescription = "";
                    }
                    C18441l0.m46064a(null, title, progressDescription, progressBar.getProgressBar().getPercent() / 100.0f, null, progressBar.getProgressBar().getAccessibilityLabel(), interfaceC3048aMo12172C, 0, 17);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final int i19 = i14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1407h.m4459p(categories, i19, z14, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m4459p(ProductReviewDetailsQuery.Categories categories, int i14, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m4458o(categories, i14, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
