package com.expedia.p125lx.infosite.expandableinfo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ExpandableInfoWidgetType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfoWidgetType;", "", "<init>", "(Ljava/lang/String;I)V", "INCLUSION", "EXCLUSION", "KNOW_BEFORE_YOU_BOOK", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ExpandableInfoWidgetType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExpandableInfoWidgetType[] $VALUES;
    public static final ExpandableInfoWidgetType INCLUSION = new ExpandableInfoWidgetType("INCLUSION", 0);
    public static final ExpandableInfoWidgetType EXCLUSION = new ExpandableInfoWidgetType("EXCLUSION", 1);
    public static final ExpandableInfoWidgetType KNOW_BEFORE_YOU_BOOK = new ExpandableInfoWidgetType("KNOW_BEFORE_YOU_BOOK", 2);

    private static final /* synthetic */ ExpandableInfoWidgetType[] $values() {
        return new ExpandableInfoWidgetType[]{INCLUSION, EXCLUSION, KNOW_BEFORE_YOU_BOOK};
    }

    static {
        ExpandableInfoWidgetType[] expandableInfoWidgetTypeArr$values = $values();
        $VALUES = expandableInfoWidgetTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(expandableInfoWidgetTypeArr$values);
    }

    private ExpandableInfoWidgetType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ExpandableInfoWidgetType> getEntries() {
        return $ENTRIES;
    }

    public static ExpandableInfoWidgetType valueOf(String str) {
        return (ExpandableInfoWidgetType) Enum.valueOf(ExpandableInfoWidgetType.class, str);
    }

    public static ExpandableInfoWidgetType[] values() {
        return (ExpandableInfoWidgetType[]) $VALUES.clone();
    }
}
