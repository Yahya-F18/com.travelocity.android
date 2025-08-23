package ih1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsButton;
import ge.EgdsCarousel;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsMediaCarouselItem;
import ge.EgdsPlainText;
import ge.EgdsPriceLockup;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh1.DetailLinkData;
import jh1.DialogData;
import jh1.LXBadgeRating;
import jh1.LXCarouselCardData;
import jh1.LXPrice;
import jh1.LXTimeDetail;
import jh1.Travelers;
import jh1.TripAction;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kv2.C42206a;
import md0.DateInput;
import md0.EnumC46996bm;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityAnchoredMessageFragment;
import p707wk.ActivityCardBadgesFragment;
import p707wk.ActivityEGDSFullScreenDialog;
import p707wk.ActivityOpenXsellOffersModalAction;
import p707wk.ActivityTileFragment;
import p707wk.EGDSDialogToolbarFragment;
import p707wk.TripUpdateButtonsFragment;
import sk.ActivityCrossSellQuery;
import uk.ActivityPriceDisplayFragment;

/* compiled from: LXUDPCarouselDataMapperExtenstions.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011*\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001f\u001a\u00020\u001e*\u00020\u001d¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lge/i5$c;", "Lke/c2;", "b", "(Lge/i5$c;)Lke/c2;", "Lge/sa;", "Ljh1/n;", PhoneLaunchActivity.TAG, "(Lge/sa;)Ljh1/n;", "Lwk/q8;", "Ljh1/l;", "e", "(Lwk/q8;)Ljh1/l;", "Lwk/q8$o;", "Ljh1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwk/q8$o;)Ljh1/d;", "Lsk/a$f;", "", "Ljh1/e;", "d", "(Lsk/a$f;)Ljava/util/List;", "Lwk/y5;", "Ljh1/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwk/y5;)Ljh1/p;", "Lwk/y5$d;", "Ljh1/o;", "h", "(Ljava/util/List;)Ljava/util/List;", "Lwk/y5$c;", "Ljh1/c;", "g", "(Lwk/y5$c;)Ljh1/c;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ih1.d */
/* loaded from: classes18.dex */
public final class C34620d {
    @NotNull
    /* renamed from: a */
    public static final TripAction m103147a(@NotNull ActivityOpenXsellOffersModalAction activityOpenXsellOffersModalAction) {
        Intrinsics.checkNotNullParameter(activityOpenXsellOffersModalAction, "<this>");
        String activityId = activityOpenXsellOffersModalAction.getActivityId();
        DateInput dateInputM132930a = C42206a.m132930a(activityOpenXsellOffersModalAction.getDateRange().getActivityDateRangeFragment().getStartDate().getDate());
        ActivityOpenXsellOffersModalAction.OfferDetailsView offerDetailsView = activityOpenXsellOffersModalAction.getOfferDetailsView();
        return new TripAction(activityId, dateInputM132930a, offerDetailsView != null ? m103153g(offerDetailsView) : null, activityOpenXsellOffersModalAction.getClientSideAnalytics().getClientSideAnalytics(), m103154h(activityOpenXsellOffersModalAction.m252170e()));
    }

    @NotNull
    /* renamed from: b */
    public static final Image m103148b(@NotNull EgdsMediaCarouselItem.OnImage onImage) {
        ClientSideAnalytics clientSideAnalytics;
        EgdsMediaCarouselItem.ThumbnailClickAnalytics thumbnailClickAnalytics;
        String str;
        Intrinsics.checkNotNullParameter(onImage, "<this>");
        String url = onImage.getUrl();
        EnumC46996bm aspectRatio = onImage.getAspectRatio();
        String description = onImage.getDescription();
        EgdsMediaCarouselItem.ThumbnailClickAnalytics thumbnailClickAnalytics2 = onImage.getThumbnailClickAnalytics();
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics3 = null;
        if (thumbnailClickAnalytics2 != null && (clientSideAnalytics = thumbnailClickAnalytics2.getClientSideAnalytics()) != null && (thumbnailClickAnalytics = onImage.getThumbnailClickAnalytics()) != null && (str = thumbnailClickAnalytics.get__typename()) != null) {
            thumbnailClickAnalytics3 = new Image.ThumbnailClickAnalytics(str, clientSideAnalytics);
        }
        return new Image(aspectRatio, description, url, thumbnailClickAnalytics3);
    }

