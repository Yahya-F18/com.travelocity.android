package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripAssistanceConsentBody.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/ShareConsent;", "", "<init>", "(Ljava/lang/String;I)V", "OPT_IN", "OPT_OUT", "NOT_SEEN", "isSeen", "", "isNotSeen", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ShareConsent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareConsent[] $VALUES;
    public static final ShareConsent OPT_IN = new ShareConsent("OPT_IN", 0);
    public static final ShareConsent OPT_OUT = new ShareConsent("OPT_OUT", 1);
    public static final ShareConsent NOT_SEEN = new ShareConsent("NOT_SEEN", 2);

    private static final /* synthetic */ ShareConsent[] $values() {
        return new ShareConsent[]{OPT_IN, OPT_OUT, NOT_SEEN};
    }

    static {
        ShareConsent[] shareConsentArr$values = $values();
        $VALUES = shareConsentArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(shareConsentArr$values);
    }

    private ShareConsent(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ShareConsent> getEntries() {
        return $ENTRIES;
    }

    public static ShareConsent valueOf(String str) {
        return (ShareConsent) Enum.valueOf(ShareConsent.class, str);
    }

    public static ShareConsent[] values() {
        return (ShareConsent[]) $VALUES.clone();
    }

    public final boolean isNotSeen() {
        return this == NOT_SEEN;
    }

    public final boolean isSeen() {
        return this == OPT_IN || this == OPT_OUT;
    }
}
