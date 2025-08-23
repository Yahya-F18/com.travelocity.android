package com.expedia.analytics.legacy.uisprime;

import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants;", "", "<init>", "()V", "UISPrimeProductType", "UISPrimeEvents", "UISPrimeFunnelLocationType", "UISPrimeInventoryType", "UISPrimeBookingType", "UISPrimeTransactionStatus", "UISPrimeMultiItemProductType", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISConstants {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UISConstants.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeBookingType;", "", "<init>", "(Ljava/lang/String;I)V", "STANDALONE", PackagesConstants.UDP_LOB, "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UISPrimeBookingType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UISPrimeBookingType[] $VALUES;
        public static final UISPrimeBookingType STANDALONE = new UISPrimeBookingType("STANDALONE", 0);
        public static final UISPrimeBookingType PACKAGE = new UISPrimeBookingType(PackagesConstants.UDP_LOB, 1);

        private static final /* synthetic */ UISPrimeBookingType[] $values() {
            return new UISPrimeBookingType[]{STANDALONE, PACKAGE};
        }

        static {
            UISPrimeBookingType[] uISPrimeBookingTypeArr$values = $values();
            $VALUES = uISPrimeBookingTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(uISPrimeBookingTypeArr$values);
        }

        private UISPrimeBookingType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<UISPrimeBookingType> getEntries() {
            return $ENTRIES;
        }

        public static UISPrimeBookingType valueOf(String str) {
            return (UISPrimeBookingType) Enum.valueOf(UISPrimeBookingType.class, str);
        }

        public static UISPrimeBookingType[] values() {
            return (UISPrimeBookingType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UISConstants.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeEvents;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "PURCHASE", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UISPrimeEvents {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UISPrimeEvents[] $VALUES;
        public static final UISPrimeEvents PURCHASE = new UISPrimeEvents("PURCHASE", 0, "Purchase");

        @NotNull
        private final String type;

        private static final /* synthetic */ UISPrimeEvents[] $values() {
            return new UISPrimeEvents[]{PURCHASE};
        }

        static {
            UISPrimeEvents[] uISPrimeEventsArr$values = $values();
            $VALUES = uISPrimeEventsArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(uISPrimeEventsArr$values);
        }

        private UISPrimeEvents(String str, int i14, String str2) {
            this.type = str2;
        }

        @NotNull
        public static EnumEntries<UISPrimeEvents> getEntries() {
            return $ENTRIES;
        }

        public static UISPrimeEvents valueOf(String str) {
            return (UISPrimeEvents) Enum.valueOf(UISPrimeEvents.class, str);
        }

        public static UISPrimeEvents[] values() {
            return (UISPrimeEvents[]) $VALUES.clone();
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UISConstants.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeFunnelLocationType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SEARCH", "DETAILS", ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UISPrimeFunnelLocationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UISPrimeFunnelLocationType[] $VALUES;
        private final int value;
        public static final UISPrimeFunnelLocationType SEARCH = new UISPrimeFunnelLocationType("SEARCH", 0, 20);
        public static final UISPrimeFunnelLocationType DETAILS = new UISPrimeFunnelLocationType("DETAILS", 1, 30);
        public static final UISPrimeFunnelLocationType CONFIRMATION = new UISPrimeFunnelLocationType(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 2, 70);

        private static final /* synthetic */ UISPrimeFunnelLocationType[] $values() {
            return new UISPrimeFunnelLocationType[]{SEARCH, DETAILS, CONFIRMATION};
        }

        static {
            UISPrimeFunnelLocationType[] uISPrimeFunnelLocationTypeArr$values = $values();
            $VALUES = uISPrimeFunnelLocationTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(uISPrimeFunnelLocationTypeArr$values);
        }

        private UISPrimeFunnelLocationType(String str, int i14, int i15) {
            this.value = i15;
        }

        @NotNull
        public static EnumEntries<UISPrimeFunnelLocationType> getEntries() {
            return $ENTRIES;
        }

        public static UISPrimeFunnelLocationType valueOf(String str) {
            return (UISPrimeFunnelLocationType) Enum.valueOf(UISPrimeFunnelLocationType.class, str);
        }

        public static UISPrimeFunnelLocationType[] values() {
            return (UISPrimeFunnelLocationType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UISConstants.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeInventoryType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "DIRECT_AGENCY", "AGENCY", "MERCHANT", "UNKNOWN", "MIXED", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UISPrimeInventoryType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UISPrimeInventoryType[] $VALUES;

        @NotNull
        private final String type;
        public static final UISPrimeInventoryType DIRECT_AGENCY = new UISPrimeInventoryType("DIRECT_AGENCY", 0, "DIRECTAGENCYDEPOSIT");
        public static final UISPrimeInventoryType AGENCY = new UISPrimeInventoryType("AGENCY", 1, "AGENCY");
        public static final UISPrimeInventoryType MERCHANT = new UISPrimeInventoryType("MERCHANT", 2, "MERCHANT");
        public static final UISPrimeInventoryType UNKNOWN = new UISPrimeInventoryType("UNKNOWN", 3, "");
        public static final UISPrimeInventoryType MIXED = new UISPrimeInventoryType("MIXED", 4, "MIXED");

        private static final /* synthetic */ UISPrimeInventoryType[] $values() {
            return new UISPrimeInventoryType[]{DIRECT_AGENCY, AGENCY, MERCHANT, UNKNOWN, MIXED};
        }

        static {
            UISPrimeInventoryType[] uISPrimeInventoryTypeArr$values = $values();
            $VALUES = uISPrimeInventoryTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(uISPrimeInventoryTypeArr$values);
        }

        private UISPrimeInventoryType(String str, int i14, String str2) {
            this.type = str2;
        }

        @NotNull
        public static EnumEntries<UISPrimeInventoryType> getEntries() {
            return $ENTRIES;
        }

        public static UISPrimeInventoryType valueOf(String str) {
            return (UISPrimeInventoryType) Enum.valueOf(UISPrimeInventoryType.class, str);
        }

        public static UISPrimeInventoryType[] values() {
            return (UISPrimeInventoryType[]) $VALUES.clone();
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UISConstants.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeMultiItemProductType;", "", "<init>", "(Ljava/lang/String;I)V", "FH", "FC", PackagesConstants.UDP_PAGE_ID, "FHC", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UISPrimeMultiItemProductType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UISPrimeMultiItemProductType[] $VALUES;

        /* renamed from: FH */
        public static final UISPrimeMultiItemProductType f46672FH = new UISPrimeMultiItemProductType("FH", 0);

        /* renamed from: FC */
        public static final UISPrimeMultiItemProductType f46671FC = new UISPrimeMultiItemProductType("FC", 1);

        /* renamed from: HC */
        public static final UISPrimeMultiItemProductType f46673HC = new UISPrimeMultiItemProductType(PackagesConstants.UDP_PAGE_ID, 2);
        public static final UISPrimeMultiItemProductType FHC = new UISPrimeMultiItemProductType("FHC", 3);

        private static final /* synthetic */ UISPrimeMultiItemProductType[] $values() {
            return new UISPrimeMultiItemProductType[]{f46672FH, f46671FC, f46673HC, FHC};
        }

        static {
            UISPrimeMultiItemProductType[] uISPrimeMultiItemProductTypeArr$values = $values();
            $VALUES = uISPrimeMultiItemProductTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(uISPrimeMultiItemProductTypeArr$values);
        }

        private UISPrimeMultiItemProductType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<UISPrimeMultiItemProductType> getEntries() {
            return $ENTRIES;
        }

        public static UISPrimeMultiItemProductType valueOf(String str) {
            return (UISPrimeMultiItemProductType) Enum.valueOf(UISPrimeMultiItemProductType.class, str);
        }

        public static UISPrimeMultiItemProductType[] values() {
            return (UISPrimeMultiItemProductType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UISConstants.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeProductType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "HOTELS", "ACTIVITY", "FLIGHTS", Constants.PACKAGES_LOB_SURVEY, Analytics.CARS_LOB, "UNKNOWN", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UISPrimeProductType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UISPrimeProductType[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        @NotNull
        private final String value;
        public static final UISPrimeProductType HOTELS = new UISPrimeProductType("HOTELS", 0, "H");
        public static final UISPrimeProductType ACTIVITY = new UISPrimeProductType("ACTIVITY", 1, "A");
        public static final UISPrimeProductType FLIGHTS = new UISPrimeProductType("FLIGHTS", 2, "F");
        public static final UISPrimeProductType PACKAGES = new UISPrimeProductType(Constants.PACKAGES_LOB_SURVEY, 3, "P");
        public static final UISPrimeProductType CARS = new UISPrimeProductType(Analytics.CARS_LOB, 4, "C");
        public static final UISPrimeProductType UNKNOWN = new UISPrimeProductType("UNKNOWN", 5, "");

        /* compiled from: UISConstants.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeProductType$Companion;", "", "<init>", "()V", "fromLob", "Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeProductType;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {

            /* compiled from: UISConstants.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LineOfBusiness.values().length];
                    try {
                        iArr[LineOfBusiness.HOTELS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LineOfBusiness.FLIGHTS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[LineOfBusiness.CARS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[LineOfBusiness.PACKAGES.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final UISPrimeProductType fromLob(@NotNull LineOfBusiness lob) {
                Intrinsics.checkNotNullParameter(lob, "lob");
                int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
                return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? UISPrimeProductType.UNKNOWN : UISPrimeProductType.PACKAGES : UISPrimeProductType.CARS : UISPrimeProductType.FLIGHTS : UISPrimeProductType.HOTELS;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ UISPrimeProductType[] $values() {
            return new UISPrimeProductType[]{HOTELS, ACTIVITY, FLIGHTS, PACKAGES, CARS, UNKNOWN};
        }

        static {
            UISPrimeProductType[] uISPrimeProductTypeArr$values = $values();
            $VALUES = uISPrimeProductTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(uISPrimeProductTypeArr$values);
            INSTANCE = new Companion(null);
        }

        private UISPrimeProductType(String str, int i14, String str2) {
            this.value = str2;
        }

        @NotNull
        public static EnumEntries<UISPrimeProductType> getEntries() {
            return $ENTRIES;
        }

        public static UISPrimeProductType valueOf(String str) {
            return (UISPrimeProductType) Enum.valueOf(UISPrimeProductType.class, str);
        }

        public static UISPrimeProductType[] values() {
            return (UISPrimeProductType[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UISConstants.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeTransactionStatus;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UISPrimeTransactionStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UISPrimeTransactionStatus[] $VALUES;
        public static final UISPrimeTransactionStatus SUCCESS = new UISPrimeTransactionStatus(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 0);

        private static final /* synthetic */ UISPrimeTransactionStatus[] $values() {
            return new UISPrimeTransactionStatus[]{SUCCESS};
        }

        static {
            UISPrimeTransactionStatus[] uISPrimeTransactionStatusArr$values = $values();
            $VALUES = uISPrimeTransactionStatusArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(uISPrimeTransactionStatusArr$values);
        }

        private UISPrimeTransactionStatus(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<UISPrimeTransactionStatus> getEntries() {
            return $ENTRIES;
        }

        public static UISPrimeTransactionStatus valueOf(String str) {
            return (UISPrimeTransactionStatus) Enum.valueOf(UISPrimeTransactionStatus.class, str);
        }

        public static UISPrimeTransactionStatus[] values() {
            return (UISPrimeTransactionStatus[]) $VALUES.clone();
        }
    }
}
