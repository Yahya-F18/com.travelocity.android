package com.expedia.bookings.data.sdui;

import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s30.TripsCustomerNotificationQueryParameters;

/* compiled from: SDUIInlineNotificationQueryParamsFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParamsFactory;", "", "Ls30/j8;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "create", "(Ls30/j8;)Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUIInlineNotificationQueryParamsFactory {
    SDUIInlineNotificationQueryParams create(@NotNull TripsCustomerNotificationQueryParameters params);
}
