package com.expedia.creditcard.analytics.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CreditCardPillarPageKeyComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/performance/CreditCardPillarPageKeyComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "INELIGIBLE_MESSAGE_BANNER", "COMPARISON_HEADER", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardPillarPageKeyComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CreditCardPillarPageKeyComponentId[] $VALUES;

    @NotNull
    private final String id;
    public static final CreditCardPillarPageKeyComponentId INELIGIBLE_MESSAGE_BANNER = new CreditCardPillarPageKeyComponentId("INELIGIBLE_MESSAGE_BANNER", 0, "ineligible_message_banner");
    public static final CreditCardPillarPageKeyComponentId COMPARISON_HEADER = new CreditCardPillarPageKeyComponentId("COMPARISON_HEADER", 1, "comparison_header");

    private static final /* synthetic */ CreditCardPillarPageKeyComponentId[] $values() {
        return new CreditCardPillarPageKeyComponentId[]{INELIGIBLE_MESSAGE_BANNER, COMPARISON_HEADER};
    }

    static {
        CreditCardPillarPageKeyComponentId[] creditCardPillarPageKeyComponentIdArr$values = $values();
        $VALUES = creditCardPillarPageKeyComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(creditCardPillarPageKeyComponentIdArr$values);
    }

    private CreditCardPillarPageKeyComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<CreditCardPillarPageKeyComponentId> getEntries() {
        return $ENTRIES;
    }

    public static CreditCardPillarPageKeyComponentId valueOf(String str) {
        return (CreditCardPillarPageKeyComponentId) Enum.valueOf(CreditCardPillarPageKeyComponentId.class, str);
    }

    public static CreditCardPillarPageKeyComponentId[] values() {
        return (CreditCardPillarPageKeyComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
