package com.expedia.cars.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/search/ShoppingCriteriaUpdateType;", "", "<init>", "(Ljava/lang/String;I)V", "ADDED", "REMOVED", "UPDATED", "ADD_WITH_UPDATE", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShoppingCriteriaUpdateType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShoppingCriteriaUpdateType[] $VALUES;
    public static final ShoppingCriteriaUpdateType ADDED = new ShoppingCriteriaUpdateType("ADDED", 0);
    public static final ShoppingCriteriaUpdateType REMOVED = new ShoppingCriteriaUpdateType("REMOVED", 1);
    public static final ShoppingCriteriaUpdateType UPDATED = new ShoppingCriteriaUpdateType("UPDATED", 2);
    public static final ShoppingCriteriaUpdateType ADD_WITH_UPDATE = new ShoppingCriteriaUpdateType("ADD_WITH_UPDATE", 3);

    private static final /* synthetic */ ShoppingCriteriaUpdateType[] $values() {
        return new ShoppingCriteriaUpdateType[]{ADDED, REMOVED, UPDATED, ADD_WITH_UPDATE};
    }

    static {
        ShoppingCriteriaUpdateType[] shoppingCriteriaUpdateTypeArr$values = $values();
        $VALUES = shoppingCriteriaUpdateTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(shoppingCriteriaUpdateTypeArr$values);
    }

    private ShoppingCriteriaUpdateType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ShoppingCriteriaUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static ShoppingCriteriaUpdateType valueOf(String str) {
        return (ShoppingCriteriaUpdateType) Enum.valueOf(ShoppingCriteriaUpdateType.class, str);
    }

    public static ShoppingCriteriaUpdateType[] values() {
        return (ShoppingCriteriaUpdateType[]) $VALUES.clone();
    }
}
