package com.expedia.p125lx.tracking;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.p125lx.common.LXHelperSource;
import com.expedia.p125lx.common.LXSearchResultCard;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: LXResultsTrackingSource.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010(\u001a\u00020 H&¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010(\u001a\u00020 H&¢\u0006\u0004\b+\u0010*J#\u0010-\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010 2\b\u0010(\u001a\u0004\u0018\u00010 H&¢\u0006\u0004\b-\u0010*J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010(\u001a\u00020 H&¢\u0006\u0004\b.\u0010*J\u000f\u0010/\u001a\u00020\u0004H&¢\u0006\u0004\b/\u0010\u001fJ\u000f\u00100\u001a\u00020\u0004H&¢\u0006\u0004\b0\u0010\u001fJ\u000f\u00101\u001a\u00020\u0004H&¢\u0006\u0004\b1\u0010\u001fJ\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u00020 H&¢\u0006\u0004\b3\u0010#¨\u00064"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "Ltz2/w;", "", "isSWPApplied", "", "trackSWPToggle", "(Z)V", "Lcom/expedia/bookings/data/ApiError;", "apiError", "trackNoSearchResults", "(Lcom/expedia/bookings/data/ApiError;)V", "trackCurrentLocationFailure", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "filter", "trackLinkQuickFilter", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "Lcom/expedia/lx/common/LXHelperSource;", "lxHelper", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "lxSearchParams", "", "Lcom/expedia/lx/common/LXSearchResultCard;", "tiles", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "isSWPBannerVisible", "trackLXSearch", "(Lcom/expedia/lx/common/LXHelperSource;Lcom/expedia/bookings/data/lx/LxSearchParams;Ljava/util/List;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Z)V", "trackLocationSearchBox", "()V", "", "rfrrId", "trackLXCampaignBannerImpression", "(Ljava/lang/String;)V", "Lke/l;", "clientSideAnalytics", "trackLXClick", "(Lke/l;)V", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackLXReviewInfoIconClickedOpen", "(Ljava/lang/String;Ljava/lang/String;)V", "trackLXReviewInfoIconDialogClosed", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackSortDisclaimerClick", "trackNoResultHeading", "trackLXMapCloseClick", "trackLXMapToggleClick", "trackLXMapListClick", AppsFlyerConstants.PRICE, "trackLXMapMarkerClick", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LXResultsTrackingSource extends InterfaceC74591w {
    @Override // tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void trackCurrentLocationFailure(@NotNull ApiError apiError);

    void trackLXCampaignBannerImpression(@NotNull String rfrrId);

    void trackLXClick(ClientSideAnalytics clientSideAnalytics);

    void trackLXMapCloseClick();

    void trackLXMapListClick();

    void trackLXMapMarkerClick(@NotNull String price);

    void trackLXMapToggleClick();

    void trackLXReviewInfoIconClickedOpen(@NotNull String rfrrId, @NotNull String linkName);

    void trackLXReviewInfoIconDialogClosed(@NotNull String rfrrId, @NotNull String linkName);

    void trackLXSearch(@NotNull LXHelperSource lxHelper, @NotNull LxSearchParams lxSearchParams, @NotNull List<LXSearchResultCard> tiles, @NotNull PageUsableData pageUsableData, @NotNull ABTestEvaluator abTestEvaluator, boolean isSWPBannerVisible);

    void trackLinkQuickFilter(@NotNull FilterAnalytics filter);

    void trackLocationSearchBox();

    void trackNoResultHeading(@NotNull String rfrrId, @NotNull String linkName);

    void trackNoSearchResults(@NotNull ApiError apiError);

    void trackSWPToggle(boolean isSWPApplied);

    void trackSortDisclaimerClick(String referrerId, String linkName);
}
