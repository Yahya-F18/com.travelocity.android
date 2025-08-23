package ih1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsPriceLockup;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh1.LXBadgeRating;
import jh1.LXCarouselCardData;
import jh1.LXPrice;
import jh1.LXRating;
import jh1.LXTimeDetail;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityCardBadgesFragment;
import p707wk.ActivityCardContentFragment;
import p707wk.ActivityCarousalContainerFragment;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityGraphicDialogTrigger;
import p707wk.ActivityImageHeaderCardFragment;
import sk.ActivityRecommendationCarousalQuery;
import uk.ActivityCardHeadingContentFragment;
import uk.ActivityCardReviewsRatingContentFragment;
import uk.ActivityCardSectionContentFragment;
import uk.ActivityCardTextContentFragment;
import uk.ActivityPriceDisplayFragment;
import uk.ActivityRowsFragment;

/* compiled from: LXPDPCarouselDataMapperExtensions.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0007*\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020!H\u0000¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Luk/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luk/n0;)Ljava/lang/String;", "Lwk/v0;", "i", "(Lwk/v0;)Ljava/lang/String;", "Ljh1/m;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "b", "(Ljh1/m;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Luk/l;", "g", "(Luk/l;)Ljh1/m;", "Ljh1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luk/l;)Ljh1/d;", "Luk/x;", "Ljh1/n;", "h", "(Luk/x;)Ljh1/n;", "Luk/i0;", "Ljh1/l;", PhoneLaunchActivity.TAG, "(Luk/i0;)Ljh1/l;", "Lwk/b2;", "activityPriceDisplayFragment", "activityCardReviewsRatingContentFragment", "activityCardTextContentFragment", "", "Ljh1/e;", "d", "(Lwk/b2;Luk/i0;Luk/l;Luk/x;)Ljava/util/List;", "Lsk/f$d;", "e", "(Lsk/f$d;)Ljava/util/List;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ih1.b */
/* loaded from: classes18.dex */
public final class C34618b {
    /* renamed from: a */
    public static final String m103135a(@NotNull ActivityRowsFragment activityRowsFragment) {
        ActivityCardHeadingContentFragment.Heading heading;
        EgdsHeading egdsHeading;
        Intrinsics.checkNotNullParameter(activityRowsFragment, "<this>");
        ActivityCardHeadingContentFragment activityCardHeadingContentFragment = activityRowsFragment.getActivityCardHeadingContentFragment();
        if (activityCardHeadingContentFragment == null || (heading = activityCardHeadingContentFragment.getHeading()) == null || (egdsHeading = heading.getEgdsHeading()) == null) {
            return null;
        }
        return egdsHeading.getText();
    }

    /* renamed from: b */
    public static final Icon m103136b(@NotNull LXRating lXRating) {
        ActivityDisclaimerDialogObject.Trigger trigger;
        ActivityGraphicDialogTrigger activityGraphicDialogTrigger;
        ActivityGraphicDialogTrigger.Graphic graphic;
        Intrinsics.checkNotNullParameter(lXRating, "<this>");
        ActivityDisclaimerDialogObject disclaimer = lXRating.getDisclaimer();
        if (disclaimer == null || (trigger = disclaimer.getTrigger()) == null || (activityGraphicDialogTrigger = trigger.getActivityGraphicDialogTrigger()) == null || (graphic = activityGraphicDialogTrigger.getGraphic()) == null) {
            return null;
        }
        return graphic.getIcon();
    }

