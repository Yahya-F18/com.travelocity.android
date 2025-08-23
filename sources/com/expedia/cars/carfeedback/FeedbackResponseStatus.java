package com.expedia.cars.carfeedback;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FeedbackResponseStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;", "", "<init>", "(Ljava/lang/String;I)V", "START", "PENDING", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "FAILURE", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackResponseStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeedbackResponseStatus[] $VALUES;
    public static final FeedbackResponseStatus START = new FeedbackResponseStatus("START", 0);
    public static final FeedbackResponseStatus PENDING = new FeedbackResponseStatus("PENDING", 1);
    public static final FeedbackResponseStatus SUCCESS = new FeedbackResponseStatus(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 2);
    public static final FeedbackResponseStatus FAILURE = new FeedbackResponseStatus("FAILURE", 3);

    private static final /* synthetic */ FeedbackResponseStatus[] $values() {
        return new FeedbackResponseStatus[]{START, PENDING, SUCCESS, FAILURE};
    }

    static {
        FeedbackResponseStatus[] feedbackResponseStatusArr$values = $values();
        $VALUES = feedbackResponseStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(feedbackResponseStatusArr$values);
    }

    private FeedbackResponseStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<FeedbackResponseStatus> getEntries() {
        return $ENTRIES;
    }

    public static FeedbackResponseStatus valueOf(String str) {
        return (FeedbackResponseStatus) Enum.valueOf(FeedbackResponseStatus.class, str);
    }

    public static FeedbackResponseStatus[] values() {
        return (FeedbackResponseStatus[]) $VALUES.clone();
    }
}
