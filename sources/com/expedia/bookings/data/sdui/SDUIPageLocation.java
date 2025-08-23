package com.expedia.bookings.data.sdui;

import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.cars.utils.OfferCardTestingTags;
import com.expedia.p148vm.UniversalLoginViewModelImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIPageLocation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPageLocation;", "", "<init>", "(Ljava/lang/String;I)V", "CHECKOUT", "CHECKOUT_ERROR", ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, "DETAILS", "ENTRY", OfferCardTestingTags.FEATURES, "PAYMENT_ERROR", "POST_BOOKING", "SEARCH_RESULTS", UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, "USER", "INSURANCE_DETAILS", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIPageLocation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIPageLocation[] $VALUES;
    public static final SDUIPageLocation CHECKOUT = new SDUIPageLocation("CHECKOUT", 0);
    public static final SDUIPageLocation CHECKOUT_ERROR = new SDUIPageLocation("CHECKOUT_ERROR", 1);
    public static final SDUIPageLocation CONFIRMATION = new SDUIPageLocation(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 2);
    public static final SDUIPageLocation DETAILS = new SDUIPageLocation("DETAILS", 3);
    public static final SDUIPageLocation ENTRY = new SDUIPageLocation("ENTRY", 4);
    public static final SDUIPageLocation FEATURES = new SDUIPageLocation(OfferCardTestingTags.FEATURES, 5);
    public static final SDUIPageLocation PAYMENT_ERROR = new SDUIPageLocation("PAYMENT_ERROR", 6);
    public static final SDUIPageLocation POST_BOOKING = new SDUIPageLocation("POST_BOOKING", 7);
    public static final SDUIPageLocation SEARCH_RESULTS = new SDUIPageLocation("SEARCH_RESULTS", 8);
    public static final SDUIPageLocation SYSTEM = new SDUIPageLocation(UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, 9);
    public static final SDUIPageLocation USER = new SDUIPageLocation("USER", 10);
    public static final SDUIPageLocation INSURANCE_DETAILS = new SDUIPageLocation("INSURANCE_DETAILS", 11);
    public static final SDUIPageLocation UNKNOWN = new SDUIPageLocation("UNKNOWN", 12);

    private static final /* synthetic */ SDUIPageLocation[] $values() {
        return new SDUIPageLocation[]{CHECKOUT, CHECKOUT_ERROR, CONFIRMATION, DETAILS, ENTRY, FEATURES, PAYMENT_ERROR, POST_BOOKING, SEARCH_RESULTS, SYSTEM, USER, INSURANCE_DETAILS, UNKNOWN};
    }

    static {
        SDUIPageLocation[] sDUIPageLocationArr$values = $values();
        $VALUES = sDUIPageLocationArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIPageLocationArr$values);
    }

    private SDUIPageLocation(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUIPageLocation> getEntries() {
        return $ENTRIES;
    }

    public static SDUIPageLocation valueOf(String str) {
        return (SDUIPageLocation) Enum.valueOf(SDUIPageLocation.class, str);
    }

    public static SDUIPageLocation[] values() {
        return (SDUIPageLocation[]) $VALUES.clone();
    }
}
