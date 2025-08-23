package fe2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import ed2.AbstractC24599g;
import ed2.LodgingBadgeData;
import ge.EgdsStandardBadge;
import ke.Mark;
import kotlin.Metadata;
import p497oy.LodgingCard;
import p497oy.LodgingPriceSection;
import qr1.C62959d;
import qr1.C62963h;
import s72.C68039o;

/* compiled from: LodgingPriceSectionData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Loy/c1$o0;", "priceSectionData", "Lfe2/a;", "b", "(Loy/c1$o0;)Lfe2/a;", "Lge/r7;", "Led2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lge/r7;)Led2/a;", "Lge/r7$a;", "graphic", "Led2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/r7$a;)Led2/g;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fe2.b */
/* loaded from: classes19.dex */
public final class C27054b {
    /* renamed from: a */
    public static final AbstractC24599g m80308a(EgdsStandardBadge.Graphic graphic) {
        EgdsStandardBadge.OnIcon onIcon;
        Icon icon;
        C62959d c62959dM195969j;
        Mark mark;
        Mark mark2;
        if ((graphic != null ? graphic.getOnMark() : null) != null) {
            EgdsStandardBadge.OnMark onMark = graphic.getOnMark();
            String token = (onMark == null || (mark2 = onMark.getMark()) == null) ? null : mark2.getToken();
            if (token == null) {
                token = "";
            }
            EgdsStandardBadge.OnMark onMark2 = graphic.getOnMark();
            return new AbstractC24599g.b(token, (onMark2 == null || (mark = onMark2.getMark()) == null) ? null : mark.getDescription(), null);
        }
        if ((graphic != null ? graphic.getOnIcon() : null) == null || (onIcon = graphic.getOnIcon()) == null || (icon = onIcon.getIcon()) == null || (c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null)) == null) {
            return null;
        }
        return new AbstractC24599g.a(c62959dM195969j);
    }

    /* renamed from: b */
    public static final LodgingPriceSectionData m80309b(LodgingCard.PriceSection priceSection) {
        LodgingPriceSection.StandardBadge1 standardBadge;
        EgdsStandardBadge egdsStandardBadge;
        if (priceSection == null) {
            return null;
        }
        LodgingPriceSection.Badge badge = priceSection.getLodgingPriceSection().getBadge();
        LodgingBadgeData lodgingBadgeDataM80310c = (badge == null || (egdsStandardBadge = badge.getEgdsStandardBadge()) == null) ? null : m80310c(egdsStandardBadge);
        LodgingPriceSection.StandardBadge standardBadge2 = priceSection.getLodgingPriceSection().getStandardBadge();
        EgdsStandardBadge egdsStandardBadge2 = (standardBadge2 == null || (standardBadge = standardBadge2.getStandardBadge()) == null) ? null : standardBadge.getEgdsStandardBadge();
        LodgingPriceSection.PriceSummary priceSummary = priceSection.getLodgingPriceSection().getPriceSummary();
        return new LodgingPriceSectionData(lodgingBadgeDataM80310c, egdsStandardBadge2, priceSummary != null ? PriceSummaryData.INSTANCE.m36792b(priceSummary) : null, priceSection.getLodgingPriceSection().getPriceSummary());
    }

    /* renamed from: c */
    public static final LodgingBadgeData m80310c(EgdsStandardBadge egdsStandardBadge) {
        return new LodgingBadgeData(egdsStandardBadge.getAccessibility(), egdsStandardBadge.getText(), C68039o.m213524d(egdsStandardBadge.getTheme(), null, 1, null), m80308a(egdsStandardBadge.getGraphic()), egdsStandardBadge.getTheme(), egdsStandardBadge.getEgdsElementId());
    }
}
