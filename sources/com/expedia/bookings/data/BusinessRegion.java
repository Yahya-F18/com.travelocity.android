package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BusinessRegion.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/BusinessRegion;", "", "<init>", "(Ljava/lang/String;I)V", "NA", "EMEA", "APAC", "LATAM", "ANZ", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BusinessRegion {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BusinessRegion[] $VALUES;

    /* renamed from: NA */
    public static final BusinessRegion f48273NA = new BusinessRegion("NA", 0);
    public static final BusinessRegion EMEA = new BusinessRegion("EMEA", 1);
    public static final BusinessRegion APAC = new BusinessRegion("APAC", 2);
    public static final BusinessRegion LATAM = new BusinessRegion("LATAM", 3);
    public static final BusinessRegion ANZ = new BusinessRegion("ANZ", 4);

    private static final /* synthetic */ BusinessRegion[] $values() {
        return new BusinessRegion[]{f48273NA, EMEA, APAC, LATAM, ANZ};
    }

    static {
        BusinessRegion[] businessRegionArr$values = $values();
        $VALUES = businessRegionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(businessRegionArr$values);
    }

    private BusinessRegion(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BusinessRegion> getEntries() {
        return $ENTRIES;
    }

    public static BusinessRegion valueOf(String str) {
        return (BusinessRegion) Enum.valueOf(BusinessRegion.class, str);
    }

    public static BusinessRegion[] values() {
        return (BusinessRegion[]) $VALUES.clone();
    }
}
