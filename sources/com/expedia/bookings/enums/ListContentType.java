package com.expedia.bookings.enums;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ListContentType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/enums/ListContentType;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.DEFAULT, "BULLETS", "NUMBERS", "ICON", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ListContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ListContentType[] $VALUES;
    public static final ListContentType DEFAULT = new ListContentType(OneKeyLoyaltyFragment.DEFAULT, 0);
    public static final ListContentType BULLETS = new ListContentType("BULLETS", 1);
    public static final ListContentType NUMBERS = new ListContentType("NUMBERS", 2);
    public static final ListContentType ICON = new ListContentType("ICON", 3);

    private static final /* synthetic */ ListContentType[] $values() {
        return new ListContentType[]{DEFAULT, BULLETS, NUMBERS, ICON};
    }

    static {
        ListContentType[] listContentTypeArr$values = $values();
        $VALUES = listContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(listContentTypeArr$values);
    }

    private ListContentType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ListContentType> getEntries() {
        return $ENTRIES;
    }

    public static ListContentType valueOf(String str) {
        return (ListContentType) Enum.valueOf(ListContentType.class, str);
    }

    public static ListContentType[] values() {
        return (ListContentType[]) $VALUES.clone();
    }
}
