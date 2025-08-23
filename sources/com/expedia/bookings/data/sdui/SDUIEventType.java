package com.expedia.bookings.data.sdui;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIEventType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIEventType[] $VALUES;
    public static final SDUIEventType CLICK = new SDUIEventType(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, 0, "click");
    public static final SDUIEventType IMPRESSION = new SDUIEventType(MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, 1, "impression");
    public static final SDUIEventType UNKNOWN = new SDUIEventType("UNKNOWN", 2, "unknown");

    @NotNull
    private final String value;

    private static final /* synthetic */ SDUIEventType[] $values() {
        return new SDUIEventType[]{CLICK, IMPRESSION, UNKNOWN};
    }

    static {
        SDUIEventType[] sDUIEventTypeArr$values = $values();
        $VALUES = sDUIEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIEventTypeArr$values);
    }

    private SDUIEventType(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<SDUIEventType> getEntries() {
        return $ENTRIES;
    }

    public static SDUIEventType valueOf(String str) {
        return (SDUIEventType) Enum.valueOf(SDUIEventType.class, str);
    }

    public static SDUIEventType[] values() {
        return (SDUIEventType[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
