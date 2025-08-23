package com.expedia.trips.legacy;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LegacyTripTemplateLoadingState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/trips/legacy/LegacyTripTemplateLoadingState;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "LOADING", "REFRESHING", "LOADED_AND_RENDERED", "ERROR", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegacyTripTemplateLoadingState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LegacyTripTemplateLoadingState[] $VALUES;
    public static final LegacyTripTemplateLoadingState SUCCESS = new LegacyTripTemplateLoadingState(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 0);
    public static final LegacyTripTemplateLoadingState LOADING = new LegacyTripTemplateLoadingState("LOADING", 1);
    public static final LegacyTripTemplateLoadingState REFRESHING = new LegacyTripTemplateLoadingState("REFRESHING", 2);
    public static final LegacyTripTemplateLoadingState LOADED_AND_RENDERED = new LegacyTripTemplateLoadingState("LOADED_AND_RENDERED", 3);
    public static final LegacyTripTemplateLoadingState ERROR = new LegacyTripTemplateLoadingState("ERROR", 4);

    private static final /* synthetic */ LegacyTripTemplateLoadingState[] $values() {
        return new LegacyTripTemplateLoadingState[]{SUCCESS, LOADING, REFRESHING, LOADED_AND_RENDERED, ERROR};
    }

    static {
        LegacyTripTemplateLoadingState[] legacyTripTemplateLoadingStateArr$values = $values();
        $VALUES = legacyTripTemplateLoadingStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(legacyTripTemplateLoadingStateArr$values);
    }

    private LegacyTripTemplateLoadingState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LegacyTripTemplateLoadingState> getEntries() {
        return $ENTRIES;
    }

    public static LegacyTripTemplateLoadingState valueOf(String str) {
        return (LegacyTripTemplateLoadingState) Enum.valueOf(LegacyTripTemplateLoadingState.class, str);
    }

    public static LegacyTripTemplateLoadingState[] values() {
        return (LegacyTripTemplateLoadingState[]) $VALUES.clone();
    }
}
