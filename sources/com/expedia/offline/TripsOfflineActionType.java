package com.expedia.offline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsOfflineFetchAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/offline/TripsOfflineActionType;", "", "<init>", "(Ljava/lang/String;I)V", "TRIPS_LIST", "TRIP_OVERVIEW", "TRIP_ITEM_DETAILS", "TRIP_ITEM_ESSENTIAL_INFO", "UNKNOWN", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsOfflineActionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripsOfflineActionType[] $VALUES;
    public static final TripsOfflineActionType TRIPS_LIST = new TripsOfflineActionType("TRIPS_LIST", 0);
    public static final TripsOfflineActionType TRIP_OVERVIEW = new TripsOfflineActionType("TRIP_OVERVIEW", 1);
    public static final TripsOfflineActionType TRIP_ITEM_DETAILS = new TripsOfflineActionType("TRIP_ITEM_DETAILS", 2);
    public static final TripsOfflineActionType TRIP_ITEM_ESSENTIAL_INFO = new TripsOfflineActionType("TRIP_ITEM_ESSENTIAL_INFO", 3);
    public static final TripsOfflineActionType UNKNOWN = new TripsOfflineActionType("UNKNOWN", 4);

    private static final /* synthetic */ TripsOfflineActionType[] $values() {
        return new TripsOfflineActionType[]{TRIPS_LIST, TRIP_OVERVIEW, TRIP_ITEM_DETAILS, TRIP_ITEM_ESSENTIAL_INFO, UNKNOWN};
    }

    static {
        TripsOfflineActionType[] tripsOfflineActionTypeArr$values = $values();
        $VALUES = tripsOfflineActionTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripsOfflineActionTypeArr$values);
    }

    private TripsOfflineActionType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripsOfflineActionType> getEntries() {
        return $ENTRIES;
    }

    public static TripsOfflineActionType valueOf(String str) {
        return (TripsOfflineActionType) Enum.valueOf(TripsOfflineActionType.class, str);
    }

    public static TripsOfflineActionType[] values() {
        return (TripsOfflineActionType[]) $VALUES.clone();
    }
}
