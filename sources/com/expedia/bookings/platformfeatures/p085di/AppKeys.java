package com.expedia.bookings.platformfeatures.p085di;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppKey.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/di/AppKeys;", "", "<init>", "(Ljava/lang/String;I)V", "BRANCH", "APPSFLYER", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppKeys {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppKeys[] $VALUES;
    public static final AppKeys BRANCH = new AppKeys("BRANCH", 0);
    public static final AppKeys APPSFLYER = new AppKeys("APPSFLYER", 1);

    private static final /* synthetic */ AppKeys[] $values() {
        return new AppKeys[]{BRANCH, APPSFLYER};
    }

    static {
        AppKeys[] appKeysArr$values = $values();
        $VALUES = appKeysArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(appKeysArr$values);
    }

    private AppKeys(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AppKeys> getEntries() {
        return $ENTRIES;
    }

    public static AppKeys valueOf(String str) {
        return (AppKeys) Enum.valueOf(AppKeys.class, str);
    }

    public static AppKeys[] values() {
        return (AppKeys[]) $VALUES.clone();
    }
}
