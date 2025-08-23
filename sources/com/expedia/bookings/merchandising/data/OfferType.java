package com.expedia.bookings.merchandising.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MerchandisingCampaign.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/merchandising/data/OfferType;", "", "string", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getString", "()Ljava/lang/String;", "PRODUCT", "DESTINATION", "BESPOKE", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OfferType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OfferType[] $VALUES;

    @NotNull
    private final String string;
    public static final OfferType PRODUCT = new OfferType("PRODUCT", 0, "Product");
    public static final OfferType DESTINATION = new OfferType("DESTINATION", 1, "Destination");
    public static final OfferType BESPOKE = new OfferType("BESPOKE", 2, "Bespoke");

    private static final /* synthetic */ OfferType[] $values() {
        return new OfferType[]{PRODUCT, DESTINATION, BESPOKE};
    }

    static {
        OfferType[] offerTypeArr$values = $values();
        $VALUES = offerTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(offerTypeArr$values);
    }

    private OfferType(String str, int i14, String str2) {
        this.string = str2;
    }

    @NotNull
    public static EnumEntries<OfferType> getEntries() {
        return $ENTRIES;
    }

    public static OfferType valueOf(String str) {
        return (OfferType) Enum.valueOf(OfferType.class, str);
    }

    public static OfferType[] values() {
        return (OfferType[]) $VALUES.clone();
    }

    @NotNull
    public final String getString() {
        return this.string;
    }
}
