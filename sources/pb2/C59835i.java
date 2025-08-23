package pb2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lp0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p714wr.ShoppingLinkFragment;
import p825zx.ShoppingOverlayContainer;
import ql2.AbstractC62635p;
import ql2.InterfaceC62620a;
import tz2.InterfaceC74590v;
import v20.ShoppingBannerFragment;
import v20.ShoppingBannerOverlayContentGroupFragment;
import v20.ShoppingBannerOverlayContentPlainFragment;
import vj0.InterfaceC77835d;

/* compiled from: ShoppingBannerContentProvider.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lpb2/i;", "Lql2/p;", "Lv20/s$d;", "Lv20/s;", "bannerData", "Lvj0/d;", "signalProvider", "<init>", "(Lv20/s;Lvj0/d;)V", "contentData", "Lzx/d0;", "overlayData", "", "Q", "(Lv20/s$d;Lzx/d0;)Ljava/lang/String;", "P", "contentId", "O", "(Ljava/lang/String;)Lv20/s$d;", "Lql2/a;", "actionPattern", "Ltz2/v;", "tracking", "", "b", "(Lql2/a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lv20/k0;", "R", "(Lv20/s$d;)Lv20/k0;", "Lv20/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvj0/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pb2.i */
/* loaded from: classes19.dex */
public final class C59835i extends AbstractC62635p<ShoppingBannerFragment.OverlayContent> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ShoppingBannerFragment bannerData;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC77835d signalProvider;

    /* compiled from: ShoppingBannerContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pb2.i$a */
    public static final class a implements Function4<ShoppingBannerFragment.OverlayContent, lp0, InterfaceC3048a, Integer, Unit> {
        public a() {
        }

        /* renamed from: a */
        public final void m187063a(ShoppingBannerFragment.OverlayContent contentData, lp0 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(contentData, "contentData");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-560785980, i14, -1, "com.eg.shareduicomponents.lodging.banner.ShoppingBannerContentProvider.Content.<anonymous> (ShoppingBannerContentProvider.kt:58)");
            }
            ShoppingBannerOverlayContentPlainFragment shoppingBannerOverlayContentPlainFragmentM187062R = C59835i.this.m187062R(contentData);
            List<String> listM242271b = shoppingBannerOverlayContentPlainFragmentM187062R != null ? shoppingBannerOverlayContentPlainFragmentM187062R.m242271b() : null;
            ShoppingBannerOverlayContentPlainFragment shoppingBannerOverlayContentPlainFragmentM187062R2 = C59835i.this.m187062R(contentData);
            List<ShoppingBannerOverlayContentPlainFragment.ActionTrigger> listM242270a = shoppingBannerOverlayContentPlainFragmentM187062R2 != null ? shoppingBannerOverlayContentPlainFragmentM187062R2.m242270a() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "SHOPPING_BANNER_CONTENT_PROVIDER");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM15206a, c18518c.m48144E5(interfaceC3048a2, i15));
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a2, i15));
            C59835i c59835i = C59835i.this;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(-2130355740);
            if (listM242271b != null) {
                Iterator<T> it = listM242271b.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048a2 = interfaceC3048a;
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (listM242270a == null || listM242270a.isEmpty()) {
                listM242270a = null;
            }
            interfaceC3048a2.mo12271u(561916212);
            if (listM242270a != null) {
                Modifier.Companion companion4 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion4);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                interfaceC3048a2.mo12271u(-862931701);
                for (ShoppingBannerOverlayContentPlainFragment.ActionTrigger actionTrigger : listM242270a) {
                    ShoppingBannerOverlayContentPlainFragment.OnShoppingLink onShoppingLink = actionTrigger.getOnShoppingLink();
                    ShoppingLinkFragment shoppingLinkFragment = onShoppingLink != null ? onShoppingLink.getShoppingLinkFragment() : null;
                    ShoppingBannerOverlayContentPlainFragment.OnShoppingButton onShoppingButton = actionTrigger.getOnShoppingButton();
                    C59834h.m187049m(shoppingLinkFragment, onShoppingButton != null ? onShoppingButton.getLodgingCardShoppingButton() : null, c59835i.signalProvider, interfaceC3048a2, 0, 0);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(ShoppingBannerFragment.OverlayContent overlayContent, lp0 lp0Var, InterfaceC3048a interfaceC3048a, Integer num) {
            m187063a(overlayContent, lp0Var, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C59835i(@NotNull ShoppingBannerFragment bannerData, InterfaceC77835d interfaceC77835d) {
        Intrinsics.checkNotNullParameter(bannerData, "bannerData");
        this.bannerData = bannerData;
        this.signalProvider = interfaceC77835d;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public ShoppingBannerFragment.OverlayContent mo63541e(String contentId) {
        List<ShoppingBannerFragment.OverlayContent> listM242309b = this.bannerData.m242309b();
        Object obj = null;
        if (listM242309b == null) {
            return null;
        }
        Iterator<T> it = listM242309b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((ShoppingBannerFragment.OverlayContent) next).getShoppingBannerOverlayContentGroupFragment().getContentId(), contentId)) {
                obj = next;
                break;
            }
        }
        return (ShoppingBannerFragment.OverlayContent) obj;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public String mo63540c(@NotNull ShoppingBannerFragment.OverlayContent contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public String mo63542f(@NotNull ShoppingBannerFragment.OverlayContent contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        ShoppingBannerOverlayContentPlainFragment shoppingBannerOverlayContentPlainFragmentM187062R = m187062R(contentData);
        if (shoppingBannerOverlayContentPlainFragmentM187062R != null) {
            return shoppingBannerOverlayContentPlainFragmentM187062R.getTitle();
        }
        return null;
    }

    /* renamed from: R */
    public final ShoppingBannerOverlayContentPlainFragment m187062R(ShoppingBannerFragment.OverlayContent overlayContent) {
        ShoppingBannerOverlayContentGroupFragment.OnShoppingBannerOverlayContentPlain onShoppingBannerOverlayContentPlain = overlayContent.getShoppingBannerOverlayContentGroupFragment().getContent().getOnShoppingBannerOverlayContentPlain();
        if (onShoppingBannerOverlayContentPlain != null) {
            return onShoppingBannerOverlayContentPlain.getShoppingBannerOverlayContentPlainFragment();
        }
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: b */
    public void mo63539b(@NotNull InterfaceC62620a actionPattern, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionPattern, "actionPattern");
        interfaceC3048a.mo12271u(-1760470536);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1760470536, i14, -1, "com.eg.shareduicomponents.lodging.banner.ShoppingBannerContentProvider.Content (ShoppingBannerContentProvider.kt:54)");
        }
        m194925B(interfaceC74590v, null, null, C76975c.m241308e(-560785980, true, new a(), interfaceC3048a, 54), interfaceC3048a, ((i14 >> 3) & 14) | 3072 | ((i14 << 6) & 57344), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
