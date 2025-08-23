package com.expedia.bookings.androidcommon.mojo.adapters.link;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MJLinkElement.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mojo/adapters/link/LinkStyle;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD", "LEADING_ICON", "TRAILING_ICON", "INLINE", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LinkStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LinkStyle[] $VALUES;
    public static final LinkStyle STANDARD = new LinkStyle("STANDARD", 0);
    public static final LinkStyle LEADING_ICON = new LinkStyle("LEADING_ICON", 1);
    public static final LinkStyle TRAILING_ICON = new LinkStyle("TRAILING_ICON", 2);
    public static final LinkStyle INLINE = new LinkStyle("INLINE", 3);

    private static final /* synthetic */ LinkStyle[] $values() {
        return new LinkStyle[]{STANDARD, LEADING_ICON, TRAILING_ICON, INLINE};
    }

    static {
        LinkStyle[] linkStyleArr$values = $values();
        $VALUES = linkStyleArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(linkStyleArr$values);
    }

    private LinkStyle(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LinkStyle> getEntries() {
        return $ENTRIES;
    }

    public static LinkStyle valueOf(String str) {
        return (LinkStyle) Enum.valueOf(LinkStyle.class, str);
    }

    public static LinkStyle[] values() {
        return (LinkStyle[]) $VALUES.clone();
    }
}
