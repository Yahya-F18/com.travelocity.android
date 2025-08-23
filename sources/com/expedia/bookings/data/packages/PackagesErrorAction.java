package com.expedia.bookings.data.packages;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesErrorData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "", "<init>", "(Ljava/lang/String;I)V", "RETRY", "GO_TO_SEARCH", "HOTEL_SEARCH_NO_RESULTS", "HOTEL_FILTER_NO_RESULTS", "HOTEL_MAP_SEARCH_NO_RESULTS", "HOTEL_PINNED_NOT_FOUND", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackagesErrorAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackagesErrorAction[] $VALUES;
    public static final PackagesErrorAction RETRY = new PackagesErrorAction("RETRY", 0);
    public static final PackagesErrorAction GO_TO_SEARCH = new PackagesErrorAction("GO_TO_SEARCH", 1);
    public static final PackagesErrorAction HOTEL_SEARCH_NO_RESULTS = new PackagesErrorAction("HOTEL_SEARCH_NO_RESULTS", 2);
    public static final PackagesErrorAction HOTEL_FILTER_NO_RESULTS = new PackagesErrorAction("HOTEL_FILTER_NO_RESULTS", 3);
    public static final PackagesErrorAction HOTEL_MAP_SEARCH_NO_RESULTS = new PackagesErrorAction("HOTEL_MAP_SEARCH_NO_RESULTS", 4);
    public static final PackagesErrorAction HOTEL_PINNED_NOT_FOUND = new PackagesErrorAction("HOTEL_PINNED_NOT_FOUND", 5);

    private static final /* synthetic */ PackagesErrorAction[] $values() {
        return new PackagesErrorAction[]{RETRY, GO_TO_SEARCH, HOTEL_SEARCH_NO_RESULTS, HOTEL_FILTER_NO_RESULTS, HOTEL_MAP_SEARCH_NO_RESULTS, HOTEL_PINNED_NOT_FOUND};
    }

    static {
        PackagesErrorAction[] packagesErrorActionArr$values = $values();
        $VALUES = packagesErrorActionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packagesErrorActionArr$values);
    }

    private PackagesErrorAction(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PackagesErrorAction> getEntries() {
        return $ENTRIES;
    }

    public static PackagesErrorAction valueOf(String str) {
        return (PackagesErrorAction) Enum.valueOf(PackagesErrorAction.class, str);
    }

    public static PackagesErrorAction[] values() {
        return (PackagesErrorAction[]) $VALUES.clone();
    }
}
