package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p410ll.EGDSToolbar;
import p410ll.TravelStoryButton;
import p410ll.TravelStoryFooterFragment;
import p410ll.TravelStoryVlogFragment;
import p410ll.UILinkActionFragmentTravelStory;
import p410ll.UiActionFragmentTravelStory;
import p410ll.UriFragment;
import p410ll.VideoFragment;
import vb3.EnumC77615i;

/* compiled from: TravelStoryExtesions.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lll/c4;", "Lv12/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lll/c4;)Lv12/o0;", "Lll/r4;", "Lv12/y0;", "d", "(Lll/r4;)Lv12/y0;", "", "Lvb3/i;", "b", "(Ljava/lang/String;)Lvb3/i;", "Lll/r4$j;", "Lll/r4$k;", IconElement.JSON_PROPERTY_ICON, "Lv12/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lll/r4$j;Lll/r4$k;)Lv12/i;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.f0 */
/* loaded from: classes19.dex */
public final class C77060f0 {
    /* renamed from: a */
    public static final TravelStoryBadgeData m241755a(VideoFragment.VideoTypeBadge videoTypeBadge, VideoFragment.VideoTypeIcon videoTypeIcon) {
        if (videoTypeBadge != null) {
            return new TravelStoryBadgeData(videoTypeIcon != null ? videoTypeIcon.getId() : null, videoTypeBadge.getTheme(), videoTypeBadge.getText());
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: b */
    public static final EnumC77615i m241756b(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -290659282:
                    if (str.equals("featured")) {
                        return EnumC77615i.f316547h;
                    }
                    break;
                case 3237038:
                    if (str.equals("info")) {
                        return EnumC77615i.f316546g;
                    }
                    break;
                case 93997959:
                    if (str.equals("brand")) {
                        return EnumC77615i.f316548i;
                    }
                    break;
                case 747805177:
                    if (str.equals("positive")) {
                        return EnumC77615i.f316550k;
                    }
                    break;
                case 1124446108:
                    if (str.equals("warning")) {
                        return EnumC77615i.f316549j;
                    }
                    break;
                case 1189352828:
                    if (str.equals("emphasis")) {
                        return EnumC77615i.f316545f;
                    }
                    break;
                case 1312628413:
                    if (str.equals("standard")) {
                        return EnumC77615i.f316544e;
                    }
                    break;
            }
        }
        return EnumC77615i.f316545f;
    }

