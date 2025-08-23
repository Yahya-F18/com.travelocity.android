package xy1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCard;
import p183dn.DestinationRecommendationCardImage;
import p183dn.DestinationRecommendationCardMedia;
import p183dn.DestinationRecommendationHeading;
import p183dn.DestinationUILinkAction;
import p183dn.WishlistToggle;
import p709wm.DestinationTravelGuideRecommendationQuery;

/* compiled from: DestinationTravelGuideRecommendationExtensions.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lwm/i$p;", "Lxy1/f0;", "h", "(Lwm/i$p;)Lxy1/f0;", "Lwm/i$h;", "", "g", "(Lwm/i$h;)Ljava/lang/String;", "Ldn/o4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwm/i$h;)Ldn/o4;", "Ldn/k2;", "e", "(Lwm/i$h;)Ldn/k2;", "b", "Ldn/j3;", PhoneLaunchActivity.TAG, "(Lwm/i$h;)Ldn/j3;", "Ldn/t2$b;", "d", "(Ldn/j3;)Ldn/t2$b;", "Ldn/n2$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwm/i$h;)Ldn/n2$e;", "Ldn/n2;", "Lxy1/i1;", "i", "(Ldn/n2;)Lxy1/i1;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xy1.g0 */
/* loaded from: classes18.dex */
public final class C84365g0 {
    @NotNull
    /* renamed from: a */
    public static final DestinationUILinkAction m265571a(@NotNull DestinationTravelGuideRecommendationQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getAction().getDestinationUILinkAction();
    }

    @NotNull
    /* renamed from: b */
    public static final DestinationRecommendationAnalytics m265572b(@NotNull DestinationTravelGuideRecommendationQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getAction().getDestinationUILinkAction().getAnalytics().getDestinationRecommendationAnalytics();
    }

    /* renamed from: c */
    public static final DestinationRecommendationCard.Badge m265573c(@NotNull DestinationTravelGuideRecommendationQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getBadge();
    }

    /* renamed from: d */
    public static final DestinationRecommendationCardImage.Image m265574d(@NotNull DestinationRecommendationCardMedia destinationRecommendationCardMedia) {
        List<DestinationRecommendationCardMedia.Image> listM66078a;
        DestinationRecommendationCardMedia.Image image;
        DestinationRecommendationCardImage destinationRecommendationCardImage;
        DestinationRecommendationCardImage.Image image2;
        Intrinsics.checkNotNullParameter(destinationRecommendationCardMedia, "<this>");
        DestinationRecommendationCardImage destinationRecommendationCardImage2 = destinationRecommendationCardMedia.getDestinationRecommendationCardImage();
        if (destinationRecommendationCardImage2 != null && (image2 = destinationRecommendationCardImage2.getImage()) != null) {
            return image2;
        }
        DestinationRecommendationCardMedia.OnDestinationRecommendationCardImages onDestinationRecommendationCardImages = destinationRecommendationCardMedia.getOnDestinationRecommendationCardImages();
        if (onDestinationRecommendationCardImages == null || (listM66078a = onDestinationRecommendationCardImages.m66078a()) == null || (image = (DestinationRecommendationCardMedia.Image) CollectionsKt.firstOrNull(listM66078a)) == null || (destinationRecommendationCardImage = image.getDestinationRecommendationCardImage()) == null) {
            return null;
        }
        return destinationRecommendationCardImage.getImage();
    }

    @NotNull
    /* renamed from: e */
    public static final DestinationRecommendationAnalytics m265575e(@NotNull DestinationTravelGuideRecommendationQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getAnalytics().getDestinationRecommendationAnalytics();
    }

    @NotNull
    /* renamed from: f */
    public static final DestinationRecommendationCardMedia m265576f(@NotNull DestinationTravelGuideRecommendationQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getMedia().getDestinationRecommendationCardMedia();
    }

    /* renamed from: g */
    public static final String m265577g(@NotNull DestinationTravelGuideRecommendationQuery.Card card) {
        DestinationRecommendationHeading destinationRecommendationHeading;
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCard.Heading heading = card.getDestinationRecommendationCard().getHeading();
        if (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) {
            return null;
        }
        return destinationRecommendationHeading.getTitle();
    }

