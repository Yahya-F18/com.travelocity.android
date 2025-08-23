package sj1;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import ke.Image;
import kotlin.C36734c3;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesCreatorFragment;
import p237fc.AffiliatesInwardLinkAction;
import p237fc.AffiliatesTravelShopRecommendationSection;
import p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment;
import p237fc.AffiliatesTravelerShopCard;
import p237fc.AffiliatesViewMoreShopsCard;
import p307i2.C33519j;
import p307i2.C33529t;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCloseAction;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import ri2.C65483a;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.EnumC75422b;
import uk1.C75879b;
import w12.EnumC78671a;

/* compiled from: AffiliatesTravelerCollectionImmersiveView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u001aq\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aC\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\"\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00002\b\u0010 \u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010!\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"", "collectionId", "name", "Lfc/t$a;", "creatorImage", "description", "Lkotlin/Function0;", "", "onCloseSheet", "Lfc/d2;", "successResponseFragment", "onPrevious", "onNext", "titleHeadingAccessibilityLabel", "n", "(Ljava/lang/String;Ljava/lang/String;Lfc/t$a;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lfc/d2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lke/c2;", "creatorImageFragment", "Lfc/r1;", "affiliatesTravelShopRecommendationSection", "w", "(Landroidx/compose/ui/Modifier;Lke/c2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfc/r1;Landroidx/compose/runtime/a;II)V", "", "avatarSize", "testTag", "t", "(Landroidx/compose/ui/Modifier;Lke/c2;ILjava/lang/String;Landroidx/compose/runtime/a;II)V", "B", "(Lfc/r1;Landroidx/compose/runtime/a;I)V", "shopName", "shopUrl", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "z", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sj1.f0 */
/* loaded from: classes18.dex */
public final class C68814f0 {
    /* renamed from: A */
    public static final Unit m215135A(String str, String str2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m215165z(str, str2, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m215136B(@NotNull final AffiliatesTravelShopRecommendationSection affiliatesTravelShopRecommendationSection, InterfaceC3048a interfaceC3048a, final int i14) {
        AffiliatesTravelerShopCard.CreatorImage creatorImage;
        Image image;
        Intrinsics.checkNotNullParameter(affiliatesTravelShopRecommendationSection, "affiliatesTravelShopRecommendationSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-708130592);
        int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048aMo12172C.mo12203Q(affiliatesTravelShopRecommendationSection) ? 4 : 2) : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-708130592, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.TravelRecommendationView (AffiliatesTravelerCollectionImmersiveView.kt:269)");
            }
            final AffiliatesViewMoreShopsCard affiliatesViewMoreShopsCard = affiliatesTravelShopRecommendationSection.getViewMoreShopsCard().getAffiliatesViewMoreShopsCard();
            List<AffiliatesTravelShopRecommendationSection.Pick> listM79801c = affiliatesTravelShopRecommendationSection.m79801c();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String title = affiliatesTravelShopRecommendationSection.getTitle();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C18465v0.m46468a(title, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208141l, C33519j.INSTANCE.m99528d(), null, 8, null), C3519q2.m15206a(c2044s.mo7548c(C2043r1.m7561E(companion, null, false, 3, null), companion2.m12804g()), "Keep_browsing_experience_screen_heading_test_tag"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48517z5(interfaceC3048aMo12172C, i16)), "keep_browsing_experience_test_tag");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7569d(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), 0.0f, 1, null), "keep_browsing_experience_view_more_shop_card_test_tag");
            interfaceC3048aMo12172C.mo12271u(266471344);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesViewMoreShopsCard) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sj1.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68814f0.m215137C(affiliatesViewMoreShopsCard, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m215165z(affiliatesViewMoreShopsCard.getHeading(), affiliatesViewMoreShopsCard.getImage().getImage().m120543g(), 0, interfaceC3048aMo12172C, 0, 4);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM15206a3 = C3519q2.m15206a(C2043r1.m7569d(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), 0.0f, 1, null), "Keep_browsing_experience_picks_test_tag");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a3);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(696249552);
            int i17 = 0;
            for (Object obj : listM79801c) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C41063f.m123537x();
                }
                final AffiliatesTravelShopRecommendationSection.Pick pick = (AffiliatesTravelShopRecommendationSection.Pick) obj;
                AffiliatesTravelerShopCard affiliatesTravelerShopCard = pick.getAffiliatesTravelerShopCard();
                String shopName = affiliatesTravelerShopCard != null ? affiliatesTravelerShopCard.getShopName() : null;
                AffiliatesTravelerShopCard affiliatesTravelerShopCard2 = pick.getAffiliatesTravelerShopCard();
                String strM120543g = (affiliatesTravelerShopCard2 == null || (creatorImage = affiliatesTravelerShopCard2.getCreatorImage()) == null || (image = creatorImage.getImage()) == null) ? null : image.m120543g();
                Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, Modifier.INSTANCE, 1.0f, false, 2, null);
                interfaceC3048aMo12172C.mo12271u(-1546289001);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(pick) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: sj1.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68814f0.m215138D(pick, context, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM8471d2 = C2258n.m8471d(modifierM7546b, false, null, null, (Function0) objMo12199O2, 7, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d2);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a5 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion4.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion4.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                m215165z(shopName, strM120543g, i17, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12244l();
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C68814f0.m215139E(affiliatesTravelShopRecommendationSection, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m215137C(AffiliatesViewMoreShopsCard affiliatesViewMoreShopsCard, Context context, InterfaceC74590v interfaceC74590v) {
        String url;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction = affiliatesViewMoreShopsCard.getAction().getAffiliatesLinkAction().getAffiliatesInwardLinkAction();
        if (affiliatesInwardLinkAction != null && (url = affiliatesInwardLinkAction.getUrl()) != null) {
            C65483a.m204830c(C65483a.f262433a, context, url, false, false, true, false, false, 40, null);
        }
        AffiliatesInwardLinkAction affiliatesInwardLinkAction2 = affiliatesViewMoreShopsCard.getAction().getAffiliatesLinkAction().getAffiliatesInwardLinkAction();
        if (affiliatesInwardLinkAction2 != null) {
            C75879b.m237754S1(interfaceC74590v, affiliatesInwardLinkAction2, "Collection Keep Browsing");
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m215138D(AffiliatesTravelShopRecommendationSection.Pick pick, Context context, InterfaceC74590v interfaceC74590v) {
        AffiliatesTravelerShopCard.CardLinkAction cardLinkAction;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction;
        AffiliatesTravelerShopCard.CardLinkAction cardLinkAction2;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction2;
        String url;
        AffiliatesTravelerShopCard affiliatesTravelerShopCard = pick.getAffiliatesTravelerShopCard();
        if (affiliatesTravelerShopCard != null && (cardLinkAction2 = affiliatesTravelerShopCard.getCardLinkAction()) != null && (affiliatesInwardLinkAction2 = cardLinkAction2.getAffiliatesInwardLinkAction()) != null && (url = affiliatesInwardLinkAction2.getUrl()) != null) {
            C65483a.m204830c(C65483a.f262433a, context, url, false, false, true, false, false, 40, null);
        }
        AffiliatesTravelerShopCard affiliatesTravelerShopCard2 = pick.getAffiliatesTravelerShopCard();
        if (affiliatesTravelerShopCard2 != null && (cardLinkAction = affiliatesTravelerShopCard2.getCardLinkAction()) != null && (affiliatesInwardLinkAction = cardLinkAction.getAffiliatesInwardLinkAction()) != null) {
            C75879b.m237751R1(interfaceC74590v, affiliatesInwardLinkAction, "Collection Keep Browsing");
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m215139E(AffiliatesTravelShopRecommendationSection affiliatesTravelShopRecommendationSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215136B(affiliatesTravelShopRecommendationSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215153n(@org.jetbrains.annotations.NotNull final java.lang.String r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, @org.jetbrains.annotations.NotNull final p237fc.AffiliatesCreatorFragment.CreatorImage r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, java.lang.String r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1155
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68814f0.m215153n(java.lang.String, java.lang.String, fc.t$a, java.lang.String, kotlin.jvm.functions.Function0, fc.d2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m215154o() {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m215155p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -3.0f);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m215156q(Function0 function0, AffiliatesCloseAction affiliatesCloseAction, InterfaceC74590v interfaceC74590v, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        if (affiliatesCloseAction != null) {
            C75879b.m237721H1(interfaceC74590v, affiliatesCloseAction, "Collection Keep Browsing");
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m215157r(String str, String str2, AffiliatesCreatorFragment.CreatorImage creatorImage, String str3, Function0 function0, AffiliatesTravelerCollectionDetailsSuccessResponseFragment affiliatesTravelerCollectionDetailsSuccessResponseFragment, Function0 function02, Function0 function03, String str4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215153n(str, str2, creatorImage, str3, function0, affiliatesTravelerCollectionDetailsSuccessResponseFragment, function02, function03, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m215158s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m215159t(Modifier modifier, final Image image, final int i14, @NotNull final String testTag, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        Modifier modifier2;
        int i17;
        String strM120541e;
        String strM120543g;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1288828367);
        int i18 = i16 & 1;
        if (i18 != 0) {
            i17 = i15 | 6;
            modifier2 = modifier;
        } else if ((i15 & 6) == 0) {
            modifier2 = modifier;
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i15;
        } else {
            modifier2 = modifier;
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(image) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(testTag) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1288828367, i17, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AvatarProfileImage (AffiliatesTravelerCollectionImmersiveView.kt:246)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (image == null || (strM120541e = image.m120541e()) == null) {
                strM120541e = "";
            }
            if (image == null || (strM120543g = image.m120543g()) == null) {
                strM120543g = "";
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            int i19 = (i17 >> 6) & 14;
            AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(C71327f.m223050a(i14, interfaceC3048aMo12172C, i19), C71327f.m223050a(i14, interfaceC3048aMo12172C, i19), null);
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(modifier4, C2329e.m8723g()), testTag);
            interfaceC3048aMo12172C.mo12271u(479181886);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sj1.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68814f0.m215160u((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), strM120541e, sizeValue, enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8096);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68814f0.m215161v(modifier3, image, i14, testTag, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m215160u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m215161v(Modifier modifier, Image image, int i14, String str, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m215159t(modifier, image, i14, str, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m215162w(Modifier modifier, @NotNull final Image creatorImageFragment, @NotNull final String collectionId, @NotNull final String name, @NotNull final String description, final AffiliatesTravelShopRecommendationSection affiliatesTravelShopRecommendationSection, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(creatorImageFragment, "creatorImageFragment");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(806489716);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(creatorImageFragment) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(collectionId) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(name) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(description) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliatesTravelShopRecommendationSection) ? 131072 : 65536;
        }
        int i18 = i16;
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(806489716, i18, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.ImmersiveViewContent (AffiliatesTravelerCollectionImmersiveView.kt:177)");
            }
            boolean zIsControl = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322442Q0.getId()).isControl();
            Pair<Float, Integer> pairM109921g = C36734c3.f141119a.m109921g((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            float fFloatValue = pairM109921g.m122967a().floatValue();
            int iIntValue = pairM109921g.m122968b().intValue();
            float fMo6766x = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6766x(iIntValue * fFloatValue);
            System.out.println((Object) ("topBottomPaddingDp-in-device: " + C42759h.m134766u(fMo6766x) + " screenHeightPx: " + iIntValue));
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM13892a = C3274k.m13892a(C1998d1.m7349l(modifier4, c18518c.m48128C5(interfaceC3048aMo12172C, i19), fMo6766x), 1.0f);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i19)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM13892a);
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
            m215159t(null, creatorImageFragment, EnumC75422b.f305396l.getAvatarSize(), "immersive_view_creator_image", interfaceC3048aMo12172C, (i18 & 112) | 3072, 1);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            EnumC52075c enumC52075c = EnumC52075c.f208141l;
            C33519j.Companion companion2 = C33519j.INSTANCE;
            int iM99525a = companion2.m99525a();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            AbstractC52073a.e eVar = new AbstractC52073a.e(enumC52076d, enumC52075c, iM99525a, null, 8, null);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18465v0.m46468a(collectionId, eVar, C3519q2.m15206a(companion3, "immersive_view_collection_id"), 0, 0, null, interfaceC3048aMo12172C, ((i18 >> 6) & 14) | 384 | (AbstractC52073a.e.f208129f << 3), 56);
            C18465v0.m46468a(name, new AbstractC52073a.f(enumC52076d, enumC52075c, companion2.m99525a(), null, 8, null), C3519q2.m15206a(companion3, "immersive_view_collection_name"), 0, 0, null, interfaceC3048aMo12172C, ((i18 >> 9) & 14) | 384 | (AbstractC52073a.f.f208130f << 3), 56);
            if (zIsControl || affiliatesTravelShopRecommendationSection == null) {
                interfaceC3048aMo12172C.mo12271u(-467698040);
                Modifier modifierM15206a = C3519q2.m15206a(companion3, "immersive_view_collection_description");
                interfaceC3048aMo12172C.mo12271u(-430724393);
                boolean z14 = (57344 & i18) == 16384;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sj1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68814f0.m215163x(description, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(description, new AbstractC52073a.c(enumC52076d, enumC52075c, companion2.m99525a(), null, 8, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, ((i18 >> 12) & 14) | (AbstractC52073a.c.f208127f << 3), 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-467806540);
                m215136B(affiliatesTravelShopRecommendationSection, interfaceC3048aMo12172C, (i18 >> 15) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68814f0.m215164y(modifier3, creatorImageFragment, collectionId, name, description, affiliatesTravelShopRecommendationSection, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m215163x(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m215164y(Modifier modifier, Image image, String str, String str2, String str3, AffiliatesTravelShopRecommendationSection affiliatesTravelShopRecommendationSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215162w(modifier, image, str, str2, str3, affiliatesTravelShopRecommendationSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215165z(final java.lang.String r28, final java.lang.String r29, int r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68814f0.m215165z(java.lang.String, java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }
}
