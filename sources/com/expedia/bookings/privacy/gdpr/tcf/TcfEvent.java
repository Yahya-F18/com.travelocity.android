package com.expedia.bookings.privacy.gdpr.tcf;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TcfEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/TcfEvent;", "", "<init>", "(Ljava/lang/String;I)V", "BANNER_CLICKED_ACCEPT_ALL", "BANNER_CLICKED_REJECT_ALL", "PREFERENCE_CENTER_ACCEPT_ALL", "PREFERENCE_CENTER_REJECT_ALL", "PREFERENCE_CENTER_CONFIRM_CHOICES", "ALL_SDK_VIEWS_DISMISSED", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TcfEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TcfEvent[] $VALUES;
    public static final TcfEvent BANNER_CLICKED_ACCEPT_ALL = new TcfEvent("BANNER_CLICKED_ACCEPT_ALL", 0);
    public static final TcfEvent BANNER_CLICKED_REJECT_ALL = new TcfEvent("BANNER_CLICKED_REJECT_ALL", 1);
    public static final TcfEvent PREFERENCE_CENTER_ACCEPT_ALL = new TcfEvent("PREFERENCE_CENTER_ACCEPT_ALL", 2);
    public static final TcfEvent PREFERENCE_CENTER_REJECT_ALL = new TcfEvent("PREFERENCE_CENTER_REJECT_ALL", 3);
    public static final TcfEvent PREFERENCE_CENTER_CONFIRM_CHOICES = new TcfEvent("PREFERENCE_CENTER_CONFIRM_CHOICES", 4);
    public static final TcfEvent ALL_SDK_VIEWS_DISMISSED = new TcfEvent("ALL_SDK_VIEWS_DISMISSED", 5);

    private static final /* synthetic */ TcfEvent[] $values() {
        return new TcfEvent[]{BANNER_CLICKED_ACCEPT_ALL, BANNER_CLICKED_REJECT_ALL, PREFERENCE_CENTER_ACCEPT_ALL, PREFERENCE_CENTER_REJECT_ALL, PREFERENCE_CENTER_CONFIRM_CHOICES, ALL_SDK_VIEWS_DISMISSED};
    }

    static {
        TcfEvent[] tcfEventArr$values = $values();
        $VALUES = tcfEventArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tcfEventArr$values);
    }

    private TcfEvent(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TcfEvent> getEntries() {
        return $ENTRIES;
    }

    public static TcfEvent valueOf(String str) {
        return (TcfEvent) Enum.valueOf(TcfEvent.class, str);
    }

    public static TcfEvent[] values() {
        return (TcfEvent[]) $VALUES.clone();
    }
}
