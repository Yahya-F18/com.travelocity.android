package com.expedia.cars.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "", "<init>", "(Ljava/lang/String;I)V", "POLICY_WITH_WHITE_BACKGROUND", "POLICY_WITH_GREY_BACKGROUND", "NO_POLICY", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsKeyRentalPolicy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CarsKeyRentalPolicy[] $VALUES;
    public static final CarsKeyRentalPolicy POLICY_WITH_WHITE_BACKGROUND = new CarsKeyRentalPolicy("POLICY_WITH_WHITE_BACKGROUND", 0);
    public static final CarsKeyRentalPolicy POLICY_WITH_GREY_BACKGROUND = new CarsKeyRentalPolicy("POLICY_WITH_GREY_BACKGROUND", 1);
    public static final CarsKeyRentalPolicy NO_POLICY = new CarsKeyRentalPolicy("NO_POLICY", 2);

    private static final /* synthetic */ CarsKeyRentalPolicy[] $values() {
        return new CarsKeyRentalPolicy[]{POLICY_WITH_WHITE_BACKGROUND, POLICY_WITH_GREY_BACKGROUND, NO_POLICY};
    }

    static {
        CarsKeyRentalPolicy[] carsKeyRentalPolicyArr$values = $values();
        $VALUES = carsKeyRentalPolicyArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(carsKeyRentalPolicyArr$values);
    }

    private CarsKeyRentalPolicy(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CarsKeyRentalPolicy> getEntries() {
        return $ENTRIES;
    }

    public static CarsKeyRentalPolicy valueOf(String str) {
        return (CarsKeyRentalPolicy) Enum.valueOf(CarsKeyRentalPolicy.class, str);
    }

    public static CarsKeyRentalPolicy[] values() {
        return (CarsKeyRentalPolicy[]) $VALUES.clone();
    }
}
