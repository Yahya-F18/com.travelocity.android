package com.expedia.flights.shared.customerNotifications.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsLinkData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationTracking.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "", "trackClick", "", "clickedLink", "", "customerNotificationsLinkData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsLinkData;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "trackImpression", "customerNotificationsData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CustomerNotificationTracking {
    void trackClick(int clickedLink, CustomerNotificationsLinkData customerNotificationsLinkData, @NotNull UISPrimeData.PageIdentity pageIdentity);

    void trackImpression(CustomerNotificationsData customerNotificationsData, @NotNull UISPrimeData.PageIdentity pageIdentity);
}
