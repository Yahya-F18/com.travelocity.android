package com.expedia.bookings.data.payment;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoyaltyInformation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/payment/LoyaltyEarnInfoType;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "POINTS", "MONEY", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyEarnInfoType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoyaltyEarnInfoType[] $VALUES;
    public static final LoyaltyEarnInfoType NONE = new LoyaltyEarnInfoType(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);
    public static final LoyaltyEarnInfoType POINTS = new LoyaltyEarnInfoType("POINTS", 1);
    public static final LoyaltyEarnInfoType MONEY = new LoyaltyEarnInfoType("MONEY", 2);

    private static final /* synthetic */ LoyaltyEarnInfoType[] $values() {
        return new LoyaltyEarnInfoType[]{NONE, POINTS, MONEY};
    }

    static {
        LoyaltyEarnInfoType[] loyaltyEarnInfoTypeArr$values = $values();
        $VALUES = loyaltyEarnInfoTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(loyaltyEarnInfoTypeArr$values);
    }

    private LoyaltyEarnInfoType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LoyaltyEarnInfoType> getEntries() {
        return $ENTRIES;
    }

    public static LoyaltyEarnInfoType valueOf(String str) {
        return (LoyaltyEarnInfoType) Enum.valueOf(LoyaltyEarnInfoType.class, str);
    }

    public static LoyaltyEarnInfoType[] values() {
        return (LoyaltyEarnInfoType[]) $VALUES.clone();
    }
}
