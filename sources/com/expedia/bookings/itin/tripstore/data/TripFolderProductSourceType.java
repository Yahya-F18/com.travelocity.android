package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSourceType;", "", "<init>", "(Ljava/lang/String;I)V", "LUNA", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderProductSourceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripFolderProductSourceType[] $VALUES;
    public static final TripFolderProductSourceType LUNA = new TripFolderProductSourceType("LUNA", 0);

    private static final /* synthetic */ TripFolderProductSourceType[] $values() {
        return new TripFolderProductSourceType[]{LUNA};
    }

    static {
        TripFolderProductSourceType[] tripFolderProductSourceTypeArr$values = $values();
        $VALUES = tripFolderProductSourceTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripFolderProductSourceTypeArr$values);
    }

    private TripFolderProductSourceType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripFolderProductSourceType> getEntries() {
        return $ENTRIES;
    }

    public static TripFolderProductSourceType valueOf(String str) {
        return (TripFolderProductSourceType) Enum.valueOf(TripFolderProductSourceType.class, str);
    }

    public static TripFolderProductSourceType[] values() {
        return (TripFolderProductSourceType[]) $VALUES.clone();
    }
}
