package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppLaunchTypeEvaluator.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/AppLaunchType;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST_LAUNCH", "VERSION_UPDATE", "NORMAL", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppLaunchType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppLaunchType[] $VALUES;
    public static final AppLaunchType FIRST_LAUNCH = new AppLaunchType("FIRST_LAUNCH", 0);
    public static final AppLaunchType VERSION_UPDATE = new AppLaunchType("VERSION_UPDATE", 1);
    public static final AppLaunchType NORMAL = new AppLaunchType("NORMAL", 2);

    private static final /* synthetic */ AppLaunchType[] $values() {
        return new AppLaunchType[]{FIRST_LAUNCH, VERSION_UPDATE, NORMAL};
    }

    static {
        AppLaunchType[] appLaunchTypeArr$values = $values();
        $VALUES = appLaunchTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(appLaunchTypeArr$values);
    }

    private AppLaunchType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AppLaunchType> getEntries() {
        return $ENTRIES;
    }

    public static AppLaunchType valueOf(String str) {
        return (AppLaunchType) Enum.valueOf(AppLaunchType.class, str);
    }

    public static AppLaunchType[] values() {
        return (AppLaunchType[]) $VALUES.clone();
    }
}
