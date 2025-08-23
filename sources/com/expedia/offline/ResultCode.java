package com.expedia.offline;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ResultCode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/offline/ResultCode;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "FAILURE", "RETRY", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ResultCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ResultCode[] $VALUES;
    public static final ResultCode SUCCESS = new ResultCode(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 0);
    public static final ResultCode FAILURE = new ResultCode("FAILURE", 1);
    public static final ResultCode RETRY = new ResultCode("RETRY", 2);

    private static final /* synthetic */ ResultCode[] $values() {
        return new ResultCode[]{SUCCESS, FAILURE, RETRY};
    }

    static {
        ResultCode[] resultCodeArr$values = $values();
        $VALUES = resultCodeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(resultCodeArr$values);
    }

    private ResultCode(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ResultCode> getEntries() {
        return $ENTRIES;
    }

    public static ResultCode valueOf(String str) {
        return (ResultCode) Enum.valueOf(ResultCode.class, str);
    }

    public static ResultCode[] values() {
        return (ResultCode[]) $VALUES.clone();
    }
}
