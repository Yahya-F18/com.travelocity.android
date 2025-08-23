package k72;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import h72.C31485b;
import j72.AbstractC36213a;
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
import lt.HelpArticleCard;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: HelpArticleCardContent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Llt/j1;", "helpArticleCard", "Lkotlin/Function1;", "Lj72/a;", "", "onArticleLinkClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llt/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k72.s0 */
/* loaded from: classes19.dex */
public final class C38839s0 {
    /* renamed from: c */
    public static final void m116096c(@NotNull final HelpArticleCard helpArticleCard, @NotNull final Function1<? super AbstractC36213a, Unit> onArticleLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        int i16;
        Icon icon;
        Intrinsics.checkNotNullParameter(helpArticleCard, "helpArticleCard");
        Intrinsics.checkNotNullParameter(onArticleLinkClick, "onArticleLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1525299181);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(helpArticleCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onArticleLinkClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1525299181, i15, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.HelpArticleCardContent (HelpArticleCardContent.kt:27)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            HelpArticleCard.HelpArticleHeadingSection helpArticleHeadingSection = helpArticleCard.getHelpArticleHeadingSection();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1300722506);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(helpArticleCard) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: k72.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38839s0.m116097d(helpArticleCard, onArticleLinkClick, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O, 7, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7349l(modifierM8471d, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null), "Help Articles Card Header");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i17)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            HelpArticleCard.Icon icon2 = helpArticleHeadingSection.getIcon();
            C62959d c62959dM195969j = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(449155701);
            if (c62959dM195969j == null) {
                companion = companion2;
                i16 = 3;
            } else {
                companion = companion2;
                i16 = 3;
                C62963h.m195963d(null, c62959dM195969j, null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 61);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(helpArticleHeadingSection.getHeadingText(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << i16, 56);
            HelpArticleCard.MoreHelpArticleLink moreHelpArticleLink = helpArticleCard.getMoreHelpArticleLink();
            interfaceC3048aMo12172C.mo12271u(449165956);
            if (moreHelpArticleLink != null) {
                interfaceC3048aMo12172C.mo12271u(449169573);
                C62963h.m195963d(null, C62963h.m195969j(moreHelpArticleLink.getMoreArticleLink().getIcon().getIcon(), null, null, i16, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 61);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38839s0.m116098e(helpArticleCard, onArticleLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m116097d(HelpArticleCard helpArticleCard, Function1 function1, InterfaceC74590v interfaceC74590v) {
        HelpArticleCard.MoreHelpArticleLink moreHelpArticleLink = helpArticleCard.getMoreHelpArticleLink();
        if (moreHelpArticleLink != null) {
            function1.invoke(new AbstractC36213a.ByArticleProduct(moreHelpArticleLink.getMoreArticleLink().getProduct(), moreHelpArticleLink.getMoreArticleLink().getProductId()));
            C31485b.m93681e(interfaceC74590v, moreHelpArticleLink.getMoreArticleLink().getProductId());
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m116098e(HelpArticleCard helpArticleCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116096c(helpArticleCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