    @NotNull
    /* renamed from: c */
    public static final LXBadgeRating m103149c(@NotNull ActivityTileFragment.ReviewSummary reviewSummary) {
        EgdsStandardBadge egdsStandardBadge;
        Intrinsics.checkNotNullParameter(reviewSummary, "<this>");
        ActivityTileFragment.ReviewRatingBadge reviewRatingBadge = reviewSummary.getReviewRatingBadge();
        String accessibility = null;
        EgdsStandardBadge egdsStandardBadge2 = reviewRatingBadge != null ? reviewRatingBadge.getEgdsStandardBadge() : null;
        ActivityTileFragment.ReviewSuperlative reviewSuperlative = reviewSummary.getReviewSuperlative();
        EgdsStylizedText egdsStylizedText = reviewSuperlative != null ? reviewSuperlative.getEgdsStylizedText() : null;
        String reviewCountMessage = reviewSummary.getReviewCountMessage();
        ActivityTileFragment.ReviewRatingBadge reviewRatingBadge2 = reviewSummary.getReviewRatingBadge();
        if (reviewRatingBadge2 != null && (egdsStandardBadge = reviewRatingBadge2.getEgdsStandardBadge()) != null) {
            accessibility = egdsStandardBadge.getAccessibility();
        }
        return new LXBadgeRating(egdsStandardBadge2, egdsStylizedText, reviewCountMessage, null, null, accessibility, 24, null);
    }

