package com.expedia.bookings.data.sdui.element;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIButton.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/ButtonWidth;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "FULL", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ButtonWidth {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ButtonWidth[] $VALUES;
    public static final ButtonWidth NORMAL = new ButtonWidth("NORMAL", 0);
    public static final ButtonWidth FULL = new ButtonWidth("FULL", 1);

    private static final /* synthetic */ ButtonWidth[] $values() {
        return new ButtonWidth[]{NORMAL, FULL};
    }

    static {
        ButtonWidth[] buttonWidthArr$values = $values();
        $VALUES = buttonWidthArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(buttonWidthArr$values);
    }

    private ButtonWidth(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ButtonWidth> getEntries() {
        return $ENTRIES;
    }

    public static ButtonWidth valueOf(String str) {
        return (ButtonWidth) Enum.valueOf(ButtonWidth.class, str);
    }

    public static ButtonWidth[] values() {
        return (ButtonWidth[]) $VALUES.clone();
    }
}