    @NotNull
    /* renamed from: h */
    public static final DestinationTravelGuideRecommendationData m265578h(@NotNull DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation travelGuideRecommendation) {
        DestinationTravelGuideRecommendationQuery.OnUIPrimaryButton onUIPrimaryButton;
        DestinationTravelGuideRecommendationQuery.ButtonAction buttonAction;
        DestinationTravelGuideRecommendationQuery.OnUILinkAction onUILinkAction;
        DestinationTravelGuideRecommendationQuery.Analytics analytics;
        DestinationTravelGuideRecommendationQuery.OnUIPrimaryButton onUIPrimaryButton2;
        DestinationTravelGuideRecommendationQuery.OnUIPrimaryButton onUIPrimaryButton3;
        DestinationTravelGuideRecommendationQuery.ButtonAction buttonAction2;
        DestinationTravelGuideRecommendationQuery.OnUILinkAction onUILinkAction2;
        DestinationTravelGuideRecommendationQuery.OnUIPrimaryButton onUIPrimaryButton4;
        DestinationTravelGuideRecommendationQuery.ButtonAction buttonAction3;
        DestinationTravelGuideRecommendationQuery.OnUILinkAction onUILinkAction3;
        DestinationTravelGuideRecommendationQuery.ButtonLinkResource buttonLinkResource;
        DestinationTravelGuideRecommendationQuery.OnUIPrimaryButton onUIPrimaryButton5;
        EgdsStandardBadge egdsStandardBadge;
        DestinationTravelGuideRecommendationQuery.OnImage onImage;
        Intrinsics.checkNotNullParameter(travelGuideRecommendation, "<this>");
        String title = travelGuideRecommendation.getHeading().getDestinationRecommendationHeading().getTitle();
        List<DestinationTravelGuideRecommendationQuery.Card> listM252586e = travelGuideRecommendation.m252586e();
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = travelGuideRecommendation.getImpression().getDestinationRecommendationAnalytics();
        DestinationTravelGuideRecommendationQuery.BottomLink bottomLink = travelGuideRecommendation.getBottomLink();
        DestinationTravelGuideRecommendationQuery.BackgroundImage backgroundImage = travelGuideRecommendation.getBackgroundImage();
        ClientSideAnalytics clientSideAnalytics = null;
        String url = (backgroundImage == null || (onImage = backgroundImage.getOnImage()) == null) ? null : onImage.getUrl();
        DestinationTravelGuideRecommendationQuery.Badge badge = travelGuideRecommendation.getBadge();
        String text = (badge == null || (egdsStandardBadge = badge.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getText();
        DestinationTravelGuideRecommendationQuery.Button button = travelGuideRecommendation.getButton();
        String primary = (button == null || (onUIPrimaryButton5 = button.getOnUIPrimaryButton()) == null) ? null : onUIPrimaryButton5.getPrimary();
        DestinationTravelGuideRecommendationQuery.Button button2 = travelGuideRecommendation.getButton();
        String value = (button2 == null || (onUIPrimaryButton4 = button2.getOnUIPrimaryButton()) == null || (buttonAction3 = onUIPrimaryButton4.getButtonAction()) == null || (onUILinkAction3 = buttonAction3.getOnUILinkAction()) == null || (buttonLinkResource = onUILinkAction3.getButtonLinkResource()) == null) ? null : buttonLinkResource.getValue();
        DestinationTravelGuideRecommendationQuery.Button button3 = travelGuideRecommendation.getButton();
        uq4 target = (button3 == null || (onUIPrimaryButton3 = button3.getOnUIPrimaryButton()) == null || (buttonAction2 = onUIPrimaryButton3.getButtonAction()) == null || (onUILinkAction2 = buttonAction2.getOnUILinkAction()) == null) ? null : onUILinkAction2.getTarget();
        DestinationTravelGuideRecommendationQuery.Button button4 = travelGuideRecommendation.getButton();
        String accessibility = (button4 == null || (onUIPrimaryButton2 = button4.getOnUIPrimaryButton()) == null) ? null : onUIPrimaryButton2.getAccessibility();
        DestinationTravelGuideRecommendationQuery.Button button5 = travelGuideRecommendation.getButton();
        if (button5 != null && (onUIPrimaryButton = button5.getOnUIPrimaryButton()) != null && (buttonAction = onUIPrimaryButton.getButtonAction()) != null && (onUILinkAction = buttonAction.getOnUILinkAction()) != null && (analytics = onUILinkAction.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new DestinationTravelGuideRecommendationData(title, listM252586e, bottomLink, new DestinationTravelGuideRecommendationButton(primary, value, target, accessibility, clientSideAnalytics), text, url, destinationRecommendationAnalytics);
    }

    /* renamed from: i */
    public static final WishlistButton m265579i(@NotNull DestinationRecommendationCard destinationRecommendationCard) {
        WishlistToggle wishlistToggle;
        Intrinsics.checkNotNullParameter(destinationRecommendationCard, "<this>");
        DestinationRecommendationCard.WishlistButton wishlistButton = destinationRecommendationCard.getWishlistButton();
        if (wishlistButton == null || (wishlistToggle = wishlistButton.getWishlistToggle()) == null) {
            return null;
        }
        boolean isSaved = wishlistToggle.getIsSaved();
        WishlistToggle.ActiveIcon activeIcon = wishlistToggle.getActiveIcon();
        Icon icon = activeIcon != null ? activeIcon.getIcon() : null;
        WishlistToggle.InactiveIcon inactiveIcon = wishlistToggle.getInactiveIcon();
        Icon icon2 = inactiveIcon != null ? inactiveIcon.getIcon() : null;
        ClientSideAnalytics clientSideAnalytics = wishlistToggle.getImpression().getClientSideAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = wishlistToggle.getClickAnalytics().getClientSideAnalytics();
        String placeId = wishlistToggle.getPlaceId();
        if (placeId == null) {
            placeId = "";
        }
        return new WishlistButton(isSaved, icon, icon2, clientSideAnalytics, clientSideAnalytics2, placeId);
    }
}
