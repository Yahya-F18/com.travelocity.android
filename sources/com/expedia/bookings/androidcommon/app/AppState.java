package com.expedia.bookings.androidcommon.app;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/app/AppState;", "", "<init>", "(Ljava/lang/String;I)V", "RESUMED", "STARTED", "PAUSED", "STOPPED", "CREATED", "isForeground", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppState[] $VALUES;
    public static final AppState RESUMED = new AppState("RESUMED", 0);
    public static final AppState STARTED = new AppState("STARTED", 1);
    public static final AppState PAUSED = new AppState("PAUSED", 2);
    public static final AppState STOPPED = new AppState("STOPPED", 3);
    public static final AppState CREATED = new AppState("CREATED", 4);

    private static final /* synthetic */ AppState[] $values() {
        return new AppState[]{RESUMED, STARTED, PAUSED, STOPPED, CREATED};
    }

    static {
        AppState[] appStateArr$values = $values();
        $VALUES = appStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(appStateArr$values);
    }

    private AppState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AppState> getEntries() {
        return $ENTRIES;
    }

    public static AppState valueOf(String str) {
        return (AppState) Enum.valueOf(AppState.class, str);
    }

    public static AppState[] values() {
        return (AppState[]) $VALUES.clone();
    }

    public final boolean isForeground() {
        return this == STARTED || this == RESUMED;
    }
}