    @NotNull
    /* renamed from: c */
    public static final LXBadgeRating m103137c(@NotNull ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment) {
        EgdsStandardBadge egdsStandardBadge;
        ActivityCardReviewsRatingContentFragment.Secondary secondary;
        EgdsTextWrapper egdsTextWrapper;
        EgdsStylizedText egdsStylizedText;
        Intrinsics.checkNotNullParameter(activityCardReviewsRatingContentFragment, "<this>");
        ActivityCardReviewsRatingContentFragment.ReviewRatingBadge reviewRatingBadge = activityCardReviewsRatingContentFragment.getReviewRatingBadge();
        String accessibility = null;
        EgdsStandardBadge egdsStandardBadge2 = reviewRatingBadge != null ? reviewRatingBadge.getEgdsStandardBadge() : null;
        List<ActivityCardReviewsRatingContentFragment.Secondary> listM237578e = activityCardReviewsRatingContentFragment.m237578e();
        String text = (listM237578e == null || (secondary = (ActivityCardReviewsRatingContentFragment.Secondary) CollectionsKt.firstOrNull(listM237578e)) == null || (egdsTextWrapper = secondary.getEgdsTextWrapper()) == null || (egdsStylizedText = egdsTextWrapper.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        ActivityCardReviewsRatingContentFragment.ReviewSuperlative reviewSuperlative = activityCardReviewsRatingContentFragment.getReviewSuperlative();
        EgdsStylizedText egdsStylizedText2 = reviewSuperlative != null ? reviewSuperlative.getEgdsStylizedText() : null;
        ActivityCardReviewsRatingContentFragment.ReviewRatingBadge reviewRatingBadge2 = activityCardReviewsRatingContentFragment.getReviewRatingBadge();
        if (reviewRatingBadge2 != null && (egdsStandardBadge = reviewRatingBadge2.getEgdsStandardBadge()) != null) {
            accessibility = egdsStandardBadge.getAccessibility();
        }
        return new LXBadgeRating(egdsStandardBadge2, egdsStylizedText2, text, null, null, accessibility, 24, null);
    }

    @NotNull
    /* renamed from: d */
    public static final List<LXCarouselCardData> m103138d(@NotNull ActivityImageHeaderCardFragment activityImageHeaderCardFragment, ActivityPriceDisplayFragment activityPriceDisplayFragment, ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment, ActivityCardTextContentFragment activityCardTextContentFragment) {
        ActivityCardBadgesFragment activityCardBadgesFragment;
        ActivityCardBadgesFragment.Secondary secondary;
        EgdsBadge egdsBadge;
        ActivityCardBadgesFragment activityCardBadgesFragment2;
        ActivityCardBadgesFragment.Primary primary;
        EgdsBadge egdsBadge2;
        ActivityImageHeaderCardFragment.Content content;
        ActivityCardContentFragment activityCardContentFragment;
        ActivityCardSectionContentFragment activityCardSectionContentFragment;
        List<ActivityCardSectionContentFragment.Row1> listM237625b;
        ActivityCardSectionContentFragment.Row1 row1;
        ActivityRowsFragment activityRowsFragment;
        Intrinsics.checkNotNullParameter(activityImageHeaderCardFragment, "<this>");
        List<ActivityImageHeaderCardFragment.Content> listM250948e = activityImageHeaderCardFragment.m250948e();
        String strM103135a = (listM250948e == null || (content = (ActivityImageHeaderCardFragment.Content) CollectionsKt.firstOrNull(listM250948e)) == null || (activityCardContentFragment = content.getActivityCardContentFragment()) == null || (activityCardSectionContentFragment = activityCardContentFragment.getActivityCardSectionContentFragment()) == null || (listM237625b = activityCardSectionContentFragment.m237625b()) == null || (row1 = (ActivityCardSectionContentFragment.Row1) CollectionsKt.firstOrNull(listM237625b)) == null || (activityRowsFragment = row1.getActivityRowsFragment()) == null) ? null : m103135a(activityRowsFragment);
        ActivityImageHeaderCardFragment.Image image = activityImageHeaderCardFragment.getImage();
        Image image2 = image != null ? image.getImage() : null;
        ActivityImageHeaderCardFragment.Badges badges = activityImageHeaderCardFragment.getBadges();
        EgdsStandardBadge egdsStandardBadge = (badges == null || (activityCardBadgesFragment2 = badges.getActivityCardBadgesFragment()) == null || (primary = activityCardBadgesFragment2.getPrimary()) == null || (egdsBadge2 = primary.getEgdsBadge()) == null) ? null : egdsBadge2.getEgdsStandardBadge();
        LXRating lXRatingM103141g = activityCardReviewsRatingContentFragment != null ? m103141g(activityCardReviewsRatingContentFragment) : null;
        LXTimeDetail lXTimeDetailM103142h = activityCardTextContentFragment != null ? m103142h(activityCardTextContentFragment) : null;
        LXPrice lXPriceM103140f = activityPriceDisplayFragment != null ? m103140f(activityPriceDisplayFragment) : null;
        ActivityImageHeaderCardFragment.Badges badges2 = activityImageHeaderCardFragment.getBadges();
        EgdsStandardBadge egdsStandardBadge2 = (badges2 == null || (activityCardBadgesFragment = badges2.getActivityCardBadgesFragment()) == null || (secondary = activityCardBadgesFragment.getSecondary()) == null || (egdsBadge = secondary.getEgdsBadge()) == null) ? null : egdsBadge.getEgdsStandardBadge();
        ActivityImageHeaderCardFragment.SaveItem saveItem = activityImageHeaderCardFragment.getSaveItem();
        ActivityImageHeaderCardFragment.Analytics analytics = activityImageHeaderCardFragment.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
        ActivityImageHeaderCardFragment.ClickAction clickAction = activityImageHeaderCardFragment.getClickAction();
        String activityId = activityImageHeaderCardFragment.getActivityId();
        if (activityId == null) {
            activityId = "";
        }
        return C41062e.m123518e(new LXCarouselCardData(strM103135a, image2, egdsStandardBadge, egdsStandardBadge2, lXRatingM103141g, lXTimeDetailM103142h, lXPriceM103140f, saveItem, clientSideAnalytics, clickAction, activityId, null, null, null, null, null, null, activityCardReviewsRatingContentFragment != null ? m103137c(activityCardReviewsRatingContentFragment) : null, 129024, null));
    }

    @NotNull
    /* renamed from: e */
    public static final List<LXCarouselCardData> m103139e(@NotNull ActivityRecommendationCarousalQuery.Recommendations recommendations) {
        ActivityPriceDisplayFragment activityPriceDisplayFragment;
        ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment;
        ActivityCardTextContentFragment activityCardTextContentFragment;
        List<ActivityImageHeaderCardFragment.Content> listM250948e;
        List<ActivityCardSectionContentFragment.Row1> listM237625b;
        Intrinsics.checkNotNullParameter(recommendations, "<this>");
        List<ActivityCarousalContainerFragment.Card> listM251359b = recommendations.getActivityRecommendationsComponent().getCarousel().getActivityCarousalContainerFragment().m251359b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM251359b.iterator();
        while (it.hasNext()) {
            ActivityImageHeaderCardFragment activityImageHeaderCardFragment = ((ActivityCarousalContainerFragment.Card) it.next()).getActivityCardFragment().getActivityImageHeaderCardFragment();
            if (activityImageHeaderCardFragment == null || (listM250948e = activityImageHeaderCardFragment.m250948e()) == null) {
                activityPriceDisplayFragment = null;
                activityCardReviewsRatingContentFragment = null;
                activityCardTextContentFragment = null;
            } else {
                activityPriceDisplayFragment = null;
                activityCardReviewsRatingContentFragment = null;
                activityCardTextContentFragment = null;
                for (ActivityImageHeaderCardFragment.Content content : listM250948e) {
                    ActivityPriceDisplayFragment activityPriceDisplayFragment2 = content.getActivityCardContentFragment().getActivityPriceDisplayFragment();
                    if (activityPriceDisplayFragment2 != null) {
                        activityPriceDisplayFragment = activityPriceDisplayFragment2;
                    }
                    ActivityCardSectionContentFragment activityCardSectionContentFragment = content.getActivityCardContentFragment().getActivityCardSectionContentFragment();
                    if (activityCardSectionContentFragment != null && (listM237625b = activityCardSectionContentFragment.m237625b()) != null) {
                        for (ActivityCardSectionContentFragment.Row1 row1 : listM237625b) {
                            if (row1.getActivityRowsFragment().getActivityCardReviewsRatingContentFragment() != null) {
                                activityCardReviewsRatingContentFragment = row1.getActivityRowsFragment().getActivityCardReviewsRatingContentFragment();
                            } else if (row1.getActivityRowsFragment().getActivityCardTextContentFragment() != null) {
                                activityCardTextContentFragment = row1.getActivityRowsFragment().getActivityCardTextContentFragment();
                            }
                        }
                    }
                }
            }
            List<LXCarouselCardData> listM103138d = activityImageHeaderCardFragment != null ? m103138d(activityImageHeaderCardFragment, activityPriceDisplayFragment, activityCardReviewsRatingContentFragment, activityCardTextContentFragment) : null;
            if (listM103138d == null) {
                listM103138d = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, listM103138d);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f */
    public static final LXPrice m103140f(@NotNull ActivityPriceDisplayFragment activityPriceDisplayFragment) {
        EgdsPriceLockup egdsPriceLockup;
        EgdsPriceLockup egdsPriceLockup2;
        EgdsPriceLockup egdsPriceLockup3;
        ActivityPriceDisplayFragment.Header header;
        EgdsTextWrapper egdsTextWrapper;
        EgdsStylizedText egdsStylizedText;
        EgdsPriceLockup egdsPriceLockup4;
        EgdsPriceLockup egdsPriceLockup5;
        EgdsPriceLockup egdsPriceLockup6;
        Intrinsics.checkNotNullParameter(activityPriceDisplayFragment, "<this>");
        ActivityPriceDisplayFragment.PriceLockup priceLockup = activityPriceDisplayFragment.getPriceLockup();
        List<String> listM88149h = null;
        String lockupPrice = (priceLockup == null || (egdsPriceLockup6 = priceLockup.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup6.getLockupPrice();
        ActivityPriceDisplayFragment.PriceLockup priceLockup2 = activityPriceDisplayFragment.getPriceLockup();
        List<String> listM88148g = (priceLockup2 == null || (egdsPriceLockup5 = priceLockup2.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup5.m88148g();
        ActivityPriceDisplayFragment.PriceLockup priceLockup3 = activityPriceDisplayFragment.getPriceLockup();
        String strikeThroughPrice = (priceLockup3 == null || (egdsPriceLockup4 = priceLockup3.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup4.getStrikeThroughPrice();
        List<ActivityPriceDisplayFragment.Header> listM237558b = activityPriceDisplayFragment.m237558b();
        String text = (listM237558b == null || (header = (ActivityPriceDisplayFragment.Header) CollectionsKt.firstOrNull(listM237558b)) == null || (egdsTextWrapper = header.getEgdsTextWrapper()) == null || (egdsStylizedText = egdsTextWrapper.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        ActivityPriceDisplayFragment.Disclaimer disclaimer = activityPriceDisplayFragment.getDisclaimer();
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject = disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null;
        ActivityPriceDisplayFragment.PriceLockup priceLockup4 = activityPriceDisplayFragment.getPriceLockup();
        String accessibilityPrice = (priceLockup4 == null || (egdsPriceLockup3 = priceLockup4.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup3.getAccessibilityPrice();
        ActivityPriceDisplayFragment.PriceLockup priceLockup5 = activityPriceDisplayFragment.getPriceLockup();
        String accessibilityStrikeThroughDialogTrigger = (priceLockup5 == null || (egdsPriceLockup2 = priceLockup5.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup2.getAccessibilityStrikeThroughDialogTrigger();
        ActivityPriceDisplayFragment.PriceLockup priceLockup6 = activityPriceDisplayFragment.getPriceLockup();
        if (priceLockup6 != null && (egdsPriceLockup = priceLockup6.getEgdsPriceLockup()) != null) {
            listM88149h = egdsPriceLockup.m88149h();
        }
        return new LXPrice(lockupPrice, listM88148g, strikeThroughPrice, text, activityDisclaimerDialogObject, accessibilityPrice, accessibilityStrikeThroughDialogTrigger, listM88149h);
    }

    @NotNull
    /* renamed from: g */
    public static final LXRating m103141g(@NotNull ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragment) {
        ActivityCardReviewsRatingContentFragment.Secondary secondary;
        EgdsTextWrapper egdsTextWrapper;
        EgdsStylizedText egdsStylizedText;
        EgdsTextWrapper egdsTextWrapper2;
        EgdsStylizedText egdsStylizedText2;
        Intrinsics.checkNotNullParameter(activityCardReviewsRatingContentFragment, "<this>");
        ActivityCardReviewsRatingContentFragment.Primary primary = activityCardReviewsRatingContentFragment.getPrimary();
        String text = (primary == null || (egdsTextWrapper2 = primary.getEgdsTextWrapper()) == null || (egdsStylizedText2 = egdsTextWrapper2.getEgdsStylizedText()) == null) ? null : egdsStylizedText2.getText();
        List<ActivityCardReviewsRatingContentFragment.Secondary> listM237578e = activityCardReviewsRatingContentFragment.m237578e();
        String text2 = (listM237578e == null || (secondary = (ActivityCardReviewsRatingContentFragment.Secondary) CollectionsKt.firstOrNull(listM237578e)) == null || (egdsTextWrapper = secondary.getEgdsTextWrapper()) == null || (egdsStylizedText = egdsTextWrapper.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        ActivityCardReviewsRatingContentFragment.Disclaimer disclaimer = activityCardReviewsRatingContentFragment.getDisclaimer();
        return new LXRating(text, text2, disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null);
    }

    @NotNull
    /* renamed from: h */
    public static final LXTimeDetail m103142h(@NotNull ActivityCardTextContentFragment activityCardTextContentFragment) {
        EgdsTextWrapper egdsTextWrapper;
        EgdsIconText egdsIconText;
        EgdsIconText.Icon icon;
        EgdsTextWrapper egdsTextWrapper2;
        EgdsIconText egdsIconText2;
        Intrinsics.checkNotNullParameter(activityCardTextContentFragment, "<this>");
        ActivityCardTextContentFragment.Item item = (ActivityCardTextContentFragment.Item) CollectionsKt.firstOrNull(activityCardTextContentFragment.m237647c());
        Icon icon2 = null;
        String strValueOf = String.valueOf((item == null || (egdsTextWrapper2 = item.getEgdsTextWrapper()) == null || (egdsIconText2 = egdsTextWrapper2.getEgdsIconText()) == null) ? null : egdsIconText2.getText());
        ActivityCardTextContentFragment.Item item2 = (ActivityCardTextContentFragment.Item) CollectionsKt.firstOrNull(activityCardTextContentFragment.m237647c());
        if (item2 != null && (egdsTextWrapper = item2.getEgdsTextWrapper()) != null && (egdsIconText = egdsTextWrapper.getEgdsIconText()) != null && (icon = egdsIconText.getIcon()) != null) {
            icon2 = icon.getIcon();
        }
        return new LXTimeDetail(strValueOf, icon2);
    }

    /* renamed from: i */
    public static final String m103143i(@NotNull ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
        ActivityDisclaimerDialogObject.DialogAction dialogAction;
        ActivityDisclaimerDialogObject.OnActivityLinkClickAction onActivityLinkClickAction;
        Intrinsics.checkNotNullParameter(activityDisclaimerDialogObject, "<this>");
        List<ActivityDisclaimerDialogObject.DialogAction> listM252054c = activityDisclaimerDialogObject.m252054c();
        if (listM252054c == null || (dialogAction = (ActivityDisclaimerDialogObject.DialogAction) CollectionsKt.firstOrNull(listM252054c)) == null || (onActivityLinkClickAction = dialogAction.getOnActivityLinkClickAction()) == null) {
            return null;
        }
        return onActivityLinkClickAction.getLinkTagUrl();
    }
}
