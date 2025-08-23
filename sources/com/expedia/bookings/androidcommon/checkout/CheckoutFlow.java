package com.expedia.bookings.androidcommon.checkout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutLoggingEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/CheckoutFlow;", "", "<init>", "(Ljava/lang/String;I)V", "PAGE_LOAD", "BOOKING", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CheckoutFlow {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CheckoutFlow[] $VALUES;
    public static final CheckoutFlow PAGE_LOAD = new CheckoutFlow("PAGE_LOAD", 0);
    public static final CheckoutFlow BOOKING = new CheckoutFlow("BOOKING", 1);

    private static final /* synthetic */ CheckoutFlow[] $values() {
        return new CheckoutFlow[]{PAGE_LOAD, BOOKING};
    }

    static {
        CheckoutFlow[] checkoutFlowArr$values = $values();
        $VALUES = checkoutFlowArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(checkoutFlowArr$values);
    }

    private CheckoutFlow(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CheckoutFlow> getEntries() {
        return $ENTRIES;
    }

    public static CheckoutFlow valueOf(String str) {
        return (CheckoutFlow) Enum.valueOf(CheckoutFlow.class, str);
    }

    public static CheckoutFlow[] values() {
        return (CheckoutFlow[]) $VALUES.clone();
    }
}
