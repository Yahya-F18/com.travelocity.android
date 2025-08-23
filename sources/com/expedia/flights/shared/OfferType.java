package com.expedia.flights.shared;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OfferType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/shared/OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD_OFFER", "BARGAIN_FARE_OFFER", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OfferType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OfferType[] $VALUES;
    public static final OfferType STANDARD_OFFER = new OfferType("STANDARD_OFFER", 0);
    public static final OfferType BARGAIN_FARE_OFFER = new OfferType("BARGAIN_FARE_OFFER", 1);

    private static final /* synthetic */ OfferType[] $values() {
        return new OfferType[]{STANDARD_OFFER, BARGAIN_FARE_OFFER};
    }

    static {
        OfferType[] offerTypeArr$values = $values();
        $VALUES = offerTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(offerTypeArr$values);
    }

    private OfferType(String str, int i14) {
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
}
