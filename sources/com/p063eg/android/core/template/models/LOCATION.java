package com.p063eg.android.core.template.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ErrorCause.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/android/core/template/models/LOCATION;", "", "<init>", "(Ljava/lang/String;I)V", "HEADER", "PATH", "QUERY", "BODY", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class LOCATION {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LOCATION[] $VALUES;
    public static final LOCATION HEADER = new LOCATION("HEADER", 0);
    public static final LOCATION PATH = new LOCATION("PATH", 1);
    public static final LOCATION QUERY = new LOCATION("QUERY", 2);
    public static final LOCATION BODY = new LOCATION("BODY", 3);

    private static final /* synthetic */ LOCATION[] $values() {
        return new LOCATION[]{HEADER, PATH, QUERY, BODY};
    }

    static {
        LOCATION[] locationArr$values = $values();
        $VALUES = locationArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(locationArr$values);
    }

    private LOCATION(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LOCATION> getEntries() {
        return $ENTRIES;
    }

    public static LOCATION valueOf(String str) {
        return (LOCATION) Enum.valueOf(LOCATION.class, str);
    }

    public static LOCATION[] values() {
        return (LOCATION[]) $VALUES.clone();
    }
}
