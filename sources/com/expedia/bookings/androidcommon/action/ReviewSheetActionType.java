package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewSheetAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/ReviewSheetActionType;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSE", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ReviewSheetActionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReviewSheetActionType[] $VALUES;
    public static final ReviewSheetActionType CLOSE = new ReviewSheetActionType("CLOSE", 0);

    private static final /* synthetic */ ReviewSheetActionType[] $values() {
        return new ReviewSheetActionType[]{CLOSE};
    }

    static {
        ReviewSheetActionType[] reviewSheetActionTypeArr$values = $values();
        $VALUES = reviewSheetActionTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(reviewSheetActionTypeArr$values);
    }

    private ReviewSheetActionType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ReviewSheetActionType> getEntries() {
        return $ENTRIES;
    }

    public static ReviewSheetActionType valueOf(String str) {
        return (ReviewSheetActionType) Enum.valueOf(ReviewSheetActionType.class, str);
    }

    public static ReviewSheetActionType[] values() {
        return (ReviewSheetActionType[]) $VALUES.clone();
    }
}