    @NotNull
    /* renamed from: c */
    public static final TravelStoryFullScreenVideoData m241757c(@NotNull TravelStoryVlogFragment travelStoryVlogFragment) {
        TravelStoryButton.Icon icon;
        TravelStoryButton.UiAction uiAction;
        TravelStoryButton.Deeplink deeplink;
        TravelStoryButton.Resource resource;
        Uri uri;
        TravelStoryButton.Analytics analytics;
        TravelStoryFooterFragment.ActionButton actionButton;
        Intrinsics.checkNotNullParameter(travelStoryVlogFragment, "<this>");
        EGDSToolbar eGDSToolbar = travelStoryVlogFragment.getTravelStoryOverlayContentSection().getToolbar().getEGDSToolbar();
        List<TravelStoryFooterFragment.ActionButton> listM139627a = travelStoryVlogFragment.getTravelStoryOverlayContentSection().getTravelStoryFooter().getTravelStoryFooterFragment().m139627a();
        String id4 = null;
        TravelStoryButton travelStoryButton = (listM139627a == null || (actionButton = (TravelStoryFooterFragment.ActionButton) CollectionsKt.m123361v0(listM139627a)) == null) ? null : actionButton.getTravelStoryButton();
        EGDSToolbar.Analytics analytics2 = eGDSToolbar.getNavigation().getAnalytics();
        CloseIconData closeIconData = new CloseIconData(analytics2 != null ? analytics2.getClientSideAnalytics() : null);
        String primary = travelStoryButton != null ? travelStoryButton.getPrimary() : null;
        String accessibility = travelStoryButton != null ? travelStoryButton.getAccessibility() : null;
        ClientSideAnalytics clientSideAnalytics = (travelStoryButton == null || (analytics = travelStoryButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        String value = (travelStoryButton == null || (uiAction = travelStoryButton.getUiAction()) == null || (deeplink = uiAction.getDeeplink()) == null || (resource = deeplink.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        if (travelStoryButton != null && (icon = travelStoryButton.getIcon()) != null) {
            id4 = icon.getId();
        }
        return new TravelStoryFullScreenVideoData(closeIconData, new TravelStoryButtonData(primary, accessibility, clientSideAnalytics, value, id4), m241758d(travelStoryVlogFragment.getTravelStoryVideoContentSection().getVideoFragment()), travelStoryVlogFragment.getSwipeAnalytics().getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: d */
    public static final TravelStoryVideoData m241758d(@NotNull VideoFragment videoFragment) {
        VideoFragment.Avatar avatar;
        VideoFragment.Image image;
        Image image2;
        VideoFragment.Avatar avatar2;
        VideoFragment.Image image3;
        Image image4;
        UiActionFragmentTravelStory.Deeplink deeplink;
        UILinkActionFragmentTravelStory uILinkActionFragmentTravelStory;
        UILinkActionFragmentTravelStory.Resource resource;
        UriFragment uriFragment;
        Intrinsics.checkNotNullParameter(videoFragment, "<this>");
        VideoFragment.CarouselToFullPageLink carouselToFullPageLink = videoFragment.getCarouselToFullPageLink();
        UiActionFragmentTravelStory uiActionFragmentTravelStory = carouselToFullPageLink != null ? carouselToFullPageLink.getUiActionFragmentTravelStory() : null;
        String value = videoFragment.getVideo().getUrl().getValue();
        String description = videoFragment.getVideo().getDescription();
        VideoFragment.PlayPauseAnalytics playPauseAnalytics = videoFragment.getVideo().getPlayPauseAnalytics();
        ClientSideAnalytics clientSideAnalytics = playPauseAnalytics != null ? playPauseAnalytics.getClientSideAnalytics() : null;
        VideoFragment.Thumbnail thumbnail = videoFragment.getVideo().getThumbnail();
        String value2 = thumbnail != null ? thumbnail.getValue() : null;
        VideoFragment.ThumbnailClickAnalytics thumbnailClickAnalytics = videoFragment.getVideo().getThumbnailClickAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = thumbnailClickAnalytics != null ? thumbnailClickAnalytics.getClientSideAnalytics() : null;
        String value3 = (uiActionFragmentTravelStory == null || (deeplink = uiActionFragmentTravelStory.getDeeplink()) == null || (uILinkActionFragmentTravelStory = deeplink.getUILinkActionFragmentTravelStory()) == null || (resource = uILinkActionFragmentTravelStory.getResource()) == null || (uriFragment = resource.getUriFragment()) == null) ? null : uriFragment.getValue();
        String caption = videoFragment.getCaption();
        String place = videoFragment.getPlace();
        TravelStoryBadgeData travelStoryBadgeDataM241755a = m241755a(videoFragment.getVideoTypeBadge(), videoFragment.getVideoTypeIcon());
        VideoFragment.Creator creator = videoFragment.getCreator();
        String title = creator != null ? creator.getTitle() : null;
        VideoFragment.Creator creator2 = videoFragment.getCreator();
        String subtitle = creator2 != null ? creator2.getSubtitle() : null;
        if (subtitle == null) {
            subtitle = "";
        }
        VideoFragment.Creator creator3 = videoFragment.getCreator();
        String strM120543g = (creator3 == null || (avatar2 = creator3.getAvatar()) == null || (image3 = avatar2.getImage()) == null || (image4 = image3.getImage()) == null) ? null : image4.m120543g();
        VideoFragment.Creator creator4 = videoFragment.getCreator();
        String strM120541e = (creator4 == null || (avatar = creator4.getAvatar()) == null || (image = avatar.getImage()) == null || (image2 = image.getImage()) == null) ? null : image2.m120541e();
        return new TravelStoryVideoData(value, description, clientSideAnalytics, value2, clientSideAnalytics2, value3, new TravelStoryOverlayData(caption, place, travelStoryBadgeDataM241755a, new TravelStoryCreatorData(title, subtitle, strM120543g, strM120541e == null ? "" : strM120541e), videoFragment.getDisclaimer()));
    }
}
