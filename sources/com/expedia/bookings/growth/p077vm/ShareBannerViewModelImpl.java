package com.expedia.bookings.growth.p077vm;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareBannerViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J+\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/growth/vm/ShareBannerViewModelImpl;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "<init>", "(Lcom/expedia/analytics/tracking/GrowthTracking;)V", "", "value", "", "setShowValue", "(Z)V", "", "pageName", "lob", "bannerPosition", "trackImpressionEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackShareEvent", "trackCloseEvent", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Law3/e0;", "_showBanner", "Law3/e0;", "Law3/i;", "showBanner", "Law3/i;", "getShowBanner", "()Law3/i;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ShareBannerViewModelImpl implements ShareBannerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _showBanner;

    @NotNull
    private final GrowthTracking growthTracking;

    @NotNull
    private final InterfaceC5604i<Boolean> showBanner;

    public ShareBannerViewModelImpl(@NotNull GrowthTracking growthTracking) {
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        this.growthTracking = growthTracking;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._showBanner = interfaceC5597e0M25784a;
        this.showBanner = interfaceC5597e0M25784a;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel
    @NotNull
    public InterfaceC5604i<Boolean> getShowBanner() {
        return this.showBanner;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel
    public void setShowValue(boolean value) {
        this._showBanner.setValue(Boolean.valueOf(value));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel
    public void trackCloseEvent(@NotNull String pageName, String lob, String bannerPosition) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        switch (pageName.hashCode()) {
            case -1755233359:
                if (pageName.equals(Constants.PAGE_NAME_HOTEL_PDP)) {
                    GrowthTracking growthTracking = this.growthTracking;
                    if (bannerPosition == null) {
                        bannerPosition = "";
                    }
                    growthTracking.trackHotelPDPScreenshotShareBannerClose(bannerPosition);
                    break;
                }
                break;
            case -1231773373:
                if (pageName.equals(Constants.PAGE_NAME_PACKAGE_PDP)) {
                    GrowthTracking growthTracking2 = this.growthTracking;
                    if (bannerPosition == null) {
                        bannerPosition = "";
                    }
                    growthTracking2.trackPackagePDPScreenshotShareBannerClose(bannerPosition);
                    break;
                }
                break;
            case 2683:
                if (pageName.equals("TO")) {
                    this.growthTracking.trackScreenshotTOShareBannerClose();
                    break;
                }
                break;
            case 83055:
                if (pageName.equals(Constants.PAGE_NAME_TRIP_ITEM_DETAILS)) {
                    this.growthTracking.trackTIDScreenshotShareBannerClose();
                    break;
                }
                break;
            case 2074404:
                if (pageName.equals(Constants.PAGE_NAME_ITIN_CONFIRMATION)) {
                    GrowthTracking growthTracking3 = this.growthTracking;
                    if (lob == null) {
                        lob = "";
                    }
                    growthTracking3.trackConfirmationScreenshotShareBannerClose(lob);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel
    public void trackImpressionEvent(@NotNull String pageName, String lob, String bannerPosition) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        switch (pageName.hashCode()) {
            case -1755233359:
                if (pageName.equals(Constants.PAGE_NAME_HOTEL_PDP)) {
                    GrowthTracking growthTracking = this.growthTracking;
                    if (bannerPosition == null) {
                        bannerPosition = "";
                    }
                    growthTracking.trackHotelPDPScreenshotBannerImpressionTopOrBottom(bannerPosition);
                    break;
                }
                break;
            case -1231773373:
                if (pageName.equals(Constants.PAGE_NAME_PACKAGE_PDP)) {
                    GrowthTracking growthTracking2 = this.growthTracking;
                    if (bannerPosition == null) {
                        bannerPosition = "";
                    }
                    growthTracking2.trackPackagePDPScreenshotBannerImpressionTopOrBottom(bannerPosition);
                    break;
                }
                break;
            case 2683:
                if (pageName.equals("TO")) {
                    this.growthTracking.trackScreenshotTOShareBannerImpression();
                    break;
                }
                break;
            case 83055:
                if (pageName.equals(Constants.PAGE_NAME_TRIP_ITEM_DETAILS)) {
                    this.growthTracking.trackTIDScreenshotBannerImpression();
                    break;
                }
                break;
            case 2074404:
                if (pageName.equals(Constants.PAGE_NAME_ITIN_CONFIRMATION)) {
                    GrowthTracking growthTracking3 = this.growthTracking;
                    if (lob == null) {
                        lob = "";
                    }
                    growthTracking3.trackConfirmationScreenshotBannerImpression(lob);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel
    public void trackShareEvent(@NotNull String pageName, String lob, String bannerPosition) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        switch (pageName.hashCode()) {
            case -1755233359:
                if (pageName.equals(Constants.PAGE_NAME_HOTEL_PDP)) {
                    GrowthTracking growthTracking = this.growthTracking;
                    if (bannerPosition == null) {
                        bannerPosition = "";
                    }
                    growthTracking.trackHotelPDPScreenshotShareBannerClick(bannerPosition);
                    break;
                }
                break;
            case -1231773373:
                if (pageName.equals(Constants.PAGE_NAME_PACKAGE_PDP)) {
                    GrowthTracking growthTracking2 = this.growthTracking;
                    if (bannerPosition == null) {
                        bannerPosition = "";
                    }
                    growthTracking2.trackPackagePDPScreenshotShareBannerClick(bannerPosition);
                    break;
                }
                break;
            case 2683:
                if (pageName.equals("TO")) {
                    this.growthTracking.trackScreenshotTOShareBannerClick();
                    break;
                }
                break;
            case 83055:
                if (pageName.equals(Constants.PAGE_NAME_TRIP_ITEM_DETAILS)) {
                    this.growthTracking.trackTIDScreenshotShareBannerClick();
                    break;
                }
                break;
            case 2074404:
                if (pageName.equals(Constants.PAGE_NAME_ITIN_CONFIRMATION)) {
                    GrowthTracking growthTracking3 = this.growthTracking;
                    if (lob == null) {
                        lob = "";
                    }
                    growthTracking3.trackConfirmationScreenshotShareBannerClick(lob);
                    break;
                }
                break;
        }
    }
}
