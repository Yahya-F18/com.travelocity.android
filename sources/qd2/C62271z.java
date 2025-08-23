package qd2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ed2.C24594b;
import ed2.LodgingBadgeData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import ke.Image;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mt0;
import ns2.TravelAdsVideoContainer;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardMediaSection;
import p497oy.LodgingGalleryCarousel;
import p497oy.LodgingMediaItem;
import p497oy.TravelAdVideo;
import p497oy.TravelAdVideoButton;
import p497oy.TravelAdVideoContainer;
import s30.TripsSaveItem;
import ve2.SaveItemData;
import z20.AdTransparencyTrigger;
import z20.SponsoredContentAdBadge;

/* compiled from: LodgingGalleryData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\u00020\b*\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\r*\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqd2/a;", "Lke/m4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lqd2/a;)Lke/m4$a;", "Loy/c1$c0;", "", "", "cachedShortlist", "Lqd2/a0;", "d", "(Loy/c1$c0;Ljava/util/Set;)Lqd2/a0;", "Loy/x4;", "lodgingCardMediaSection", "Led2/a;", "badgeData", "Lz20/d;", "button", "Lns2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loy/x4;Led2/a;Lz20/d;)Lns2/c;", "b", "(Loy/x4;)Led2/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qd2.z */
/* loaded from: classes19.dex */
public final class C62271z {
    /* renamed from: a */
    public static final TravelAdsVideoContainer m194009a(@NotNull LodgingCardMediaSection lodgingCardMediaSection, LodgingBadgeData lodgingBadgeData, AdTransparencyTrigger adTransparencyTrigger) {
        TravelAdVideoContainer travelAdVideoContainer;
        TravelAdVideoContainer.CallToAction callToAction;
        TravelAdVideoButton travelAdVideoButton;
        SponsoredContentAdBadge sponsoredContentAdBadge;
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics2;
        Intrinsics.checkNotNullParameter(lodgingCardMediaSection, "lodgingCardMediaSection");
        LodgingCardMediaSection.ExperimentalVideo experimentalVideo = lodgingCardMediaSection.getExperimentalVideo();
        if (experimentalVideo == null || (callToAction = (travelAdVideoContainer = experimentalVideo.getTravelAdVideoContainer()).getCallToAction()) == null || (travelAdVideoButton = callToAction.getTravelAdVideoButton()) == null) {
            return null;
        }
        String accessibility = travelAdVideoButton.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        TravelAdVideoButton.Analytics analytics = travelAdVideoButton.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = (analytics == null || (clientSideIncludeURLsAnalytics2 = analytics.getClientSideIncludeURLsAnalytics()) == null) ? null : clientSideIncludeURLsAnalytics2.getClientSideAnalytics();
        TravelAdVideoButton.Analytics analytics2 = travelAdVideoButton.getAnalytics();
        List<String> listM120889b = (analytics2 == null || (clientSideIncludeURLsAnalytics = analytics2.getClientSideIncludeURLsAnalytics()) == null) ? null : clientSideIncludeURLsAnalytics.m120889b();
        if (listM120889b == null) {
            listM120889b = C41063f.m123527n();
        }
        Boolean boolValueOf = Boolean.valueOf(travelAdVideoButton.getDisabled());
        TravelAdVideoButton.Icon icon = travelAdVideoButton.getIcon();
        Icon icon2 = icon != null ? icon.getIcon() : null;
        String primary = travelAdVideoButton.getPrimary();
        ns2.TravelAdVideoButton travelAdVideoButton2 = new ns2.TravelAdVideoButton(accessibility, clientSideAnalytics, listM120889b, boolValueOf, icon2, primary == null ? "" : primary);
        if (lodgingBadgeData != null) {
            String accessibility2 = lodgingBadgeData.getAccessibility();
            if (accessibility2 == null) {
                accessibility2 = "";
            }
            String text = lodgingBadgeData.getText();
            if (text == null) {
                text = "";
            }
            sponsoredContentAdBadge = new SponsoredContentAdBadge(text, lodgingBadgeData.getTheme(), accessibility2);
        } else {
            sponsoredContentAdBadge = null;
        }
        TravelAdVideo travelAdVideo = travelAdVideoContainer.getVideo().getTravelAdVideo();
        String actionId = travelAdVideo.getActionId();
        return new TravelAdsVideoContainer(travelAdVideoButton2, new ns2.TravelAdVideo(actionId == null ? "" : actionId, travelAdVideo.getDescription(), travelAdVideo.getUrl().getValue(), travelAdVideo.getThumbnail().getValue(), sponsoredContentAdBadge, adTransparencyTrigger));
    }

