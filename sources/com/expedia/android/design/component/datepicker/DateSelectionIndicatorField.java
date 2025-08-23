package com.expedia.android.design.component.datepicker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DateSelector.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "", "<init>", "(Ljava/lang/String;I)V", "START_DATE", "END_DATE", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DateSelectionIndicatorField {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DateSelectionIndicatorField[] $VALUES;
    public static final DateSelectionIndicatorField START_DATE = new DateSelectionIndicatorField("START_DATE", 0);
    public static final DateSelectionIndicatorField END_DATE = new DateSelectionIndicatorField("END_DATE", 1);

    private static final /* synthetic */ DateSelectionIndicatorField[] $values() {
        return new DateSelectionIndicatorField[]{START_DATE, END_DATE};
    }

    static {
        DateSelectionIndicatorField[] dateSelectionIndicatorFieldArr$values = $values();
        $VALUES = dateSelectionIndicatorFieldArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(dateSelectionIndicatorFieldArr$values);
    }

    private DateSelectionIndicatorField(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<DateSelectionIndicatorField> getEntries() {
        return $ENTRIES;
    }

    public static DateSelectionIndicatorField valueOf(String str) {
        return (DateSelectionIndicatorField) Enum.valueOf(DateSelectionIndicatorField.class, str);
    }

    public static DateSelectionIndicatorField[] values() {
        return (DateSelectionIndicatorField[]) $VALUES.clone();
    }
}
