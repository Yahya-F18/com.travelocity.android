package com.expedia.cars.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/search/CarsErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "FIELD_ERROR", "RESET_FILTER", "CHANGE_SEARCH", "PACKAGE_INPUT_ERROR", "UNKNOWN", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsErrorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CarsErrorType[] $VALUES;
    public static final CarsErrorType FIELD_ERROR = new CarsErrorType("FIELD_ERROR", 0);
    public static final CarsErrorType RESET_FILTER = new CarsErrorType("RESET_FILTER", 1);
    public static final CarsErrorType CHANGE_SEARCH = new CarsErrorType("CHANGE_SEARCH", 2);
    public static final CarsErrorType PACKAGE_INPUT_ERROR = new CarsErrorType("PACKAGE_INPUT_ERROR", 3);
    public static final CarsErrorType UNKNOWN = new CarsErrorType("UNKNOWN", 4);

    private static final /* synthetic */ CarsErrorType[] $values() {
        return new CarsErrorType[]{FIELD_ERROR, RESET_FILTER, CHANGE_SEARCH, PACKAGE_INPUT_ERROR, UNKNOWN};
    }

    static {
        CarsErrorType[] carsErrorTypeArr$values = $values();
        $VALUES = carsErrorTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(carsErrorTypeArr$values);
    }

    private CarsErrorType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CarsErrorType> getEntries() {
        return $ENTRIES;
    }

    public static CarsErrorType valueOf(String str) {
        return (CarsErrorType) Enum.valueOf(CarsErrorType.class, str);
    }

    public static CarsErrorType[] values() {
        return (CarsErrorType[]) $VALUES.clone();
    }
}
