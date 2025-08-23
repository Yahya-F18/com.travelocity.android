package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RetrofitError.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/utils/RetrofitError;", "", "<init>", "(Ljava/lang/String;I)V", Constants.NO_INTERNET_ERROR_CODE, "TIMEOUT", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RetrofitError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RetrofitError[] $VALUES;
    public static final RetrofitError NO_INTERNET = new RetrofitError(Constants.NO_INTERNET_ERROR_CODE, 0);
    public static final RetrofitError TIMEOUT = new RetrofitError("TIMEOUT", 1);
    public static final RetrofitError UNKNOWN = new RetrofitError("UNKNOWN", 2);

    private static final /* synthetic */ RetrofitError[] $values() {
        return new RetrofitError[]{NO_INTERNET, TIMEOUT, UNKNOWN};
    }

    static {
        RetrofitError[] retrofitErrorArr$values = $values();
        $VALUES = retrofitErrorArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(retrofitErrorArr$values);
    }

    private RetrofitError(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<RetrofitError> getEntries() {
        return $ENTRIES;
    }

    public static RetrofitError valueOf(String str) {
        return (RetrofitError) Enum.valueOf(RetrofitError.class, str);
    }

    public static RetrofitError[] values() {
        return (RetrofitError[]) $VALUES.clone();
    }
}
