package com.expedia.p125lx.infosite.activityinfo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActivityInfoWidgetType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/ActivityInfoWidgetType;", "", "<init>", "(Ljava/lang/String;I)V", "HIGHLIGHTS", "ABOUT_THE_ACTIVITY", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ActivityInfoWidgetType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActivityInfoWidgetType[] $VALUES;
    public static final ActivityInfoWidgetType HIGHLIGHTS = new ActivityInfoWidgetType("HIGHLIGHTS", 0);
    public static final ActivityInfoWidgetType ABOUT_THE_ACTIVITY = new ActivityInfoWidgetType("ABOUT_THE_ACTIVITY", 1);

    private static final /* synthetic */ ActivityInfoWidgetType[] $values() {
        return new ActivityInfoWidgetType[]{HIGHLIGHTS, ABOUT_THE_ACTIVITY};
    }

    static {
        ActivityInfoWidgetType[] activityInfoWidgetTypeArr$values = $values();
        $VALUES = activityInfoWidgetTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(activityInfoWidgetTypeArr$values);
    }

    private ActivityInfoWidgetType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ActivityInfoWidgetType> getEntries() {
        return $ENTRIES;
    }

    public static ActivityInfoWidgetType valueOf(String str) {
        return (ActivityInfoWidgetType) Enum.valueOf(ActivityInfoWidgetType.class, str);
    }

    public static ActivityInfoWidgetType[] values() {
        return (ActivityInfoWidgetType[]) $VALUES.clone();
    }
}
