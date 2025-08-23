package com.expedia.packages.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Screen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/data/Screen;", "", "<init>", "(Ljava/lang/String;I)V", "DETAILS", "RESULTS", "DETAILS_ONLY", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class Screen {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Screen[] $VALUES;
    public static final Screen DETAILS = new Screen("DETAILS", 0);
    public static final Screen RESULTS = new Screen("RESULTS", 1);
    public static final Screen DETAILS_ONLY = new Screen("DETAILS_ONLY", 2);

    private static final /* synthetic */ Screen[] $values() {
        return new Screen[]{DETAILS, RESULTS, DETAILS_ONLY};
    }

    static {
        Screen[] screenArr$values = $values();
        $VALUES = screenArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(screenArr$values);
    }

    private Screen(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<Screen> getEntries() {
        return $ENTRIES;
    }

    public static Screen valueOf(String str) {
        return (Screen) Enum.valueOf(Screen.class, str);
    }

    public static Screen[] values() {
        return (Screen[]) $VALUES.clone();
    }
}
