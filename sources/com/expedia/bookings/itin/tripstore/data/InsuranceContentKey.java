package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceContentKey;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PURCHASE_SUMMARY", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InsuranceContentKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InsuranceContentKey[] $VALUES;
    public static final InsuranceContentKey PURCHASE_SUMMARY = new InsuranceContentKey("PURCHASE_SUMMARY", 0, "itin.insurance.purchaseSummary");

    @NotNull
    private final String value;

    private static final /* synthetic */ InsuranceContentKey[] $values() {
        return new InsuranceContentKey[]{PURCHASE_SUMMARY};
    }

    static {
        InsuranceContentKey[] insuranceContentKeyArr$values = $values();
        $VALUES = insuranceContentKeyArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(insuranceContentKeyArr$values);
    }

    private InsuranceContentKey(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<InsuranceContentKey> getEntries() {
        return $ENTRIES;
    }

    public static InsuranceContentKey valueOf(String str) {
        return (InsuranceContentKey) Enum.valueOf(InsuranceContentKey.class, str);
    }

    public static InsuranceContentKey[] values() {
        return (InsuranceContentKey[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
