package ez2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.C8508g;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p618te.DynamicCardCompositionFragment;

/* compiled from: YelpRating.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lte/a1$e;", "src", "", "b", "(Lte/a1$e;Landroidx/compose/runtime/a;I)V", "", "rating", "", "d", "(D)Ljava/lang/String;", IconElement.JSON_PROPERTY_ICON, "", "e", "(Ljava/lang/String;)Z", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ez2.b */
/* loaded from: classes2.dex */
public final class C26141b {
    /* renamed from: b */
    public static final void m77479b(@NotNull final DynamicCardCompositionFragment.Rating src, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(src, "src");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(454360775);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(src) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(454360775, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.yelprating.YelpRating (YelpRating.kt:30)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7563G = C2043r1.m7563G(companion, null, false, 3, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7563G);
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
            String strM77481d = m77481d(src.getRating());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C8508g.m34585a(strM77481d, "Yelp Rating", C2043r1.m7574i(C2043r1.m7557A(companion, C42759h.m134762p(c18518c.m48508y4(interfaceC3048aMo12172C, i16) + c18518c.m48183J4(interfaceC3048aMo12172C, i16))), c18518c.m48215N4(interfaceC3048aMo12172C, i16)), null, null, null, null, 0.0f, null, 0, interfaceC3048aMo12172C, 48, 1016);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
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
            String primary = src.getPrimary();
            interfaceC3048aMo12172C.mo12271u(-2137384544);
            if (primary != null) {
                C18465v0.m46468a(primary, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            String secondary = src.getSecondary();
            interfaceC3048aMo12172C.mo12271u(-2137378688);
            if (secondary != null) {
                C18465v0.m46468a(secondary, new AbstractC52073a.a(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ez2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26141b.m77480c(src, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m77480c(DynamicCardCompositionFragment.Rating rating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m77479b(rating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final String m77481d(double d14) {
        return d14 >= 4.875d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_5-3x.png" : d14 >= 4.25d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_4_half-3x.png" : d14 >= 3.875d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_4-3x.png" : d14 >= 3.25d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_3_half-3x.png" : d14 >= 2.875d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_3-3x.png" : d14 >= 2.25d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_2_half-3x.png" : d14 >= 1.875d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_2-3x.png" : d14 >= 1.25d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_2_1_half-3x.png" : d14 >= 0.25d ? "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_half-3x.png" : "https://a.travel-assets.com/travel-assets-manager/vac-yelp-review-ribbon-ios-medium/Review_Ribbon_medium_20_0-3x.png";
    }

    /* renamed from: e */
    public static final boolean m77482e(String str) {
        return Intrinsics.m123810e(str, "yelp_star");
    }
}
