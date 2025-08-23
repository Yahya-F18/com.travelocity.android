package com.expedia.bookings.itin.tripstore.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: TripFoldersLastUpdatedTimeUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtil;", "", "putTripFoldersTimeStampInStorage", "", "timeStamp", "Lorg/joda/time/DateTime;", "fetchTripFoldersTimeStampFromStorage", "clearTimeStampInStorage", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripFoldersLastUpdatedTimeUtil {
    void clearTimeStampInStorage();

    @NotNull
    DateTime fetchTripFoldersTimeStampFromStorage();

    void putTripFoldersTimeStampInStorage(@NotNull DateTime timeStamp);
}
