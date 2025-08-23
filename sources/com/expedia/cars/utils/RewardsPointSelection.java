package com.expedia.cars.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/cars/utils/RewardsPointSelection;", "", "<init>", "(Ljava/lang/String;I)V", "APPLY_REWARD_POINTS", "DO_NOT_APPLY_REWARD_POINTS", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RewardsPointSelection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RewardsPointSelection[] $VALUES;
    public static final RewardsPointSelection APPLY_REWARD_POINTS = new RewardsPointSelection("APPLY_REWARD_POINTS", 0);
    public static final RewardsPointSelection DO_NOT_APPLY_REWARD_POINTS = new RewardsPointSelection("DO_NOT_APPLY_REWARD_POINTS", 1);

    private static final /* synthetic */ RewardsPointSelection[] $values() {
        return new RewardsPointSelection[]{APPLY_REWARD_POINTS, DO_NOT_APPLY_REWARD_POINTS};
    }

    static {
        RewardsPointSelection[] rewardsPointSelectionArr$values = $values();
        $VALUES = rewardsPointSelectionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(rewardsPointSelectionArr$values);
    }

    private RewardsPointSelection(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<RewardsPointSelection> getEntries() {
        return $ENTRIES;
    }

    public static RewardsPointSelection valueOf(String str) {
        return (RewardsPointSelection) Enum.valueOf(RewardsPointSelection.class, str);
    }

    public static RewardsPointSelection[] values() {
        return (RewardsPointSelection[]) $VALUES.clone();
    }
}
