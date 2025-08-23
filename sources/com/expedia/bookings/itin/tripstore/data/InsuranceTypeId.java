package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceTypeId;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PREMIUM_ACTIVE_TYPE_ID", "PREMIUM_CANCELLED_TYPE_ID", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InsuranceTypeId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InsuranceTypeId[] $VALUES;
    public static final InsuranceTypeId PREMIUM_ACTIVE_TYPE_ID = new InsuranceTypeId("PREMIUM_ACTIVE_TYPE_ID", 0, "200282");
    public static final InsuranceTypeId PREMIUM_CANCELLED_TYPE_ID = new InsuranceTypeId("PREMIUM_CANCELLED_TYPE_ID", 1, "200283");

    @NotNull
    private final String value;

    private static final /* synthetic */ InsuranceTypeId[] $values() {
        return new InsuranceTypeId[]{PREMIUM_ACTIVE_TYPE_ID, PREMIUM_CANCELLED_TYPE_ID};
    }

    static {
        InsuranceTypeId[] insuranceTypeIdArr$values = $values();
        $VALUES = insuranceTypeIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(insuranceTypeIdArr$values);
    }

    private InsuranceTypeId(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<InsuranceTypeId> getEntries() {
        return $ENTRIES;
    }

    public static InsuranceTypeId valueOf(String str) {
        return (InsuranceTypeId) Enum.valueOf(InsuranceTypeId.class, str);
    }

    public static InsuranceTypeId[] values() {
        return (InsuranceTypeId[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
