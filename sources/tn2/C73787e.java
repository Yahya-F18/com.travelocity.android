package tn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import j30.TravellerSearchQuery;
import java.util.List;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import l30.Action;
import l30.ItemSummary;
import l30.ReviewSummaryItems;
import l30.TravellerSearchDialogCTAFragment;
import l30.TravellerSearchSummary;

/* compiled from: TravelerQAOverlayExtensions.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0006\u001a\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0006\u001a\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0006\u001a\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\t¨\u0006\u001d"}, m122960d2 = {"Lj30/b$d;", "Lj30/b$e;", "i", "(Lj30/b$d;)Lj30/b$e;", "", "k", "(Lj30/b$d;)Ljava/lang/String;", "Lke/a;", "h", "(Lj30/b$d;)Lke/a;", "", "Ll30/l2$d;", "l", "(Lj30/b$d;)Ljava/util/List;", "Ll30/v$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll30/k0;", PhoneLaunchActivity.TAG, "(Ll30/k0;)Ljava/lang/String;", "g", "m", "j", "e", "Lj30/b$a;", "d", "(Lj30/b$d;)Lj30/b$a;", "b", "(Lj30/b$a;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tn2.e */
/* loaded from: classes2.dex */
public final class C73787e {
    /* renamed from: a */
    public static final List<ItemSummary.ReviewItem> m232657a(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.ItemSummary itemSummary;
        ItemSummary itemSummary2;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null || (itemSummary = travellerSearchSummary.getItemSummary()) == null || (itemSummary2 = itemSummary.getItemSummary()) == null) {
            return null;
        }
        return itemSummary2.m135365c();
    }

    /* renamed from: b */
    public static final String m232658b(TravellerSearchQuery.CallToAction callToAction) {
        TravellerSearchDialogCTAFragment travellerSearchDialogCTAFragment;
        TravellerSearchDialogCTAFragment.Button button;
        EgdsButton egdsButton;
        if (callToAction == null || (travellerSearchDialogCTAFragment = callToAction.getTravellerSearchDialogCTAFragment()) == null || (button = travellerSearchDialogCTAFragment.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return egdsButton.getPrimary();
    }

    /* renamed from: c */
    public static final ClickStreamEventFragment m232659c(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.CallToAction callToAction;
        TravellerSearchDialogCTAFragment travellerSearchDialogCTAFragment;
        TravellerSearchDialogCTAFragment.ImpressionAnalytics impressionAnalytics;
        Action action;
        Action.ClickEvent clickEvent;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (callToAction = travellerSearch.getCallToAction()) == null || (travellerSearchDialogCTAFragment = callToAction.getTravellerSearchDialogCTAFragment()) == null || (impressionAnalytics = travellerSearchDialogCTAFragment.getImpressionAnalytics()) == null || (action = impressionAnalytics.getAction()) == null || (clickEvent = action.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    /* renamed from: d */
    public static final TravellerSearchQuery.CallToAction m232660d(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null) {
            return null;
        }
        return travellerSearch.getCallToAction();
    }

    /* renamed from: e */
    public static final String m232661e(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null) {
            return null;
        }
        return travellerSearch.getDisclaimerText();
    }

    /* renamed from: f */
    public static final String m232662f(ReviewSummaryItems reviewSummaryItems) {
        ReviewSummaryItems.Footer footer;
        ReviewSummaryItems.Primary primary;
        if (reviewSummaryItems == null || (footer = reviewSummaryItems.getFooter()) == null || (primary = footer.getPrimary()) == null) {
            return null;
        }
        return primary.getText();
    }

    /* renamed from: g */
    public static final String m232663g(ReviewSummaryItems reviewSummaryItems) {
        ReviewSummaryItems.Footer footer;
        if (reviewSummaryItems == null || (footer = reviewSummaryItems.getFooter()) == null) {
            return null;
        }
        return footer.getText();
    }

    /* renamed from: h */
    public static final ClickStreamEventFragment m232664h(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.ItemSummary itemSummary;
        ItemSummary itemSummary2;
        ItemSummary.ImpressionAnalytics impressionAnalytics;
        ItemSummary.ClickEvent clickEvent;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null || (itemSummary = travellerSearchSummary.getItemSummary()) == null || (itemSummary2 = itemSummary.getItemSummary()) == null || (impressionAnalytics = itemSummary2.getImpressionAnalytics()) == null || (clickEvent = impressionAnalytics.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    /* renamed from: i */
    public static final TravellerSearchQuery.Review m232665i(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null) {
            return null;
        }
        return travellerSearch.getReview();
    }

    /* renamed from: j */
    public static final String m232666j(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.ItemSummary itemSummary;
        ItemSummary itemSummary2;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null || (itemSummary = travellerSearchSummary.getItemSummary()) == null || (itemSummary2 = itemSummary.getItemSummary()) == null) {
            return null;
        }
        return itemSummary2.getItemHeader();
    }

    /* renamed from: k */
    public static final String m232667k(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null) {
            return null;
        }
        return travellerSearchSummary.getHeading();
    }

    /* renamed from: l */
    public static final List<TravellerSearchSummary.Item> m232668l(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null) {
            return null;
        }
        return travellerSearchSummary.m135241e();
    }

    /* renamed from: m */
    public static final String m232669m(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null) {
            return null;
        }
        return travellerSearchSummary.getSubHeading();
    }
}
