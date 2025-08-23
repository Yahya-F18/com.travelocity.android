package com.expedia.bookings.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BundleWidgetStep.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/enums/BundleWidgetStep;", "", "<init>", "(Ljava/lang/String;I)V", "Hotel", "FlightOB", "FlightIB", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BundleWidgetStep {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BundleWidgetStep[] $VALUES;
    public static final BundleWidgetStep Hotel = new BundleWidgetStep("Hotel", 0);
    public static final BundleWidgetStep FlightOB = new BundleWidgetStep("FlightOB", 1);
    public static final BundleWidgetStep FlightIB = new BundleWidgetStep("FlightIB", 2);

    private static final /* synthetic */ BundleWidgetStep[] $values() {
        return new BundleWidgetStep[]{Hotel, FlightOB, FlightIB};
    }

    static {
        BundleWidgetStep[] bundleWidgetStepArr$values = $values();
        $VALUES = bundleWidgetStepArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(bundleWidgetStepArr$values);
    }

    private BundleWidgetStep(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BundleWidgetStep> getEntries() {
        return $ENTRIES;
    }

    public static BundleWidgetStep valueOf(String str) {
        return (BundleWidgetStep) Enum.valueOf(BundleWidgetStep.class, str);
    }

    public static BundleWidgetStep[] values() {
        return (BundleWidgetStep[]) $VALUES.clone();
    }
}