    /* renamed from: b */
    public static final LodgingBadgeData m194010b(@NotNull LodgingCardMediaSection lodgingCardMediaSection) {
        LodgingCardMediaSection.SecondaryBadge secondaryBadge;
        LodgingCardMediaSection.PrimaryBadge primaryBadge;
        LodgingBadgeData lodgingBadgeDataM72665c;
        Intrinsics.checkNotNullParameter(lodgingCardMediaSection, "<this>");
        LodgingCardMediaSection.Badges badges = lodgingCardMediaSection.getBadges();
        if (badges != null && (primaryBadge = badges.getPrimaryBadge()) != null && (lodgingBadgeDataM72665c = C24594b.m72665c(primaryBadge)) != null) {
            return lodgingBadgeDataM72665c;
        }
        LodgingCardMediaSection.Badges badges2 = lodgingCardMediaSection.getBadges();
        if (badges2 == null || (secondaryBadge = badges2.getSecondaryBadge()) == null) {
            return null;
        }
        return C24594b.m72666d(secondaryBadge);
    }

    /* renamed from: c */
    public static final UisPrimeClientSideAnalytics.UisPrimeMessage m194011c(@NotNull GalleryData galleryData) {
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        Intrinsics.checkNotNullParameter(galleryData, "<this>");
        UisPrimeClientSideAnalytics intersectionAnalytics = galleryData.getIntersectionAnalytics();
        Object obj = null;
        if (intersectionAnalytics == null || (listM120756c = intersectionAnalytics.m120756c()) == null) {
            return null;
        }
        Iterator<T> it = listM120756c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e("searchMetaGlobal", ((UisPrimeClientSideAnalytics.UisPrimeMessage) next).getSchemaName())) {
                obj = next;
                break;
            }
        }
        return (UisPrimeClientSideAnalytics.UisPrimeMessage) obj;
    }

    @NotNull
    /* renamed from: d */
    public static final MediaSectionData m194012d(@NotNull LodgingCard.MediaSection mediaSection, @NotNull Set<String> cachedShortlist) {
        LodgingMediaItem lodgingMediaItem;
        String str;
        Image image;
        LodgingMediaItem.ThumbnailClickAnalytics thumbnailClickAnalytics;
        Image image2;
        String strM120543g;
        TripsSaveItem tripsSaveItem;
        LodgingCardMediaSection.PrimaryButton primaryButton;
        Intrinsics.checkNotNullParameter(mediaSection, "<this>");
        Intrinsics.checkNotNullParameter(cachedShortlist, "cachedShortlist");
        LodgingBadgeData lodgingBadgeDataM194010b = m194010b(mediaSection.getLodgingCardMediaSection());
        LodgingCardMediaSection.Buttons buttons = mediaSection.getLodgingCardMediaSection().getButtons();
        AdTransparencyTrigger adTransparencyTrigger = (buttons == null || (primaryButton = buttons.getPrimaryButton()) == null) ? null : primaryButton.getAdTransparencyTrigger();
        LodgingCardMediaSection.SaveItem saveItem = mediaSection.getLodgingCardMediaSection().getSaveItem();
        SaveItemData saveItemDataM243806a = saveItem != null ? SaveItemData.INSTANCE.m243806a(saveItem, cachedShortlist) : null;
        LodgingCardMediaSection.SaveTripItem saveTripItem = mediaSection.getLodgingCardMediaSection().getSaveTripItem();
        TripsSaveItemVM tripsSaveItemVMM116910n = (saveTripItem == null || (tripsSaveItem = saveTripItem.getTripsSaveItem()) == null) ? null : C39129y1.m116910n(tripsSaveItem, mt0.f195970l);
        TravelAdsVideoContainer travelAdsVideoContainerM194009a = m194009a(mediaSection.getLodgingCardMediaSection(), lodgingBadgeDataM194010b, adTransparencyTrigger);
        LodgingCardMediaSection.Gallery gallery = mediaSection.getLodgingCardMediaSection().getGallery();
        if (gallery == null) {
            return new MediaSectionData(new GalleryData(null, null, null, null, null, null, null, null, null, null, null, 1919, null), null, null, null, null, null);
        }
        LodgingGalleryCarousel lodgingGalleryCarousel = gallery.getLodgingGalleryCarousel();
        LodgingGalleryCarousel.IntersectionAnalytics intersectionAnalytics = lodgingGalleryCarousel.getIntersectionAnalytics();
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = intersectionAnalytics != null ? intersectionAnalytics.getUisPrimeClientSideAnalytics() : null;
        String accessibilityHeadingText = lodgingGalleryCarousel.getAccessibilityHeadingText();
        String nextButtonText = lodgingGalleryCarousel.getNextButtonText();
        String previousButtonText = lodgingGalleryCarousel.getPreviousButtonText();
        List<LodgingGalleryCarousel.Medium> listM184238f = lodgingGalleryCarousel.m184238f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM184238f, 10));
        for (LodgingGalleryCarousel.Medium medium : listM184238f) {
            LodgingMediaItem.OnImage onImage = medium.getLodgingMediaItem().getMedia().getOnImage();
            String id4 = medium.getId();
            String trackingId = medium.getTrackingId();
            if (onImage == null || (image2 = onImage.getImage()) == null || (strM120543g = image2.m120543g()) == null) {
                str = null;
            } else {
                if (strM120543g.length() == 0) {
                    strM120543g = null;
                }
                str = strM120543g;
            }
            ClientSideAnalytics clientSideAnalytics = (onImage == null || (thumbnailClickAnalytics = onImage.getThumbnailClickAnalytics()) == null) ? null : thumbnailClickAnalytics.getClientSideAnalytics();
            String strM120541e = (onImage == null || (image = onImage.getImage()) == null) ? null : image.m120541e();
            if (strM120541e == null) {
                strM120541e = "";
            }
            arrayList.add(new ImageMediaItem(strM120541e, str, id4, trackingId, clientSideAnalytics));
        }
        LodgingGalleryCarousel.Medium medium2 = (LodgingGalleryCarousel.Medium) CollectionsKt.firstOrNull(lodgingGalleryCarousel.m184238f());
        String mediaFit = (medium2 == null || (lodgingMediaItem = medium2.getLodgingMediaItem()) == null) ? null : lodgingMediaItem.getMediaFit();
        LodgingGalleryCarousel.ImageClickAnalytics imageClickAnalytics = lodgingGalleryCarousel.getImageClickAnalytics();
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics2 = imageClickAnalytics != null ? imageClickAnalytics.getUisPrimeClientSideAnalytics() : null;
        LodgingGalleryCarousel.NavClickAnalytics navClickAnalytics = lodgingGalleryCarousel.getNavClickAnalytics();
        return new MediaSectionData(new GalleryData(accessibilityHeadingText, nextButtonText, previousButtonText, arrayList, mediaFit, travelAdsVideoContainerM194009a, uisPrimeClientSideAnalytics, navClickAnalytics != null ? navClickAnalytics.getClientSideAnalytics() : null, uisPrimeClientSideAnalytics2, lodgingGalleryCarousel.m184234b(), lodgingGalleryCarousel.m184235c()), lodgingBadgeDataM194010b, saveItemDataM243806a, tripsSaveItemVMM116910n, adTransparencyTrigger, travelAdsVideoContainerM194009a);
    }
}
