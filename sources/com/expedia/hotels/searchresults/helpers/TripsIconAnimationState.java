package com.expedia.hotels.searchresults.helpers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsIconAnimationUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationState;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "RING_VARIANT_INITIATED", "HEART_VARIANT_INITIATED", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripsIconAnimationState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripsIconAnimationState[] $VALUES;
    public static final TripsIconAnimationState COMPLETED = new TripsIconAnimationState("COMPLETED", 0);
    public static final TripsIconAnimationState RING_VARIANT_INITIATED = new TripsIconAnimationState("RING_VARIANT_INITIATED", 1);
    public static final TripsIconAnimationState HEART_VARIANT_INITIATED = new TripsIconAnimationState("HEART_VARIANT_INITIATED", 2);

    private static final /* synthetic */ TripsIconAnimationState[] $values() {
        return new TripsIconAnimationState[]{COMPLETED, RING_VARIANT_INITIATED, HEART_VARIANT_INITIATED};
    }

    static {
        TripsIconAnimationState[] tripsIconAnimationStateArr$values = $values();
        $VALUES = tripsIconAnimationStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripsIconAnimationStateArr$values);
    }

    private TripsIconAnimationState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripsIconAnimationState> getEntries() {
        return $ENTRIES;
    }

    public static TripsIconAnimationState valueOf(String str) {
        return (TripsIconAnimationState) Enum.valueOf(TripsIconAnimationState.class, str);
    }

    public static TripsIconAnimationState[] values() {
        return (TripsIconAnimationState[]) $VALUES.clone();
    }
}
