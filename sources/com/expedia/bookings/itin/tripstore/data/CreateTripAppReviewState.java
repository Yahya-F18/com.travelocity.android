package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CreateTripAppReviewState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CreateTripAppReviewState;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_SEEN", "SHOULD_BE_DISPLAYED", "NOT_TO_BE_DISPLAYED", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreateTripAppReviewState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CreateTripAppReviewState[] $VALUES;
    public static final CreateTripAppReviewState NOT_SEEN = new CreateTripAppReviewState("NOT_SEEN", 0);
    public static final CreateTripAppReviewState SHOULD_BE_DISPLAYED = new CreateTripAppReviewState("SHOULD_BE_DISPLAYED", 1);
    public static final CreateTripAppReviewState NOT_TO_BE_DISPLAYED = new CreateTripAppReviewState("NOT_TO_BE_DISPLAYED", 2);

    private static final /* synthetic */ CreateTripAppReviewState[] $values() {
        return new CreateTripAppReviewState[]{NOT_SEEN, SHOULD_BE_DISPLAYED, NOT_TO_BE_DISPLAYED};
    }

    static {
        CreateTripAppReviewState[] createTripAppReviewStateArr$values = $values();
        $VALUES = createTripAppReviewStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(createTripAppReviewStateArr$values);
    }

    private CreateTripAppReviewState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CreateTripAppReviewState> getEntries() {
        return $ENTRIES;
    }

    public static CreateTripAppReviewState valueOf(String str) {
        return (CreateTripAppReviewState) Enum.valueOf(CreateTripAppReviewState.class, str);
    }

    public static CreateTripAppReviewState[] values() {
        return (CreateTripAppReviewState[]) $VALUES.clone();
    }
}
