package com.expedia.wallet.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PaymentNetwork.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/wallet/models/PaymentNetwork;", "", "<init>", "(Ljava/lang/String;I)V", "VISA", "AMEX", "DISCOVER", "MASTERCARD", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PaymentNetwork {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentNetwork[] $VALUES;
    public static final PaymentNetwork VISA = new PaymentNetwork("VISA", 0);
    public static final PaymentNetwork AMEX = new PaymentNetwork("AMEX", 1);
    public static final PaymentNetwork DISCOVER = new PaymentNetwork("DISCOVER", 2);
    public static final PaymentNetwork MASTERCARD = new PaymentNetwork("MASTERCARD", 3);

    private static final /* synthetic */ PaymentNetwork[] $values() {
        return new PaymentNetwork[]{VISA, AMEX, DISCOVER, MASTERCARD};
    }

    static {
        PaymentNetwork[] paymentNetworkArr$values = $values();
        $VALUES = paymentNetworkArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(paymentNetworkArr$values);
    }

    private PaymentNetwork(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PaymentNetwork> getEntries() {
        return $ENTRIES;
    }

    public static PaymentNetwork valueOf(String str) {
        return (PaymentNetwork) Enum.valueOf(PaymentNetwork.class, str);
    }

    public static PaymentNetwork[] values() {
        return (PaymentNetwork[]) $VALUES.clone();
    }
}
