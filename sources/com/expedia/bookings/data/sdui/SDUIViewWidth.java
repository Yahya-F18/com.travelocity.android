package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIViewWidth.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "", "<init>", "(Ljava/lang/String;I)V", "MATCH_PARENT", "WRAP_CONTENT", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIViewWidth {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIViewWidth[] $VALUES;
    public static final SDUIViewWidth MATCH_PARENT = new SDUIViewWidth("MATCH_PARENT", 0);
    public static final SDUIViewWidth WRAP_CONTENT = new SDUIViewWidth("WRAP_CONTENT", 1);

    private static final /* synthetic */ SDUIViewWidth[] $values() {
        return new SDUIViewWidth[]{MATCH_PARENT, WRAP_CONTENT};
    }

    static {
        SDUIViewWidth[] sDUIViewWidthArr$values = $values();
        $VALUES = sDUIViewWidthArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIViewWidthArr$values);
    }

    private SDUIViewWidth(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUIViewWidth> getEntries() {
        return $ENTRIES;
    }

    public static SDUIViewWidth valueOf(String str) {
        return (SDUIViewWidth) Enum.valueOf(SDUIViewWidth.class, str);
    }

    public static SDUIViewWidth[] values() {
        return (SDUIViewWidth[]) $VALUES.clone();
    }
}
