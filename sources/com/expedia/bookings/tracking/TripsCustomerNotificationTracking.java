package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCustomerNotificationTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/tracking/TripsCustomerNotificationTracking;", "Lcom/expedia/bookings/tracking/CustomerNotificationTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "getLinkName", "()Ljava/lang/String;", "link", "getLink", "clickActionTracking", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "impressionTracking", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripsCustomerNotificationTracking extends OmnitureTracking implements CustomerNotificationTracking {
    public static final int $stable = 0;

    @NotNull
    private final String linkName = "Itinerary Action";

    @NotNull
    private final String link = "App.Trips.COVID19MessageClick";

    @Override // com.expedia.bookings.tracking.CustomerNotificationTracking
    public void clickActionTracking(String referrerId) {
        if (referrerId == null) {
            referrerId = getLink();
        }
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(referrerId), getLinkName(), null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.tracking.CustomerNotificationTracking
    @NotNull
    public String getLink() {
        return this.link;
    }

    @Override // com.expedia.bookings.tracking.CustomerNotificationTracking
    @NotNull
    public String getLinkName() {
        return this.linkName;
    }

    @Override // com.expedia.bookings.tracking.CustomerNotificationTracking
    public void impressionTracking(String referrerId) {
        if (referrerId != null) {
            AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(referrerId), getLinkName(), null, false, null, 14, null);
        }
    }
}
