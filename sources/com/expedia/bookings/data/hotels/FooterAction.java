package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FooterAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/FooterAction;", "", "<init>", "(Ljava/lang/String;I)V", "OPEN", "EXTERNAL_LINK", "DATEPICKER", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FooterAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FooterAction[] $VALUES;
    public static final FooterAction OPEN = new FooterAction("OPEN", 0);
    public static final FooterAction EXTERNAL_LINK = new FooterAction("EXTERNAL_LINK", 1);
    public static final FooterAction DATEPICKER = new FooterAction("DATEPICKER", 2);

    private static final /* synthetic */ FooterAction[] $values() {
        return new FooterAction[]{OPEN, EXTERNAL_LINK, DATEPICKER};
    }

    static {
        FooterAction[] footerActionArr$values = $values();
        $VALUES = footerActionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(footerActionArr$values);
    }

    private FooterAction(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<FooterAction> getEntries() {
        return $ENTRIES;
    }

    public static FooterAction valueOf(String str) {
        return (FooterAction) Enum.valueOf(FooterAction.class, str);
    }

    public static FooterAction[] values() {
        return (FooterAction[]) $VALUES.clone();
    }
}
