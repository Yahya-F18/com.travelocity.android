package com.expedia.bookings.itin.tripstore.data;

import com.expedia.android.trips.C9867R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripSyncError.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripSyncError;", "", "resource", "", "<init>", "(Ljava/lang/String;II)V", "getResource", "()I", "NO_NETWORK", "AUTHENTICATION_ERROR", "UNKNOWN_ERROR", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripSyncError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripSyncError[] $VALUES;
    private final int resource;
    public static final TripSyncError NO_NETWORK = new TripSyncError("NO_NETWORK", 0, C9867R.string.trip_folder_no_internet_TEMPLATE);
    public static final TripSyncError AUTHENTICATION_ERROR = new TripSyncError("AUTHENTICATION_ERROR", 1, C9867R.string.trip_folder_authentication_error_TEMPLATE);
    public static final TripSyncError UNKNOWN_ERROR = new TripSyncError("UNKNOWN_ERROR", 2, C9867R.string.trip_folder_unknown_error_TEMPLATE);

    private static final /* synthetic */ TripSyncError[] $values() {
        return new TripSyncError[]{NO_NETWORK, AUTHENTICATION_ERROR, UNKNOWN_ERROR};
    }

    static {
        TripSyncError[] tripSyncErrorArr$values = $values();
        $VALUES = tripSyncErrorArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripSyncErrorArr$values);
    }

    private TripSyncError(String str, int i14, int i15) {
        this.resource = i15;
    }

    @NotNull
    public static EnumEntries<TripSyncError> getEntries() {
        return $ENTRIES;
    }

    public static TripSyncError valueOf(String str) {
        return (TripSyncError) Enum.valueOf(TripSyncError.class, str);
    }

    public static TripSyncError[] values() {
        return (TripSyncError[]) $VALUES.clone();
    }

    public final int getResource() {
        return this.resource;
    }
}
