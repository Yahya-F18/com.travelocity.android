package zz1;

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
import c02.AbstractC7318s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import j02.C35901p;
import jo.CollectionTabbedCarouselTileFragment;
import jo.DiscoveryHeading;
import jo.DiscoveryIncentivesMediaTileFragment;
import jo.DiscoveryIncentivesMediaTilePriceFragment;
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
import kotlin.text.StringsKt;
import l02.C42612r0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import n02.InterfaceC53526a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionTileContent;
import p307i2.C33520k;
import sy.PropertyPrice;
import t02.C71291s;
import u02.C74612c;

/* compiled from: DiscoveryPropertyCardContent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"", "pageIndex", "", "singleCardIdentifier", "Ljo/i$d;", "offer", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Ln02/a;", "onClickStreamEvent", "h", "(ILjava/lang/String;Ljo/i$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "offerData", "Landroidx/compose/ui/Modifier;", "modifier", PhoneLaunchActivity.TAG, "(Ljo/i$d;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "d", "Ldu/x0;", "Ljo/a5;", "j", "(Ldu/x0;)Ljo/a5;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zz1.a0 */
/* loaded from: classes19.dex */
public final class C88963a0 {
    /* renamed from: d */
    public static final void m279504d(final CollectionTabbedCarouselTileFragment.Offer offer, String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        final String str2 = str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1419585602);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1419585602, i15, -1, "com.eg.shareduicomponents.discovery.card.DiscoveryContentAndRatingSection (DiscoveryPropertyCardContent.kt:109)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            DiscoveryHeading discoveryHeadingM279510j = m279510j(offer.getDiscoveryIncentivesMediaTileFragment().getContent().getCollectionTileContent());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null);
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            int i18 = i15 & 112;
            C35901p.m107281h(discoveryHeadingM279510j, str2, companion2, cVar, bVar, null, true, null, c18518c.m48461s5(interfaceC3048aMo12172C, i17), c18518c.m48461s5(interfaceC3048aMo12172C, i17), 2, interfaceC3048aMo12172C, i18 | 1573248 | (AbstractC52073a.c.f208127f << 9) | (AbstractC52073a.b.f208126f << 12), 6, 160);
            interfaceC3048aMo12172C.mo12271u(-874958215);
            String highlight = discoveryHeadingM279510j.getHighlight();
            if (highlight == null || StringsKt.m130339n0(highlight)) {
                i16 = i17;
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            } else {
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            DiscoveryIncentivesMediaTileFragment.ProductRatingSummary productRatingSummary = offer.getDiscoveryIncentivesMediaTileFragment().getProductRatingSummary();
            interfaceC3048aMo12172C.mo12271u(-874951353);
            if (productRatingSummary == null) {
                str2 = str;
            } else {
                str2 = str;
                C74612c.m234699c(productRatingSummary, str2, C1998d1.m7350m(companion2, 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i16), 1, null), interfaceC3048aMo12172C, i18, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88963a0.m279505e(offer, str2, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m279505e(CollectionTabbedCarouselTileFragment.Offer offer, String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279504d(offer, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m279506f(final CollectionTabbedCarouselTileFragment.Offer offer, String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final String str2 = str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1547026395);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1547026395, i15, -1, "com.eg.shareduicomponents.discovery.card.DiscoveryPricingSection (DiscoveryPropertyCardContent.kt:76)");
            }
            DiscoveryIncentivesMediaTilePriceFragment.PropertyPrice propertyPrice = offer.getDiscoveryIncentivesMediaTileFragment().getPrice().getDiscoveryIncentivesMediaTilePriceFragment().getPropertyPrice();
            PropertyPrice propertyPrice2 = propertyPrice != null ? propertyPrice.getPropertyPrice() : null;
            if (propertyPrice2 != null) {
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                PropertyPrice propertyPrice3 = propertyPrice2;
                InterfaceC3070c.b bVarM12807j = companion.m12807j();
                InterfaceC3070c.c cVarM12798a = companion.m12798a();
                InterfaceC3070c.b bVarM12807j2 = companion.m12807j();
                EnumC52076d enumC52076d = EnumC52076d.f208150g;
                AbstractC52073a.e eVar = new AbstractC52073a.e(enumC52076d, null, 0, null, 14, null);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                str2 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C71291s.m222963f(propertyPrice3, str2, bVarM12807j, cVarM12798a, bVarM12807j2, modifier, null, C1998d1.m7352o(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), eVar, null, C1998d1.m7352o(companion2, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), new AbstractC52073a.c(null, null, 0, C33520k.INSTANCE.m99541d(), 7, null), new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null), false, null, null, interfaceC3048a2, (i15 & 112) | 28032 | ((i15 << 9) & 458752) | (AbstractC52073a.e.f208129f << 24), (AbstractC52073a.c.f208127f << 3) | 3072 | (AbstractC52073a.b.f208126f << 6), 49728);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88963a0.m279507g(offer, str2, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m279507g(CollectionTabbedCarouselTileFragment.Offer offer, String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279506f(offer, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m279508h(final int i14, @NotNull final String singleCardIdentifier, @NotNull final CollectionTabbedCarouselTileFragment.Offer offer, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, @NotNull final Function1<? super InterfaceC53526a, Unit> onClickStreamEvent, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(singleCardIdentifier, "singleCardIdentifier");
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onClickStreamEvent, "onClickStreamEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(977148466);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(singleCardIdentifier) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(offer) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClickStreamEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i16;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(977148466, i17, -1, "com.eg.shareduicomponents.discovery.card.DiscoveryPropertyCardContent (DiscoveryPropertyCardContent.kt:36)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "Discovery Card Container " + singleCardIdentifier), 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = i17 & 112;
            C42612r0.m134243g(i14, singleCardIdentifier, offer.getDiscoveryIncentivesMediaTileFragment(), interaction, onClickStreamEvent, interfaceC3048aMo12172C, i17 & 64638);
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifierM7573h2, c18518c.m48120B5(interfaceC3048aMo12172C, i19)), "Discovery Card Details Container " + singleCardIdentifier);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7352o = C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 0.0f, 11, null);
            int i24 = ((i17 >> 6) & 14) | i18;
            m279504d(offer, singleCardIdentifier, modifierM7352o, interfaceC3048aMo12172C, i24);
            m279506f(offer, singleCardIdentifier, c2038p1.mo7513c(companion, companion2.m12806i()), interfaceC3048aMo12172C, i24);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88963a0.m279509i(i14, singleCardIdentifier, offer, interaction, onClickStreamEvent, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m279509i(int i14, String str, CollectionTabbedCarouselTileFragment.Offer offer, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279508h(i14, str, offer, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final DiscoveryHeading m279510j(CollectionTileContent collectionTileContent) {
        return new DiscoveryHeading(collectionTileContent.getTitle(), "", collectionTileContent.getSubTitle(), null, collectionTileContent.getDescription(), null);
    }
}
