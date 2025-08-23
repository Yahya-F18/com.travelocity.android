package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripFolderServiceErrorResponse.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderServiceErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "USER_NOT_AUTHENTICATED", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderServiceErrorCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripFolderServiceErrorCode[] $VALUES;
    public static final TripFolderServiceErrorCode USER_NOT_AUTHENTICATED = new TripFolderServiceErrorCode("USER_NOT_AUTHENTICATED", 0);

    private static final /* synthetic */ TripFolderServiceErrorCode[] $values() {
        return new TripFolderServiceErrorCode[]{USER_NOT_AUTHENTICATED};
    }

    static {
        TripFolderServiceErrorCode[] tripFolderServiceErrorCodeArr$values = $values();
        $VALUES = tripFolderServiceErrorCodeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripFolderServiceErrorCodeArr$values);
    }

    private TripFolderServiceErrorCode(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripFolderServiceErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static TripFolderServiceErrorCode valueOf(String str) {
        return (TripFolderServiceErrorCode) Enum.valueOf(TripFolderServiceErrorCode.class, str);
    }

    public static TripFolderServiceErrorCode[] values() {
        return (TripFolderServiceErrorCode[]) $VALUES.clone();
    }
}
