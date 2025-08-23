package com.expedia.bookings.data.sdui.profile;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/HeadingStyle;", "", "<init>", "(Ljava/lang/String;I)V", "H1", "H2", "H3", "H4", "H5", "H6", "H7", "H8", "UNKNOWN__", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HeadingStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HeadingStyle[] $VALUES;

    /* renamed from: H1 */
    public static final HeadingStyle f48314H1 = new HeadingStyle("H1", 0);

    /* renamed from: H2 */
    public static final HeadingStyle f48315H2 = new HeadingStyle("H2", 1);

    /* renamed from: H3 */
    public static final HeadingStyle f48316H3 = new HeadingStyle("H3", 2);

    /* renamed from: H4 */
    public static final HeadingStyle f48317H4 = new HeadingStyle("H4", 3);

    /* renamed from: H5 */
    public static final HeadingStyle f48318H5 = new HeadingStyle("H5", 4);

    /* renamed from: H6 */
    public static final HeadingStyle f48319H6 = new HeadingStyle("H6", 5);

    /* renamed from: H7 */
    public static final HeadingStyle f48320H7 = new HeadingStyle("H7", 6);

    /* renamed from: H8 */
    public static final HeadingStyle f48321H8 = new HeadingStyle("H8", 7);
    public static final HeadingStyle UNKNOWN__ = new HeadingStyle("UNKNOWN__", 8);

    private static final /* synthetic */ HeadingStyle[] $values() {
        return new HeadingStyle[]{f48314H1, f48315H2, f48316H3, f48317H4, f48318H5, f48319H6, f48320H7, f48321H8, UNKNOWN__};
    }

    static {
        HeadingStyle[] headingStyleArr$values = $values();
        $VALUES = headingStyleArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(headingStyleArr$values);
    }

    private HeadingStyle(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<HeadingStyle> getEntries() {
        return $ENTRIES;
    }

    public static HeadingStyle valueOf(String str) {
        return (HeadingStyle) Enum.valueOf(HeadingStyle.class, str);
    }

    public static HeadingStyle[] values() {
        return (HeadingStyle[]) $VALUES.clone();
    }
}
