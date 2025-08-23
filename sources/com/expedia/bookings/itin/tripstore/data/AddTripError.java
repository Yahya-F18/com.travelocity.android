package com.expedia.bookings.itin.tripstore.data;

import com.expedia.android.trips.C9867R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AddTripError.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AddTripError;", "", "errorMessageResource", "", "<init>", "(Ljava/lang/String;II)V", "getErrorMessageResource", "()I", "NO_NETWORK", "AUTHENTICATION_ERROR", "FAILED_TO_ADD_ERROR", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AddTripError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AddTripError[] $VALUES;
    private final int errorMessageResource;
    public static final AddTripError NO_NETWORK = new AddTripError("NO_NETWORK", 0, C9867R.string.add_trip_network_error_message);
    public static final AddTripError AUTHENTICATION_ERROR = new AddTripError("AUTHENTICATION_ERROR", 1, C9867R.string.add_trip_authentication_error_message);
    public static final AddTripError FAILED_TO_ADD_ERROR = new AddTripError("FAILED_TO_ADD_ERROR", 2, C9867R.string.add_trip_error_message);

    private static final /* synthetic */ AddTripError[] $values() {
        return new AddTripError[]{NO_NETWORK, AUTHENTICATION_ERROR, FAILED_TO_ADD_ERROR};
    }

    static {
        AddTripError[] addTripErrorArr$values = $values();
        $VALUES = addTripErrorArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(addTripErrorArr$values);
    }

    private AddTripError(String str, int i14, int i15) {
        this.errorMessageResource = i15;
    }

    @NotNull
    public static EnumEntries<AddTripError> getEntries() {
        return $ENTRIES;
    }

    public static AddTripError valueOf(String str) {
        return (AddTripError) Enum.valueOf(AddTripError.class, str);
    }

    public static AddTripError[] values() {
        return (AddTripError[]) $VALUES.clone();
    }

    public final int getErrorMessageResource() {
        return this.errorMessageResource;
    }
}
