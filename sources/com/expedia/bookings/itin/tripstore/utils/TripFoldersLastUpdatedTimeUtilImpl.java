package com.expedia.bookings.itin.tripstore.utils;

import android.content.SharedPreferences;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

/* compiled from: TripFoldersLastUpdatedTimeUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtilImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtil;", "sharedPreferences", "Landroid/content/SharedPreferences;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Landroid/content/SharedPreferences;Lcom/expedia/bookings/utils/DateTimeSource;)V", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "getDateTimeSource", "()Lcom/expedia/bookings/utils/DateTimeSource;", "putTripFoldersTimeStampInStorage", "", "timeStamp", "Lorg/joda/time/DateTime;", "fetchTripFoldersTimeStampFromStorage", "clearTimeStampInStorage", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFoldersLastUpdatedTimeUtilImpl implements TripFoldersLastUpdatedTimeUtil {

    @NotNull
    public static final String LATEST_TRIP_FOLDER_SYNC_TIMESTAMP = "LATEST_TRIP_FOLDER_SYNC_TIMESTAMP";

    @NotNull
    public static final String TIME_STAMP_STRING_PATTERN = "dd/MM/yyyy HH:mm:ss";

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    public TripFoldersLastUpdatedTimeUtilImpl(@NotNull SharedPreferences sharedPreferences, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.sharedPreferences = sharedPreferences;
        this.dateTimeSource = dateTimeSource;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtil
    public void clearTimeStampInStorage() {
        this.sharedPreferences.edit().remove(LATEST_TRIP_FOLDER_SYNC_TIMESTAMP).apply();
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtil
    @NotNull
    public DateTime fetchTripFoldersTimeStampFromStorage() {
        DateTime dateTime = DateTimeFormat.forPattern(TIME_STAMP_STRING_PATTERN).parseDateTime(this.sharedPreferences.getString(LATEST_TRIP_FOLDER_SYNC_TIMESTAMP, this.dateTimeSource.now().minusYears(2).toString(TIME_STAMP_STRING_PATTERN)));
        Intrinsics.checkNotNullExpressionValue(dateTime, "parseDateTime(...)");
        return dateTime;
    }

    @NotNull
    public final DateTimeSource getDateTimeSource() {
        return this.dateTimeSource;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtil
    public void putTripFoldersTimeStampInStorage(@NotNull DateTime timeStamp) {
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        this.sharedPreferences.edit().putString(LATEST_TRIP_FOLDER_SYNC_TIMESTAMP, timeStamp.toString(TIME_STAMP_STRING_PATTERN)).apply();
    }
}
