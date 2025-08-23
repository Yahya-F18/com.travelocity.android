package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LinkId.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/LinkId;", "", "string", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getString", "()Ljava/lang/String;", "POPUP", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LinkId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LinkId[] $VALUES;
    public static final LinkId POPUP = new LinkId("POPUP", 0, "open_multi_advisory_popup");

    @NotNull
    private final String string;

    private static final /* synthetic */ LinkId[] $values() {
        return new LinkId[]{POPUP};
    }

    static {
        LinkId[] linkIdArr$values = $values();
        $VALUES = linkIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(linkIdArr$values);
    }

    private LinkId(String str, int i14, String str2) {
        this.string = str2;
    }

    @NotNull
    public static EnumEntries<LinkId> getEntries() {
        return $ENTRIES;
    }

    public static LinkId valueOf(String str) {
        return (LinkId) Enum.valueOf(LinkId.class, str);
    }

    public static LinkId[] values() {
        return (LinkId[]) $VALUES.clone();
    }

    @NotNull
    public final String getString() {
        return this.string;
    }
}
