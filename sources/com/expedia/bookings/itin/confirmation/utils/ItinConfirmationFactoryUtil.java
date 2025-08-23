package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationFactoryUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationFactoryUtil;", "", "getCarSearchDeepLinkUrl", "", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "destinationName", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationFactoryUtil {
    String getCarSearchDeepLinkUrl(@NotNull Itin itin, String destinationName);
}
