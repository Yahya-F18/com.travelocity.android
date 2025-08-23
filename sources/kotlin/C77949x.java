package kotlin;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C36807i4;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p378kc.AffiliatesCarousel;
import p378kc.AffiliatesCarouselItem;
import p378kc.AffiliatesIconText;
import p378kc.AffiliatesLodgingCardCarouselItem;
import p378kc.AffiliatesOutwardLinkAction;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;

/* compiled from: ViewStatsAlternateProperties.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\r\u001a\u00020\u00072\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a:\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00122!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\u0016\u0010\u0011\u001a\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0011\u001a\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001d\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b \u0010\u0011\u001a\u0019\u0010!\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b!\u0010\u0011\u001a\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\"H\u0001¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0003H\u0003¢\u0006\u0004\b&\u0010\u0011\u001a\u0019\u0010(\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b(\u0010\u0011¨\u0006)"}, m122960d2 = {"Lkc/o3;", "data", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onItemSelected", "K", "(Lkc/o3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lkc/o3$a;", "o", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "title", "q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkc/yh;", "onClick", "M", "(Lkc/yh;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "I", "subTitle", "G", "E", "(Lkc/yh;Landroidx/compose/runtime/a;I)V", "overAllDescription", "reviewsStat", "y", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "overAllRating", "A", "C", "Lkc/ce;", "u", "(Lkc/ce;Landroidx/compose/runtime/a;I)V", Constants.HOTEL_FILTER_AMENITIES_KEY, "s", "token", "w", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vk1.x */
/* loaded from: classes18.dex */
public final class C77949x {

