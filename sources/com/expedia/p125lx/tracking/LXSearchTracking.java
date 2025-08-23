package com.expedia.p125lx.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXSearchTracking.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXSearchTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/lx/tracking/LXSearchTrackingSource;", "<init>", "()V", "TAG", "", "LX_NEW_SEARCH", "LX_SEARCH_FORM", "LX_DEST_SEARCH", "LX_RECENT_SEARCH", "LX_SEARCH_CURRENT_LOCATION", "trackLXSearch", "", "trackLXSearchFormInteraction", "str", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackLXDestSearchInteraction", "trackLXRecentSearch", "trackLXCurrentLocationSearch", "trackDeepLinkReferral", "rfrr", CarSearchUrlQueryParams.PARAM_MICID, "trackLXSuggestionBehavior", "trackingData", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "createAndTrackLinkEventWithTPID", "link", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXSearchTracking extends OmnitureTracking implements LXSearchTrackingSource {
    public static final int $stable = 0;

    @NotNull
    public static final LXSearchTracking INSTANCE = new LXSearchTracking();

    @NotNull
    private static final String LX_DEST_SEARCH = "App.LX.Dest.Search.";

    @NotNull
    private static final String LX_NEW_SEARCH = "App.LX.DS.Search.clicked";

    @NotNull
    private static final String LX_RECENT_SEARCH = "App.LX.DS.RecentSearch";

    @NotNull
    private static final String LX_SEARCH_CURRENT_LOCATION = "App.LX.DS.CurrentLocation";

    @NotNull
    private static final String LX_SEARCH_FORM = "APP.LX.DS.Form.";

    @NotNull
    private static final String TAG = "LXSearchTracking";

    private LXSearchTracking() {
    }

    private final void createAndTrackLinkEventWithTPID(String link, String linkName) {
        Log.m40552d(TAG, "Tracking \"" + link + "\" click...");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(link), linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.p125lx.tracking.LXSearchTrackingSource
    public void trackDeepLinkReferral(@NotNull String rfrr, @NotNull String mcicid) {
        Intrinsics.checkNotNullParameter(rfrr, "rfrr");
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setProp(16, rfrr);
        freshTrackingObject.setEvar(28, rfrr);
        freshTrackingObject.setEvar(12, mcicid);
        freshTrackingObject.track();
    }

    @Override // com.expedia.p125lx.tracking.LXSearchTrackingSource
    public void trackLXCurrentLocationSearch() {
        createAndTrackLinkEventWithTPID(LX_SEARCH_CURRENT_LOCATION, "Search Current Location");
    }

    @Override // com.expedia.p125lx.tracking.LXSearchTrackingSource
    public void trackLXDestSearchInteraction(@NotNull String str, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        OmnitureTracking.createAndTrackLinkEvent(LX_DEST_SEARCH + str, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXSearchTrackingSource
    public void trackLXRecentSearch() {
        createAndTrackLinkEventWithTPID(LX_RECENT_SEARCH, "Search Recent Location");
    }

    @Override // com.expedia.p125lx.tracking.LXSearchTrackingSource
    public void trackLXSearch() {
        createAndTrackLinkEventWithTPID(LX_NEW_SEARCH, "Search Button Clicked");
    }

    @Override // com.expedia.p125lx.tracking.LXSearchTrackingSource
    public void trackLXSearchFormInteraction(@NotNull String str, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        OmnitureTracking.createAndTrackLinkEvent(LX_SEARCH_FORM + str, linkName);
    }

    @Override // com.expedia.p125lx.tracking.LXSearchTrackingSource
    public void trackLXSuggestionBehavior(@NotNull SuggestionTrackingData trackingData) {
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        StringBuilder sb4 = new StringBuilder("LX|UpdateSearch|Activity|LX");
        sb4.append("|" + OmnitureTracking.pointOfSaleSource.getPointOfSale().getLocaleIdentifier());
        sb4.append("|" + OmnitureTracking.pointOfSaleSource.getPointOfSale().getSiteId());
        if (trackingData.getUserSelectedEssQueryResponse()) {
            sb4.append("|TAShow.TASelection");
            sb4.append("|DL#" + trackingData.getSelectedSuggestionPosition());
            sb4.append("|" + trackingData.getSuggestionsShownCount());
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(string);
        appAnalyticsCreateTrackLinkEvent.setPev(2, "typeahead-blur");
        StringBuilder sb5 = new StringBuilder();
        if (trackingData.getUserSelectedEssQueryResponse()) {
            sb5.append("event44=" + trackingData.getSelectedSuggestionPosition() + ",");
        }
        if (trackingData.getUserSelectedEssQueryResponse() || trackingData.getUserHadEditedQuery()) {
            sb5.append("event45,event46=" + trackingData.getQueryString().length());
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        appAnalyticsCreateTrackLinkEvent.appendEvents(string2);
        if (trackingData.getUserSelectedEssQueryResponse()) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append("GAI:" + trackingData.getSuggestionGaiaId());
            sb6.append("|" + trackingData.getSuggestionType());
            sb6.append("|R#-");
            sb6.append("|" + trackingData.getSuggestionDisplayName());
            appAnalyticsCreateTrackLinkEvent.setEvar(48, sb6.toString());
        }
        if (trackingData.getUserHadEditedQuery()) {
            appAnalyticsCreateTrackLinkEvent.setProp(74, trackingData.getQueryAndRequestId());
        }
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "LX Destination Box Clicked", null, false, null, 14, null);
    }
}
