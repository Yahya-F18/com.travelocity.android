package a02;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.C7308i;
import c02.ContentLoadingConfig;
import c02.ContentSizeConfig;
import com.expediagroup.egds.components.core.composables.AbstractC18442m;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21639b;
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
import md0.nh0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pq1.C60875j;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;

/* compiled from: DiscoveryCarouselLoading.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lmd0/nh0;", "discoveryCardContentSize", "", "b", "(Lmd0/nh0;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a02.s */
/* loaded from: classes19.dex */
public final class C0066s {

    /* compiled from: DiscoveryCarouselLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a02.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContentSizeConfig f307d;

        public a(ContentSizeConfig contentSizeConfig) {
            this.f307d = contentSizeConfig;
        }

        /* renamed from: a */
        public final void m195a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1462199568, i14, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryCarouselLoading.<anonymous>.<anonymous>.<anonymous> (DiscoveryCarouselLoading.kt:53)");
            }
            ContentLoadingConfig cardLoadingConfig = this.f307d.getCardLoadingConfig();
            Modifier cardLoadingSize = cardLoadingConfig.getCardLoadingSize();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, cardLoadingSize);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C60875j.m190233i(null, EnumC21639b.f74830d, 0.0f, cardLoadingConfig.getBlockHeight(), 0.0f, null, true, null, interfaceC3048a, 1572912, 181);
            C60875j.m190242r(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b)), null, cardLoadingConfig.getSecondLine(), null, null, 0.0f, null, interfaceC3048a, 0, 122);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m195a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m193b(@NotNull final nh0 discoveryCardContentSize, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(discoveryCardContentSize, "discoveryCardContentSize");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(969341440);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(discoveryCardContentSize) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(969341440, i15, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryCarouselLoading (DiscoveryCarouselLoading.kt:27)");
            }
            ContentSizeConfig contentSizeConfigM30820c = new C7308i(discoveryCardContentSize).m30820c(interfaceC3048aMo12172C, 0);
            AbstractC18442m.b bVar = new AbstractC18442m.b(false, false, 0.0f, new AbstractC18442m.VisibleItemsConfig(contentSizeConfigM30820c.getContentSizeBreakPoints().getSizeS(), contentSizeConfigM30820c.getContentSizeBreakPoints().getSizeM(), contentSizeConfigM30820c.getContentSizeBreakPoints().getSizeLorXL(), contentSizeConfigM30820c.getContentSizeBreakPoints().getSizeLorXL(), contentSizeConfigM30820c.getContentSizeBreakPoints().getSizeLorXL()), 7, null);
            Modifier modifierM6777c = C1882e.m6777c(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), C18516a.f60310a.m47731lp(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(C18518c.f60317a.m48317a5(interfaceC3048aMo12172C, C18518c.f60318b)));
            C2008g c2008g = C2008g.f10113a;
            int i16 = AbstractC18442m.b.f57332f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(bVar.m46076a(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6777c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-11395950);
            int iMo46078c = bVar.mo46078c(interfaceC3048aMo12172C, i16) + 1;
            for (int i17 = 0; i17 < iMo46078c; i17++) {
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1462199568, true, new a(contentSizeConfigM30820c), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), null, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: a02.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0066s.m194c(discoveryCardContentSize, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m194c(nh0 nh0Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193b(nh0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
