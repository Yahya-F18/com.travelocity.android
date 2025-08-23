package com.salesforce.marketingcloud.sfmcsdk.components.logging;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Logger.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/components/logging/LogLevel;", "", "(Ljava/lang/String;I)V", "DEBUG", "WARN", "ERROR", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class LogLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LogLevel[] $VALUES;
    public static final LogLevel DEBUG = new LogLevel("DEBUG", 0);
    public static final LogLevel WARN = new LogLevel("WARN", 1);
    public static final LogLevel ERROR = new LogLevel("ERROR", 2);
    public static final LogLevel NONE = new LogLevel(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 3);

    private static final /* synthetic */ LogLevel[] $values() {
        return new LogLevel[]{DEBUG, WARN, ERROR, NONE};
    }

    static {
        LogLevel[] logLevelArr$values = $values();
        $VALUES = logLevelArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(logLevelArr$values);
    }

    private LogLevel(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LogLevel> getEntries() {
        return $ENTRIES;
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }
}