    @NotNull
    /* renamed from: d */
    public static final List<LXCarouselCardData> m103150d(@NotNull ActivityCrossSellQuery.Group group) {
        String id4;
        ArrayList arrayList;
        ActivityTileFragment.TripUpdateButtonsAction tripUpdateButtonsAction;
        ActivityOpenXsellOffersModalAction activityOpenXsellOffersModalAction;
        ActivityTileFragment.Features features;
        ActivityTileFragment.PinnedTopBottom pinnedTopBottom;
        ActivityTileFragment.TileTop tileTop;
        ActivityTileFragment.Features features2;
        List<ActivityTileFragment.SelectedOfferDetail> listM251825d;
        TripUpdateButtonsFragment.UpdateTrip updateTrip;
        TripUpdateButtonsFragment.AddToTrip addToTrip;
        ActivityTileFragment.DetailsLink detailsLink;
        ActivityAnchoredMessageFragment activityAnchoredMessageFragment;
        ActivityTileFragment.ClientSideAnalytics clientSideAnalytics;
        ActivityTileFragment.ReviewSummary reviewSummary;
        ActivityCardBadgesFragment.Secondary secondary;
        EgdsBadge egdsBadge;
        ActivityCardBadgesFragment.Primary primary;
        EgdsBadge egdsBadge2;
        ActivityTileFragment.Primary primary2;
        EgdsHeading egdsHeading;
        ActivityTileFragment.ActivityDuration activityDuration;
        ActivityTileFragment.TripUpdateButtons tripUpdateButtons;
        List<EgdsCarousel.Item> listM88544b;
        EgdsCarousel.Item item;
        EgdsMediaCarouselItem egdsMediaCarouselItem;
        EgdsMediaCarouselItem.Media media;
        EgdsMediaCarouselItem.Media1 media2;
        ActivityTileFragment.ImageCarousel imageCarousel;
        ActivityTileFragment.CardBadges cardBadges;
        Intrinsics.checkNotNullParameter(group, "<this>");
        List<ActivityCrossSellQuery.ActivityTile> listM215342a = group.m215342a();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listM215342a.iterator();
        while (it.hasNext()) {
            ActivityTileFragment activityTileFragment = ((ActivityCrossSellQuery.ActivityTile) it.next()).getActivityTileFragment();
            TripAction tripActionM103147a = null;
            ActivityCardBadgesFragment activityCardBadgesFragment = (activityTileFragment == null || (cardBadges = activityTileFragment.getCardBadges()) == null) ? null : cardBadges.getActivityCardBadgesFragment();
            EgdsCarousel egdsCarousel = (activityTileFragment == null || (imageCarousel = activityTileFragment.getImageCarousel()) == null) ? null : imageCarousel.getEgdsCarousel();
            EgdsMediaCarouselItem.OnImage onImage = (egdsCarousel == null || (listM88544b = egdsCarousel.m88544b()) == null || (item = (EgdsCarousel.Item) CollectionsKt.firstOrNull(listM88544b)) == null || (egdsMediaCarouselItem = item.getEgdsMediaCarouselItem()) == null || (media = egdsMediaCarouselItem.getMedia()) == null || (media2 = media.getMedia()) == null) ? null : media2.getOnImage();
            TripUpdateButtonsFragment tripUpdateButtonsFragment = (activityTileFragment == null || (tripUpdateButtons = activityTileFragment.getTripUpdateButtons()) == null) ? null : tripUpdateButtons.getTripUpdateButtonsFragment();
            EgdsTextWrapper egdsTextWrapper = (activityTileFragment == null || (activityDuration = activityTileFragment.getActivityDuration()) == null) ? null : activityDuration.getEgdsTextWrapper();
            if (activityTileFragment == null || (id4 = activityTileFragment.getId()) == null) {
                id4 = "";
            }
            String str = id4;
            String text = (activityTileFragment == null || (primary2 = activityTileFragment.getPrimary()) == null || (egdsHeading = primary2.getEgdsHeading()) == null) ? null : egdsHeading.getText();
            EgdsStandardBadge egdsStandardBadge = (activityCardBadgesFragment == null || (primary = activityCardBadgesFragment.getPrimary()) == null || (egdsBadge2 = primary.getEgdsBadge()) == null) ? null : egdsBadge2.getEgdsStandardBadge();
            EgdsStandardBadge egdsStandardBadge2 = (activityCardBadgesFragment == null || (secondary = activityCardBadgesFragment.getSecondary()) == null || (egdsBadge = secondary.getEgdsBadge()) == null) ? null : egdsBadge.getEgdsStandardBadge();
            LXTimeDetail lXTimeDetailM103152f = egdsTextWrapper != null ? m103152f(egdsTextWrapper) : null;
            LXPrice lXPriceM103151e = activityTileFragment != null ? m103151e(activityTileFragment) : null;
            LXBadgeRating lXBadgeRatingM103149c = (activityTileFragment == null || (reviewSummary = activityTileFragment.getReviewSummary()) == null) ? null : m103149c(reviewSummary);
            Image imageM103148b = onImage != null ? m103148b(onImage) : null;
            ClientSideAnalytics clientSideAnalytics2 = (activityTileFragment == null || (clientSideAnalytics = activityTileFragment.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getClientSideAnalytics();
            DetailLinkData detailLinkDataM103157c = (activityTileFragment == null || (detailsLink = activityTileFragment.getDetailsLink()) == null || (activityAnchoredMessageFragment = detailsLink.getActivityAnchoredMessageFragment()) == null) ? null : C34621e.m103157c(activityAnchoredMessageFragment);
            EgdsButton egdsButton = (tripUpdateButtonsFragment == null || (addToTrip = tripUpdateButtonsFragment.getAddToTrip()) == null) ? null : addToTrip.getEgdsButton();
            EgdsButton egdsButton2 = (tripUpdateButtonsFragment == null || (updateTrip = tripUpdateButtonsFragment.getUpdateTrip()) == null) ? null : updateTrip.getEgdsButton();
            if (activityTileFragment == null || (features2 = activityTileFragment.getFeatures()) == null || (listM251825d = features2.m251825d()) == null) {
                arrayList = null;
            } else {
                List<ActivityTileFragment.SelectedOfferDetail> list = listM251825d;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((ActivityTileFragment.SelectedOfferDetail) it4.next()).getEgdsIconText());
                }
                arrayList = arrayList3;
            }
            Icon icon = (activityTileFragment == null || (features = activityTileFragment.getFeatures()) == null || (pinnedTopBottom = features.getPinnedTopBottom()) == null || (tileTop = pinnedTopBottom.getTileTop()) == null) ? null : tileTop.getIcon();
            if (activityTileFragment != null && (tripUpdateButtonsAction = activityTileFragment.getTripUpdateButtonsAction()) != null && (activityOpenXsellOffersModalAction = tripUpdateButtonsAction.getActivityOpenXsellOffersModalAction()) != null) {
                tripActionM103147a = m103147a(activityOpenXsellOffersModalAction);
            }
            C41068k.m123544E(arrayList2, C41062e.m123518e(new LXCarouselCardData(text, imageM103148b, egdsStandardBadge, egdsStandardBadge2, null, lXTimeDetailM103152f, lXPriceM103151e, null, clientSideAnalytics2, null, str, icon, detailLinkDataM103157c, egdsButton, egdsButton2, tripActionM103147a, arrayList, lXBadgeRatingM103149c, 16, null)));
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: e */
    public static final LXPrice m103151e(@NotNull ActivityTileFragment activityTileFragment) {
        EgdsTextWrapper egdsTextWrapper;
        Intrinsics.checkNotNullParameter(activityTileFragment, "<this>");
        ActivityPriceDisplayFragment.PriceLockup priceLockup = activityTileFragment.getLeadTicketPrice().getActivityPriceDisplayFragment().getPriceLockup();
        EgdsPriceLockup egdsPriceLockup = priceLockup != null ? priceLockup.getEgdsPriceLockup() : null;
        ActivityTileFragment.FreeCancellationFeature freeCancellationFeature = activityTileFragment.getFeatures().getFreeCancellationFeature();
        EgdsStylizedText egdsStylizedText = (freeCancellationFeature == null || (egdsTextWrapper = freeCancellationFeature.getEgdsTextWrapper()) == null) ? null : egdsTextWrapper.getEgdsStylizedText();
        String lockupPrice = egdsPriceLockup != null ? egdsPriceLockup.getLockupPrice() : null;
        List<String> listM88148g = egdsPriceLockup != null ? egdsPriceLockup.m88148g() : null;
        List<String> listM88149h = egdsPriceLockup != null ? egdsPriceLockup.m88149h() : null;
        String strikeThroughPrice = egdsPriceLockup != null ? egdsPriceLockup.getStrikeThroughPrice() : null;
        String accessibilityStrikeThroughDialogTrigger = egdsPriceLockup != null ? egdsPriceLockup.getAccessibilityStrikeThroughDialogTrigger() : null;
        String accessibilityPrice = egdsPriceLockup != null ? egdsPriceLockup.getAccessibilityPrice() : null;
        String text = egdsStylizedText != null ? egdsStylizedText.getText() : null;
        ActivityPriceDisplayFragment.Disclaimer disclaimer = activityTileFragment.getLeadTicketPrice().getActivityPriceDisplayFragment().getDisclaimer();
        return new LXPrice(lockupPrice, listM88148g, strikeThroughPrice, text, disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null, accessibilityPrice, accessibilityStrikeThroughDialogTrigger, listM88149h);
    }

    @NotNull
    /* renamed from: f */
    public static final LXTimeDetail m103152f(@NotNull EgdsTextWrapper egdsTextWrapper) {
        EgdsIconText.Icon icon;
        Intrinsics.checkNotNullParameter(egdsTextWrapper, "<this>");
        EgdsIconText egdsIconText = egdsTextWrapper.getEgdsIconText();
        Icon icon2 = null;
        String text = egdsIconText != null ? egdsIconText.getText() : null;
        EgdsIconText egdsIconText2 = egdsTextWrapper.getEgdsIconText();
        if (egdsIconText2 != null && (icon = egdsIconText2.getIcon()) != null) {
            icon2 = icon.getIcon();
        }
        return new LXTimeDetail(text, icon2);
    }

    @NotNull
    /* renamed from: g */
    public static final DialogData m103153g(@NotNull ActivityOpenXsellOffersModalAction.OfferDetailsView offerDetailsView) {
        ActivityEGDSFullScreenDialog.CloseAnalytics closeAnalytics;
        ActivityEGDSFullScreenDialog.Toolbar toolbar;
        EGDSDialogToolbarFragment eGDSDialogToolbarFragment;
        ActivityEGDSFullScreenDialog.Toolbar toolbar2;
        EGDSDialogToolbarFragment eGDSDialogToolbarFragment2;
        EGDSDialogToolbarFragment.SubTitle subTitle;
        EgdsPlainText egdsPlainText;
        ActivityEGDSFullScreenDialog.Toolbar toolbar3;
        EGDSDialogToolbarFragment eGDSDialogToolbarFragment3;
        Intrinsics.checkNotNullParameter(offerDetailsView, "<this>");
        ActivityEGDSFullScreenDialog activityEGDSFullScreenDialog = offerDetailsView.getActivityEGDSFullScreenDialog();
        ClientSideAnalytics clientSideAnalytics = null;
        String title = (activityEGDSFullScreenDialog == null || (toolbar3 = activityEGDSFullScreenDialog.getToolbar()) == null || (eGDSDialogToolbarFragment3 = toolbar3.getEGDSDialogToolbarFragment()) == null) ? null : eGDSDialogToolbarFragment3.getTitle();
        ActivityEGDSFullScreenDialog activityEGDSFullScreenDialog2 = offerDetailsView.getActivityEGDSFullScreenDialog();
        String text = (activityEGDSFullScreenDialog2 == null || (toolbar2 = activityEGDSFullScreenDialog2.getToolbar()) == null || (eGDSDialogToolbarFragment2 = toolbar2.getEGDSDialogToolbarFragment()) == null || (subTitle = eGDSDialogToolbarFragment2.getSubTitle()) == null || (egdsPlainText = subTitle.getEgdsPlainText()) == null) ? null : egdsPlainText.getText();
        ActivityEGDSFullScreenDialog activityEGDSFullScreenDialog3 = offerDetailsView.getActivityEGDSFullScreenDialog();
        String closeText = (activityEGDSFullScreenDialog3 == null || (toolbar = activityEGDSFullScreenDialog3.getToolbar()) == null || (eGDSDialogToolbarFragment = toolbar.getEGDSDialogToolbarFragment()) == null) ? null : eGDSDialogToolbarFragment.getCloseText();
        ActivityEGDSFullScreenDialog activityEGDSFullScreenDialog4 = offerDetailsView.getActivityEGDSFullScreenDialog();
        if (activityEGDSFullScreenDialog4 != null && (closeAnalytics = activityEGDSFullScreenDialog4.getCloseAnalytics()) != null) {
            clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
        }
        return new DialogData(title, text, closeText, clientSideAnalytics, null, 16, null);
    }

    @NotNull
    /* renamed from: h */
    public static final List<Travelers> m103154h(List<ActivityOpenXsellOffersModalAction.Traveler> list) {
        if (list == null) {
            return C41063f.m123527n();
        }
        List<ActivityOpenXsellOffersModalAction.Traveler> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityOpenXsellOffersModalAction.Traveler traveler : list2) {
            arrayList.add(new Travelers(traveler.getAge(), traveler.getCount()));
        }
        return arrayList;
    }
}
