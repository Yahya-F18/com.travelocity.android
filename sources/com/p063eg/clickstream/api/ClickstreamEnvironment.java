package com.p063eg.clickstream.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ClickstreamEnvironment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/clickstream/api/ClickstreamEnvironment;", "", "(Ljava/lang/String;I)V", "LAB", "PROD", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ClickstreamEnvironment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClickstreamEnvironment[] $VALUES;
    public static final ClickstreamEnvironment LAB = new ClickstreamEnvironment("LAB", 0);
    public static final ClickstreamEnvironment PROD = new ClickstreamEnvironment("PROD", 1);

    private static final /* synthetic */ ClickstreamEnvironment[] $values() {
        return new ClickstreamEnvironment[]{LAB, PROD};
    }

    static {
        ClickstreamEnvironment[] clickstreamEnvironmentArr$values = $values();
        $VALUES = clickstreamEnvironmentArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(clickstreamEnvironmentArr$values);
    }

    private ClickstreamEnvironment(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ClickstreamEnvironment> getEntries() {
        return $ENTRIES;
    }

    public static ClickstreamEnvironment valueOf(String str) {
        return (ClickstreamEnvironment) Enum.valueOf(ClickstreamEnvironment.class, str);
    }

    public static ClickstreamEnvironment[] values() {
        return (ClickstreamEnvironment[]) $VALUES.clone();
    }
}
