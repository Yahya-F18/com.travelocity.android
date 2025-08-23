package com.expedia.bookings.data.sdui.element;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIButton.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/ButtonSize;", "", "<init>", "(Ljava/lang/String;I)V", "SMALL", "MEDIUM", "LARGE", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ButtonSize {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ButtonSize[] $VALUES;
    public static final ButtonSize SMALL = new ButtonSize("SMALL", 0);
    public static final ButtonSize MEDIUM = new ButtonSize("MEDIUM", 1);
    public static final ButtonSize LARGE = new ButtonSize("LARGE", 2);

    private static final /* synthetic */ ButtonSize[] $values() {
        return new ButtonSize[]{SMALL, MEDIUM, LARGE};
    }

    static {
        ButtonSize[] buttonSizeArr$values = $values();
        $VALUES = buttonSizeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(buttonSizeArr$values);
    }

    private ButtonSize(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ButtonSize> getEntries() {
        return $ENTRIES;
    }

    public static ButtonSize valueOf(String str) {
        return (ButtonSize) Enum.valueOf(ButtonSize.class, str);
    }

    public static ButtonSize[] values() {
        return (ButtonSize[]) $VALUES.clone();
    }
}
