package com.expedia.p125lx.tracking;

import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXSearchTrackingSource.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXSearchTrackingSource;", "", "trackLXSearch", "", "trackLXSearchFormInteraction", "str", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackLXDestSearchInteraction", "trackLXRecentSearch", "trackLXCurrentLocationSearch", "trackDeepLinkReferral", "rfrr", CarSearchUrlQueryParams.PARAM_MICID, "trackLXSuggestionBehavior", "trackingData", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LXSearchTrackingSource {
    void trackDeepLinkReferral(@NotNull String rfrr, @NotNull String mcicid);

    void trackLXCurrentLocationSearch();

    void trackLXDestSearchInteraction(@NotNull String str, @NotNull String linkName);

    void trackLXRecentSearch();

    void trackLXSearch();

    void trackLXSearchFormInteraction(@NotNull String str, @NotNull String linkName);

    void trackLXSuggestionBehavior(@NotNull SuggestionTrackingData trackingData);
}
