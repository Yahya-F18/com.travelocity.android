package com.expedia.analytics.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomain;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\u0018\u0000 (2\u00020\u0001:\u0001(B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\"\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007J\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007J\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\u0005J\u0006\u0010&\u001a\u00020\u0005J\u0016\u0010'\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007¨\u0006)"}, m122960d2 = {"Lcom/expedia/analytics/tracking/GrowthTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackScreenshotShareStartedClicked", "", "pageName", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackScreenshotShareClicked", "trackNotNowClicked", "trackGrowthScreenShotShareSuccess", "packageName", "trackGrowthShareClicked", "trackGrowthShareSuccess", "lob", "trackGrowthShareInviteToTripClicked", "trackGrowthShareInviteGroupChatSuccess", "trackInviteToYourTripError", "trackTIDScreenshotBannerImpression", "trackConfirmationScreenshotBannerImpression", "trackTIDScreenshotShareBannerClick", "trackConfirmationScreenshotShareBannerClick", "trackTIDScreenshotShareBannerClose", "trackConfirmationScreenshotShareBannerClose", "trackHotelPDPScreenshotBannerImpressionTopOrBottom", "topOrBottomBanner", "trackHotelPDPScreenshotShareBannerClick", "trackHotelPDPScreenshotShareBannerClose", "trackPackagePDPScreenshotBannerImpressionTopOrBottom", "trackPackagePDPScreenshotShareBannerClick", "trackPackagePDPScreenshotShareBannerClose", "trackHotelPDPGrowthShareSuccess", "shareTarget", "trackPackagePDPGrowthShareSuccess", "trackScreenShotSharingTO", "trackScreenshotTOShareBannerImpression", "trackScreenshotTOShareBannerClick", "trackScreenshotTOShareBannerClose", "trackTIDShareButtonClick", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GrowthTracking extends OmnitureTracking {

    @NotNull
    private static final String CLOSE_SHARE_BANNER = "Close Share Banner";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String SHARE_BANNER_IMPRESSION = "Share Banner Impression";

    @NotNull
    private static final String clickLink = "In app sharing click";

    @NotNull
    private static final String successLink = "In app sharing share success";

    /* compiled from: GrowthTracking.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/analytics/tracking/GrowthTracking$Companion;", "", "<init>", "()V", "clickLink", "", "successLink", "SHARE_BANNER_IMPRESSION", "CLOSE_SHARE_BANNER", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void trackGrowthShareSuccess$default(GrowthTracking growthTracking, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = null;
        }
        growthTracking.trackGrowthShareSuccess(str, str2, str3);
    }

    public final void trackConfirmationScreenshotBannerImpression(@NotNull String lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + lob + ".Checkout.Confirmation.ScreenshotBanner.Share.Viewed"), SHARE_BANNER_IMPRESSION, null, false, null, 14, null);
    }

    public final void trackConfirmationScreenshotShareBannerClick(@NotNull String lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + lob + ".Checkout.Confirmation.ScreenshotBanner.Share.Clicked"), clickLink, null, false, null, 14, null);
    }

    public final void trackConfirmationScreenshotShareBannerClose(@NotNull String lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + lob + ".Checkout.Confirmation.ScreenshotBanner.Close"), CLOSE_SHARE_BANNER, null, false, null, 14, null);
    }

    public final void trackGrowthScreenShotShareSuccess(@NotNull String pageName, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String str = "App." + pageName + ".ScreenShot.Share." + packageName;
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(str);
        appAnalyticsCreateTrackLinkEvent.setEvar(2, pageName);
        appAnalyticsCreateTrackLinkEvent.appendEvents("event48");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, str, null, false, null, 14, null);
    }

    public final void trackGrowthShareClicked(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + pageName + ".Share.Clicked"), clickLink, null, false, null, 14, null);
    }

    public final void trackGrowthShareInviteGroupChatSuccess() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TO.Travelers.Share.GroupChat.Success"), successLink, null, false, null, 14, null);
    }

    public final void trackGrowthShareInviteToTripClicked(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + pageName + ".Share.Clicked"), clickLink, null, false, null, 14, null);
    }

    public final void trackGrowthShareSuccess(@NotNull String pageName, @NotNull String packageName, String lob) {
        String str;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Object obj = lob;
        if (Intrinsics.m123810e(pageName, Constants.PAGE_NAME_ITIN_CONFIRMATION)) {
            if (lob == null) {
                obj = SDUILineOfBusinessDomain.UNCLASSIFIED;
            }
            str = "App." + obj + ".Checkout.Confirmation.Screenshot.Share." + packageName + ".Success";
        } else {
            str = "App." + pageName + ".Share." + packageName + ".Success";
        }
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(str), successLink, null, false, null, 14, null);
    }

    public final void trackHotelPDPGrowthShareSuccess(@NotNull String shareTarget) {
        Intrinsics.checkNotNullParameter(shareTarget, "shareTarget");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Hotel.Infosite.Screenshot.Banner.Share." + shareTarget + ".Success"), successLink, null, false, null, 14, null);
    }

    public final void trackHotelPDPScreenshotBannerImpressionTopOrBottom(@NotNull String topOrBottomBanner) {
        Intrinsics.checkNotNullParameter(topOrBottomBanner, "topOrBottomBanner");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Hotel.Infosite.Screenshot." + topOrBottomBanner + ".Share.Viewed"), SHARE_BANNER_IMPRESSION, null, false, null, 14, null);
    }

    public final void trackHotelPDPScreenshotShareBannerClick(@NotNull String topOrBottomBanner) {
        Intrinsics.checkNotNullParameter(topOrBottomBanner, "topOrBottomBanner");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Hotel.Infosite.Screenshot." + topOrBottomBanner + ".Share.Clicked"), clickLink, null, false, null, 14, null);
    }

    public final void trackHotelPDPScreenshotShareBannerClose(@NotNull String topOrBottomBanner) {
        Intrinsics.checkNotNullParameter(topOrBottomBanner, "topOrBottomBanner");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Hotel.Infosite.Screenshot." + topOrBottomBanner + ".Close"), CLOSE_SHARE_BANNER, null, false, null, 14, null);
    }

    public final void trackInviteToYourTripError() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Tripboard.Error.Viewed"), clickLink, null, false, null, 14, null);
    }

    public final void trackNotNowClicked(@NotNull String pageName, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + pageName + ".Screenshot.Share.NotNow"), linkName, null, false, null, 14, null);
    }

    public final void trackPackagePDPGrowthShareSuccess(@NotNull String shareTarget) {
        Intrinsics.checkNotNullParameter(shareTarget, "shareTarget");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Package.FH.Hotel.Infosite.Screenshot.Banner.Share." + shareTarget + ".Success"), successLink, null, false, null, 14, null);
    }

    public final void trackPackagePDPScreenshotBannerImpressionTopOrBottom(@NotNull String topOrBottomBanner) {
        Intrinsics.checkNotNullParameter(topOrBottomBanner, "topOrBottomBanner");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Package.FH.Hotel.Infosite.Screenshot." + topOrBottomBanner + ".Share.Viewed"), SHARE_BANNER_IMPRESSION, null, false, null, 14, null);
    }

    public final void trackPackagePDPScreenshotShareBannerClick(@NotNull String topOrBottomBanner) {
        Intrinsics.checkNotNullParameter(topOrBottomBanner, "topOrBottomBanner");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Package.FH.Hotel.Infosite.Screenshot." + topOrBottomBanner + ".Share.Clicked"), clickLink, null, false, null, 14, null);
    }

    public final void trackPackagePDPScreenshotShareBannerClose(@NotNull String topOrBottomBanner) {
        Intrinsics.checkNotNullParameter(topOrBottomBanner, "topOrBottomBanner");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Package.FH.Hotel.Infosite.Screenshot." + topOrBottomBanner + ".Close"), CLOSE_SHARE_BANNER, null, false, null, 14, null);
    }

    public final void trackScreenShotSharingTO(@NotNull String shareTarget) {
        Intrinsics.checkNotNullParameter(shareTarget, "shareTarget");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TO.Screenshot.Share." + shareTarget + ".Success"), successLink, null, false, null, 14, null);
    }

    public final void trackScreenshotShareClicked(@NotNull String pageName, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + pageName + ".Screenshot.Share.Start"), linkName, null, false, null, 14, null);
    }

    public final void trackScreenshotShareStartedClicked(@NotNull String pageName, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + pageName + ".Screenshot"), linkName, null, false, null, 14, null);
    }

    public final void trackScreenshotTOShareBannerClick() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TO.ScreenshotBanner.Share.Clicked"), clickLink, null, false, null, 14, null);
    }

    public final void trackScreenshotTOShareBannerClose() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TO.ScreenshotBanner.Close"), CLOSE_SHARE_BANNER, null, false, null, 14, null);
    }

    public final void trackScreenshotTOShareBannerImpression() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TO.ScreenshotBanner.Share.Viewed"), SHARE_BANNER_IMPRESSION, null, false, null, 14, null);
    }

    public final void trackTIDScreenshotBannerImpression() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TD.ScreenshotBanner.Share.Viewed"), SHARE_BANNER_IMPRESSION, null, false, null, 14, null);
    }

    public final void trackTIDScreenshotShareBannerClick() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TD.ScreenshotBanner.Share.Clicked"), clickLink, null, false, null, 14, null);
    }

    public final void trackTIDScreenshotShareBannerClose() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.TD.ScreenshotBanner.Close"), CLOSE_SHARE_BANNER, null, false, null, 14, null);
    }

    public final void trackTIDShareButtonClick(@NotNull String lob, @NotNull String shareTarget) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(shareTarget, "shareTarget");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App." + lob + TypeaheadConstants.DOT_VALUE + shareTarget + ".Success"), clickLink, null, false, null, 14, null);
    }
}
