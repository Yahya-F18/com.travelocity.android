package com.expedia.legacy.data;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlexOWSearchData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexStatus;", "", "<init>", "(Ljava/lang/String;I)V", "IN_PROGRESS", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "TERMINATED", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlexStatus[] $VALUES;
    public static final FlexStatus IN_PROGRESS = new FlexStatus("IN_PROGRESS", 0);
    public static final FlexStatus SUCCESS = new FlexStatus(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1);
    public static final FlexStatus TERMINATED = new FlexStatus("TERMINATED", 2);

    private static final /* synthetic */ FlexStatus[] $values() {
        return new FlexStatus[]{IN_PROGRESS, SUCCESS, TERMINATED};
    }

    static {
        FlexStatus[] flexStatusArr$values = $values();
        $VALUES = flexStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(flexStatusArr$values);
    }

    private FlexStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<FlexStatus> getEntries() {
        return $ENTRIES;
    }

    public static FlexStatus valueOf(String str) {
        return (FlexStatus) Enum.valueOf(FlexStatus.class, str);
    }

    public static FlexStatus[] values() {
        return (FlexStatus[]) $VALUES.clone();
    }
}
