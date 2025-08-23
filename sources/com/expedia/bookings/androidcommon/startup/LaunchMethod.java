package com.expedia.bookings.androidcommon.startup;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LaunchMethod.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/LaunchMethod;", "", "<init>", "(Ljava/lang/String;I)V", "MANUAL", "NOTIFICATION", "DEEPLINK", "SHORTCUT", "WIDGET", "OTHER", "UNKNOWN", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LaunchMethod {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LaunchMethod[] $VALUES;
    public static final LaunchMethod MANUAL = new LaunchMethod("MANUAL", 0);
    public static final LaunchMethod NOTIFICATION = new LaunchMethod("NOTIFICATION", 1);
    public static final LaunchMethod DEEPLINK = new LaunchMethod("DEEPLINK", 2);
    public static final LaunchMethod SHORTCUT = new LaunchMethod("SHORTCUT", 3);
    public static final LaunchMethod WIDGET = new LaunchMethod("WIDGET", 4);
    public static final LaunchMethod OTHER = new LaunchMethod("OTHER", 5);
    public static final LaunchMethod UNKNOWN = new LaunchMethod("UNKNOWN", 6);

    private static final /* synthetic */ LaunchMethod[] $values() {
        return new LaunchMethod[]{MANUAL, NOTIFICATION, DEEPLINK, SHORTCUT, WIDGET, OTHER, UNKNOWN};
    }

    static {
        LaunchMethod[] launchMethodArr$values = $values();
        $VALUES = launchMethodArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(launchMethodArr$values);
    }

    private LaunchMethod(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LaunchMethod> getEntries() {
        return $ENTRIES;
    }

    public static LaunchMethod valueOf(String str) {
        return (LaunchMethod) Enum.valueOf(LaunchMethod.class, str);
    }

    public static LaunchMethod[] values() {
        return (LaunchMethod[]) $VALUES.clone();
    }
}
