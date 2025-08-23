package com.expedia.bookings.platformfeatures.systemevent;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SystemEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "", "<init>", "(Ljava/lang/String;I)V", "DEBUG", "INFO", "WARN", "ERROR", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SystemEventLogLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SystemEventLogLevel[] $VALUES;
    public static final SystemEventLogLevel DEBUG = new SystemEventLogLevel("DEBUG", 0);
    public static final SystemEventLogLevel INFO = new SystemEventLogLevel("INFO", 1);
    public static final SystemEventLogLevel WARN = new SystemEventLogLevel("WARN", 2);
    public static final SystemEventLogLevel ERROR = new SystemEventLogLevel("ERROR", 3);

    private static final /* synthetic */ SystemEventLogLevel[] $values() {
        return new SystemEventLogLevel[]{DEBUG, INFO, WARN, ERROR};
    }

    static {
        SystemEventLogLevel[] systemEventLogLevelArr$values = $values();
        $VALUES = systemEventLogLevelArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(systemEventLogLevelArr$values);
    }

    private SystemEventLogLevel(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SystemEventLogLevel> getEntries() {
        return $ENTRIES;
    }

    public static SystemEventLogLevel valueOf(String str) {
        return (SystemEventLogLevel) Enum.valueOf(SystemEventLogLevel.class, str);
    }

    public static SystemEventLogLevel[] values() {
        return (SystemEventLogLevel[]) $VALUES.clone();
    }
}
