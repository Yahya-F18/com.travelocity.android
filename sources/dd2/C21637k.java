package dd2;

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
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import dd2.C21637k;
import dg2.C21752b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lp0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p519pv.PriceDisplayChangeOnboardingContent;
import p519pv.ProductResultsSummaryTextContentFragment;
import p658v0.C76975c;
import p825zx.ShoppingOverlayContainer;
import ql2.AbstractC62635p;
import ql2.InterfaceC62620a;
import tz2.InterfaceC74590v;

/* compiled from: PropertySearchSummaryContentProvider.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ldd2/k;", "Lql2/p;", "Liv/b$d;", "", "contents", "<init>", "(Ljava/util/List;)V", "", "contentId", "O", "(Ljava/lang/String;)Liv/b$d;", "contentData", "Lzx/d0;", "overlayData", "Q", "(Liv/b$d;Lzx/d0;)Ljava/lang/String;", "P", "Lql2/a;", "actionPattern", "Ltz2/v;", "tracking", "", "b", "(Lql2/a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lpv/b1;", "S", "(Liv/b$d;)Lpv/b1;", "Lpv/p0;", "R", "(Liv/b$d;)Lpv/p0;", "Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dd2.k */
/* loaded from: classes19.dex */
public final class C21637k extends AbstractC62635p<PropertySearchQuery.Content> {

    /* renamed from: b, reason: from kotlin metadata */
    public final List<PropertySearchQuery.Content> contents;

    /* compiled from: PropertySearchSummaryContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dd2.k$a */
    public static final class a implements Function4<PropertySearchQuery.Content, lp0, InterfaceC3048a, Integer, Unit> {
        public a() {
        }

        /* renamed from: h */
        public static final Unit m63558h(C21637k c21637k) {
            c21637k.mo194901a();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m63559g(PropertySearchQuery.Content content, lp0 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-621501567, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.action.PropertySearchSummaryContentProvider.Content.<anonymous> (PropertySearchSummaryContentProvider.kt:63)");
            }
            ProductResultsSummaryTextContentFragment productResultsSummaryTextContentFragmentM63556S = C21637k.this.m63556S(content);
            interfaceC3048a.mo12271u(820423329);
            if (productResultsSummaryTextContentFragmentM63556S != null) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                List<String> listM190723a = productResultsSummaryTextContentFragmentM63556S.m190723a();
                interfaceC3048a.mo12271u(-25626281);
                if (listM190723a != null) {
                    List<String> list = listM190723a;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        C18400a1.m45685a(null, new EGDSTypographyAttributes((String) it.next(), null, false, null, null, 0, 58, null), AbstractC52077e.p.f208300b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.p.f208309k << 6), 1);
                        arrayList.add(Unit.f159932a);
                    }
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            PriceDisplayChangeOnboardingContent priceDisplayChangeOnboardingContentM63555R = C21637k.this.m63555R(content);
            if (priceDisplayChangeOnboardingContentM63555R != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Price Display Bottom Sheet Tag");
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b));
                InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
                final C21637k c21637k = C21637k.this;
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7434o, bVarM12808k, interfaceC3048a, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                interfaceC3048a.mo12271u(-25597106);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c21637k);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: dd2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21637k.a.m63558h(c21637k);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C21752b.m63870b(priceDisplayChangeOnboardingContentM63555R, (Function0) objMo12199O, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(PropertySearchQuery.Content content, lp0 lp0Var, InterfaceC3048a interfaceC3048a, Integer num) {
            m63559g(content, lp0Var, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C21637k(List<PropertySearchQuery.Content> list) {
        this.contents = list;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public PropertySearchQuery.Content mo63541e(String contentId) {
        List<PropertySearchQuery.Content> list = this.contents;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((PropertySearchQuery.Content) next).getProductResultsSummaryContentFragment().getContentId(), contentId)) {
                obj = next;
                break;
            }
        }
        return (PropertySearchQuery.Content) obj;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public String mo63540c(@NotNull PropertySearchQuery.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public String mo63542f(@NotNull PropertySearchQuery.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        String title;
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        if (m63555R(contentData) != null) {
            return null;
        }
        ProductResultsSummaryTextContentFragment productResultsSummaryTextContentFragmentM63556S = m63556S(contentData);
        if (productResultsSummaryTextContentFragmentM63556S != null && (title = productResultsSummaryTextContentFragmentM63556S.getTitle()) != null) {
            return title;
        }
        PriceDisplayChangeOnboardingContent priceDisplayChangeOnboardingContentM63555R = m63555R(contentData);
        if (priceDisplayChangeOnboardingContentM63555R != null) {
            return priceDisplayChangeOnboardingContentM63555R.getTitle();
        }
        return null;
    }

    /* renamed from: R */
    public final PriceDisplayChangeOnboardingContent m63555R(PropertySearchQuery.Content contentData) {
        return contentData.getProductResultsSummaryContentFragment().getContent().getProductResultsSummaryContent().getPriceDisplayChangeOnboardingContent();
    }

    /* renamed from: S */
    public final ProductResultsSummaryTextContentFragment m63556S(PropertySearchQuery.Content contentData) {
        return contentData.getProductResultsSummaryContentFragment().getContent().getProductResultsSummaryContent().getProductResultsSummaryTextContentFragment();
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: b */
    public void mo63539b(@NotNull InterfaceC62620a actionPattern, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionPattern, "actionPattern");
        interfaceC3048a.mo12271u(-994063013);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-994063013, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.action.PropertySearchSummaryContentProvider.Content (PropertySearchSummaryContentProvider.kt:61)");
        }
        m194925B(interfaceC74590v, null, null, C76975c.m241308e(-621501567, true, new a(), interfaceC3048a, 54), interfaceC3048a, ((i14 >> 3) & 14) | 3072 | ((i14 << 6) & 57344), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
