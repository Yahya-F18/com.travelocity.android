package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL_COLLECT", "EXPEDIA_COLLECT", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PaymentModel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentModel[] $VALUES;

    @InterfaceC55851c("HOTEL_COLLECT")
    public static final PaymentModel HOTEL_COLLECT = new PaymentModel("HOTEL_COLLECT", 0);

    @InterfaceC55851c("EXPEDIA_COLLECT")
    public static final PaymentModel EXPEDIA_COLLECT = new PaymentModel("EXPEDIA_COLLECT", 1);

    private static final /* synthetic */ PaymentModel[] $values() {
        return new PaymentModel[]{HOTEL_COLLECT, EXPEDIA_COLLECT};
    }

    static {
        PaymentModel[] paymentModelArr$values = $values();
        $VALUES = paymentModelArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(paymentModelArr$values);
    }

    private PaymentModel(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PaymentModel> getEntries() {
        return $ENTRIES;
    }

    public static PaymentModel valueOf(String str) {
        return (PaymentModel) Enum.valueOf(PaymentModel.class, str);
    }

    public static PaymentModel[] values() {
        return (PaymentModel[]) $VALUES.clone();
    }
}
