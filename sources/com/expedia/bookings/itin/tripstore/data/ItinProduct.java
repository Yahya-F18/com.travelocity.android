package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "", "uniqueID", "", "getUniqueID", "()Ljava/lang/String;", "startTime", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "getStartTime", "()Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "endTime", "getEndTime", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinProduct {
    ItinTime getEndTime();

    ItinTime getStartTime();

    String getUniqueID();
}
