package com.expedia.bookings.launch.displaylogic;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/displaylogic/TripState;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PRE", "IN", "POST", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripState[] $VALUES;
    public static final TripState NONE = new TripState(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);
    public static final TripState PRE = new TripState("PRE", 1);

    /* renamed from: IN */
    public static final TripState f48601IN = new TripState("IN", 2);
    public static final TripState POST = new TripState("POST", 3);

    private static final /* synthetic */ TripState[] $values() {
        return new TripState[]{NONE, PRE, f48601IN, POST};
    }

    static {
        TripState[] tripStateArr$values = $values();
        $VALUES = tripStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripStateArr$values);
    }

    private TripState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripState> getEntries() {
        return $ENTRIES;
    }

    public static TripState valueOf(String str) {
        return (TripState) Enum.valueOf(TripState.class, str);
    }

    public static TripState[] values() {
        return (TripState[]) $VALUES.clone();
    }
}
