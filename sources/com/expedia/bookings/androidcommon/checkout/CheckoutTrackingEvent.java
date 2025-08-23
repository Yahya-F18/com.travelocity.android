package com.expedia.bookings.androidcommon.checkout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutTrackingEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/CheckoutTrackingEvent;", "", "<init>", "(Ljava/lang/String;I)V", "PURCHASE_SUBMITTED", "BOOKING_FORM_PRESENTED", "ORDER_CONFIRMATION_SUCCEEDED", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CheckoutTrackingEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CheckoutTrackingEvent[] $VALUES;
    public static final CheckoutTrackingEvent PURCHASE_SUBMITTED = new CheckoutTrackingEvent("PURCHASE_SUBMITTED", 0);
    public static final CheckoutTrackingEvent BOOKING_FORM_PRESENTED = new CheckoutTrackingEvent("BOOKING_FORM_PRESENTED", 1);
    public static final CheckoutTrackingEvent ORDER_CONFIRMATION_SUCCEEDED = new CheckoutTrackingEvent("ORDER_CONFIRMATION_SUCCEEDED", 2);

    private static final /* synthetic */ CheckoutTrackingEvent[] $values() {
        return new CheckoutTrackingEvent[]{PURCHASE_SUBMITTED, BOOKING_FORM_PRESENTED, ORDER_CONFIRMATION_SUCCEEDED};
    }

    static {
        CheckoutTrackingEvent[] checkoutTrackingEventArr$values = $values();
        $VALUES = checkoutTrackingEventArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(checkoutTrackingEventArr$values);
    }

    private CheckoutTrackingEvent(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CheckoutTrackingEvent> getEntries() {
        return $ENTRIES;
    }

    public static CheckoutTrackingEvent valueOf(String str) {
        return (CheckoutTrackingEvent) Enum.valueOf(CheckoutTrackingEvent.class, str);
    }

    public static CheckoutTrackingEvent[] values() {
        return (CheckoutTrackingEvent[]) $VALUES.clone();
    }
}
