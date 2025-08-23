package com.expedia.bookings.data.packages;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesPageUsableData.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackagesPageUsableData;", "", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "<init>", "(Ljava/lang/String;ILcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "getPageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "SEARCH", "HOTEL_RESULTS", "HOTEL_FILTERED_RESULTS", "HOTEL_INFOSITE", "FLIGHT_OUTBOUND", "FLIGHT_OUTBOUND_DETAILS", "FLIGHT_INBOUND", "FLIGHT_INBOUND_DETAILS", "RATE_DETAILS", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackagesPageUsableData {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackagesPageUsableData[] $VALUES;

    @NotNull
    private final PageUsableData pageUsableData;
    public static final PackagesPageUsableData SEARCH = new PackagesPageUsableData("SEARCH", 0, new PageUsableData());
    public static final PackagesPageUsableData HOTEL_RESULTS = new PackagesPageUsableData("HOTEL_RESULTS", 1, new PageUsableData());
    public static final PackagesPageUsableData HOTEL_FILTERED_RESULTS = new PackagesPageUsableData("HOTEL_FILTERED_RESULTS", 2, new PageUsableData());
    public static final PackagesPageUsableData HOTEL_INFOSITE = new PackagesPageUsableData("HOTEL_INFOSITE", 3, new PageUsableData());
    public static final PackagesPageUsableData FLIGHT_OUTBOUND = new PackagesPageUsableData("FLIGHT_OUTBOUND", 4, new PageUsableData());
    public static final PackagesPageUsableData FLIGHT_OUTBOUND_DETAILS = new PackagesPageUsableData("FLIGHT_OUTBOUND_DETAILS", 5, new PageUsableData());
    public static final PackagesPageUsableData FLIGHT_INBOUND = new PackagesPageUsableData("FLIGHT_INBOUND", 6, new PageUsableData());
    public static final PackagesPageUsableData FLIGHT_INBOUND_DETAILS = new PackagesPageUsableData("FLIGHT_INBOUND_DETAILS", 7, new PageUsableData());
    public static final PackagesPageUsableData RATE_DETAILS = new PackagesPageUsableData("RATE_DETAILS", 8, new PageUsableData());

    private static final /* synthetic */ PackagesPageUsableData[] $values() {
        return new PackagesPageUsableData[]{SEARCH, HOTEL_RESULTS, HOTEL_FILTERED_RESULTS, HOTEL_INFOSITE, FLIGHT_OUTBOUND, FLIGHT_OUTBOUND_DETAILS, FLIGHT_INBOUND, FLIGHT_INBOUND_DETAILS, RATE_DETAILS};
    }

    static {
        PackagesPageUsableData[] packagesPageUsableDataArr$values = $values();
        $VALUES = packagesPageUsableDataArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packagesPageUsableDataArr$values);
    }

    private PackagesPageUsableData(String str, int i14, PageUsableData pageUsableData) {
        this.pageUsableData = pageUsableData;
    }

    @NotNull
    public static EnumEntries<PackagesPageUsableData> getEntries() {
        return $ENTRIES;
    }

    public static PackagesPageUsableData valueOf(String str) {
        return (PackagesPageUsableData) Enum.valueOf(PackagesPageUsableData.class, str);
    }

    public static PackagesPageUsableData[] values() {
        return (PackagesPageUsableData[]) $VALUES.clone();
    }

    @NotNull
    public final PageUsableData getPageUsableData() {
        return this.pageUsableData;
    }
}
