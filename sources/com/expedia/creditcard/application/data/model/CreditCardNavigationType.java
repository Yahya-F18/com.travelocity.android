package com.expedia.creditcard.application.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CreditCardNavigationType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/creditcard/application/data/model/CreditCardNavigationType;", "", "<init>", "(Ljava/lang/String;I)V", "NATIVE", "WEBVIEW", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardNavigationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CreditCardNavigationType[] $VALUES;
    public static final CreditCardNavigationType NATIVE = new CreditCardNavigationType("NATIVE", 0);
    public static final CreditCardNavigationType WEBVIEW = new CreditCardNavigationType("WEBVIEW", 1);

    private static final /* synthetic */ CreditCardNavigationType[] $values() {
        return new CreditCardNavigationType[]{NATIVE, WEBVIEW};
    }

    static {
        CreditCardNavigationType[] creditCardNavigationTypeArr$values = $values();
        $VALUES = creditCardNavigationTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(creditCardNavigationTypeArr$values);
    }

    private CreditCardNavigationType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CreditCardNavigationType> getEntries() {
        return $ENTRIES;
    }

    public static CreditCardNavigationType valueOf(String str) {
        return (CreditCardNavigationType) Enum.valueOf(CreditCardNavigationType.class, str);
    }

    public static CreditCardNavigationType[] values() {
        return (CreditCardNavigationType[]) $VALUES.clone();
    }
}