    /* compiled from: ViewStatsAlternateProperties.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk1.x$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliatesCarousel.Item> f319240d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f319241e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<AffiliatesCarousel.Item> list, Function1<? super String, Unit> function1) {
            this.f319240d = list;
            this.f319241e = function1;
        }

        /* renamed from: a */
        public final void m245015a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1732239481, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.AlternatePropertyCarousel.<anonymous> (ViewStatsAlternateProperties.kt:68)");
            }
            AffiliatesCarousel.Item item = (AffiliatesCarousel.Item) CollectionsKt.m123365x0(this.f319240d, i14);
            AffiliatesCarouselItem affiliatesCarouselItem = item != null ? item.getAffiliatesCarouselItem() : null;
            AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem = affiliatesCarouselItem != null ? affiliatesCarouselItem.getAffiliatesLodgingCardCarouselItem() : null;
            if (affiliatesLodgingCardCarouselItem != null) {
                C77949x.m244982M(affiliatesLodgingCardCarouselItem, this.f319241e, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m245015a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ViewStatsAlternateProperties.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vk1.x$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesLodgingCardCarouselItem f319242d;

        public b(AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem) {
            this.f319242d = affiliatesLodgingCardCarouselItem;
        }

        /* renamed from: a */
        public final void m245016a(InterfaceC3048a interfaceC3048a, int i14) {
            Image image;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(613860303, i14, -1, "com.eg.shareduicomponents.affiliate.viewstats.ViewStatsPropertyItem.<anonymous> (ViewStatsAlternateProperties.kt:110)");
            }
            AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem = this.f319242d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AffiliatesLodgingCardCarouselItem.Image image2 = affiliatesLodgingCardCarouselItem.getImage();
            C77949x.m244972C((image2 == null || (image = image2.getImage()) == null) ? null : image.m120543g(), interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C77949x.m244978I(affiliatesLodgingCardCarouselItem.getTitle(), interfaceC3048a, 0);
            C77949x.m244976G(affiliatesLodgingCardCarouselItem.getSubTitle(), interfaceC3048a, 0);
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
            List<AffiliatesLodgingCardCarouselItem.Amenity> listM120153a = affiliatesLodgingCardCarouselItem.m120153a();
            List listI1 = listM120153a != null ? CollectionsKt.m123336i1(listM120153a, 3) : null;
            interfaceC3048a.mo12271u(612071028);
            if (listI1 != null) {
                Iterator it = listI1.iterator();
                while (it.hasNext()) {
                    C77949x.m245009u(((AffiliatesLodgingCardCarouselItem.Amenity) it.next()).getAffiliatesIconText(), interfaceC3048a, 0);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C77949x.m244974E(affiliatesLodgingCardCarouselItem, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m245016a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m244970A(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1601572023);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1601572023, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.OverallRating (ViewStatsAlternateProperties.kt:197)");
            }
            if (str != null) {
                int iM99604b = C33529t.INSTANCE.m99604b();
                AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18465v0.m46468a(str, cVar, C3519q2.m15206a(companion, "viewStatsAlternatePropertyOverAllRating"), iM99604b, 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 28032, 32);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m244971B(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m244971B(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244970A(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m244972C(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-475210355);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-475210355, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.PropertyImage (ViewStatsAlternateProperties.kt:215)");
            }
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7568c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.55f), "viewStatsAlternatePropertyImage"), null, null, EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24624, 0, 8172);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m244973D(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m244973D(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244972C(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m244974E(@NotNull final AffiliatesLodgingCardCarouselItem data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(842415896);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(842415896, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.PropertyReview (ViewStatsAlternateProperties.kt:170)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            m244970A(data.getOverAllRating(), interfaceC3048aMo12172C, 0);
            m245013y(data.getOverAllDescription(), data.getReviewsStat(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m244975F(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m244975F(AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244974E(affiliatesLodgingCardCarouselItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m244976G(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-441470070);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-441470070, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.PropertySubtitle (ViewStatsAlternateProperties.kt:152)");
            }
            if (str != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(companion, "viewStatsAlternatePropertySubtitle"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 28032, 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m244977H(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m244977H(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244976G(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m244978I(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(968524656);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(968524656, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.PropertyTitle (ViewStatsAlternateProperties.kt:135)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "viewStatsAlternatePropertyTitle"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 28032, 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m244979J(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m244979J(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244978I(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m244980K(@NotNull final AffiliatesCarousel data, @NotNull final Function1<? super String, Unit> onItemSelected, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1375184124);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemSelected) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1375184124, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.ViewStatsAlternateProperty (ViewStatsAlternateProperties.kt:49)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            m245005q(data.getTitle(), interfaceC3048aMo12172C, 0);
            m245003o(data.m118724a(), onItemSelected, interfaceC3048aMo12172C, i15 & 112);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m244981L(data, onItemSelected, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m244981L(AffiliatesCarousel affiliatesCarousel, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244980K(affiliatesCarousel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m244982M(final AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1463806238);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesLodgingCardCarouselItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1463806238, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.ViewStatsPropertyItem (ViewStatsAlternateProperties.kt:91)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(companion, c18518c.m48255S4(interfaceC3048aMo12172C, i16)), c18518c.m48302Y4(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-345574516);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(affiliatesLodgingCardCarouselItem) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vk1.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77949x.m244983N(affiliatesLodgingCardCarouselItem, interfaceC74590vM234673a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(613860303, true, new b(affiliatesLodgingCardCarouselItem), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C2258n.m8471d(modifierM7574i, false, null, null, (Function0) objMo12199O, 7, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m244984O(affiliatesLodgingCardCarouselItem, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m244983N(AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem, InterfaceC74590v interfaceC74590v, Function1 function1) {
        AffiliatesOutwardLinkAction affiliatesOutwardLinkActionM110278a = C36807i4.m110278a(affiliatesLodgingCardCarouselItem);
        if (affiliatesOutwardLinkActionM110278a != null) {
            C75879b.m237776a(interfaceC74590v, affiliatesOutwardLinkActionM110278a, "View Stats Panel");
            function1.invoke(affiliatesOutwardLinkActionM110278a.getUrl());
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m244984O(AffiliatesLodgingCardCarouselItem affiliatesLodgingCardCarouselItem, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244982M(affiliatesLodgingCardCarouselItem, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m245003o(final List<AffiliatesCarousel.Item> list, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-227138786);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-227138786, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.AlternatePropertyCarousel (ViewStatsAlternateProperties.kt:59)");
            }
            C46540c.m146581f(list.size(), C3519q2.m15206a(Modifier.INSTANCE, "viewStatsAlternatePropertyCarousel"), C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 6, 2), AbstractC53901a.b.f216058b, null, true, null, null, null, null, C76975c.m241308e(1732239481, true, new a(list, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (AbstractC53901a.b.f216059c << 9) | 196656, 6, 976);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m245004p(list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m245004p(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245003o(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m245005q(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2104067474);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2104067474, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.AlternatePropertyTitle (ViewStatsAlternateProperties.kt:76)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "viewStatsAlternateHeading"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.e.f208129f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m245006r(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m245006r(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245005q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m245007s(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2118024796);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2118024796, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.Amenities (ViewStatsAlternateProperties.kt:237)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "viewStatsAlternatePropertyAmenities"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (i15 & 14) | 28032 | (AbstractC52073a.b.f208126f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m245008t(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m245008t(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245007s(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m245009u(@NotNull final AffiliatesIconText data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(490889828);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(490889828, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.AmenitiesItem (ViewStatsAlternateProperties.kt:229)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            Icon icon = data.getGraphic().getIcon();
            m245011w(icon != null ? icon.getToken() : null, interfaceC3048aMo12172C, 0);
            m245007s(data.getText().getEgdsStylizedTextFragment().getText(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m245010v(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m245010v(AffiliatesIconText affiliatesIconText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245009u(affiliatesIconText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m245011w(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(761760446);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(761760446, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.CheckMark (ViewStatsAlternateProperties.kt:252)");
            }
            if (str != null) {
                Integer numM195972m = C62963h.m195972m(str, "icon__", interfaceC3048aMo12172C, 48, 0);
                int iIntValue = numM195972m != null ? numM195972m.intValue() : C18376R.drawable.icon__check;
                EnumC59867a enumC59867a = EnumC59867a.f237975f;
                int color = EnumC52075c.f208134e.getColor();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18470y.m46500a(iIntValue, enumC59867a, C3519q2.m15206a(companion, "viewStatsAlternatePropertyAmenitiesCheck"), null, Integer.valueOf(color), interfaceC3048aMo12172C, 432, 8);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m245012x(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m245012x(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245011w(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m245013y(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1701511085);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1701511085, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.OverAllDescription (ViewStatsAlternateProperties.kt:178)");
            }
            if (str != null) {
                interfaceC3048aMo12172C.mo12271u(-39533500);
                if (str2 != null) {
                    C18465v0.m46468a(str + " " + str2, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "viewStatsAlternatePropertyOverAllDescription"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 28032, 32);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77949x.m245014z(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m245014z(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245013y(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
