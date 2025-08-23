package com.expedia.offline.events;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsQueryType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/offline/events/TripsQueryType;", "", "queryType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getQueryType", "()Ljava/lang/String;", "CUSTOMER_QUERY", "TRIP_OVERVIEW_QUERY", "TRIP_ITEM_DETAILS_QUERY", "TRIP_ITEM_ESSENTIAL_INFO", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsQueryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripsQueryType[] $VALUES;

    @NotNull
    private final String queryType;
    public static final TripsQueryType CUSTOMER_QUERY = new TripsQueryType("CUSTOMER_QUERY", 0, "CustomerQuery");
    public static final TripsQueryType TRIP_OVERVIEW_QUERY = new TripsQueryType("TRIP_OVERVIEW_QUERY", 1, "TripOverviewQuery");
    public static final TripsQueryType TRIP_ITEM_DETAILS_QUERY = new TripsQueryType("TRIP_ITEM_DETAILS_QUERY", 2, "TripItemDetailsQuery");
    public static final TripsQueryType TRIP_ITEM_ESSENTIAL_INFO = new TripsQueryType("TRIP_ITEM_ESSENTIAL_INFO", 3, "ItemEssentialInfoQuery");

    private static final /* synthetic */ TripsQueryType[] $values() {
        return new TripsQueryType[]{CUSTOMER_QUERY, TRIP_OVERVIEW_QUERY, TRIP_ITEM_DETAILS_QUERY, TRIP_ITEM_ESSENTIAL_INFO};
    }

    static {
        TripsQueryType[] tripsQueryTypeArr$values = $values();
        $VALUES = tripsQueryTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripsQueryTypeArr$values);
    }

    private TripsQueryType(String str, int i14, String str2) {
        this.queryType = str2;
    }

    @NotNull
    public static EnumEntries<TripsQueryType> getEntries() {
        return $ENTRIES;
    }

    public static TripsQueryType valueOf(String str) {
        return (TripsQueryType) Enum.valueOf(TripsQueryType.class, str);
    }

    public static TripsQueryType[] values() {
        return (TripsQueryType[]) $VALUES.clone();
    }

    @NotNull
    public final String getQueryType() {
        return this.queryType;
    }
}
