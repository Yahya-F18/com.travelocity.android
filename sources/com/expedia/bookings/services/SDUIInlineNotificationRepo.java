package com.expedia.bookings.services;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.sdui.SDUIInlineNotification;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIInlineNotificationRepo.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/services/SDUIInlineNotificationRepo;", "", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "inlineNotification", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;)Law3/i;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SDUIInlineNotificationRepo {
    @NotNull
    InterfaceC5604i<EGResult<SDUIInlineNotification>> inlineNotification(@NotNull SDUIInlineNotificationQueryParams params);
}
