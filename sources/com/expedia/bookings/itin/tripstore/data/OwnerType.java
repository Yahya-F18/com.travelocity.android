package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/OwnerType;", "", "<init>", "(Ljava/lang/String;I)V", "OWNER", "GUEST", "SHARED", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OwnerType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OwnerType[] $VALUES;
    public static final OwnerType OWNER = new OwnerType("OWNER", 0);
    public static final OwnerType GUEST = new OwnerType("GUEST", 1);
    public static final OwnerType SHARED = new OwnerType("SHARED", 2);

    private static final /* synthetic */ OwnerType[] $values() {
        return new OwnerType[]{OWNER, GUEST, SHARED};
    }

    static {
        OwnerType[] ownerTypeArr$values = $values();
        $VALUES = ownerTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(ownerTypeArr$values);
    }

    private OwnerType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<OwnerType> getEntries() {
        return $ENTRIES;
    }

    public static OwnerType valueOf(String str) {
        return (OwnerType) Enum.valueOf(OwnerType.class, str);
    }

    public static OwnerType[] values() {
        return (OwnerType[]) $VALUES.clone();
    }
}
