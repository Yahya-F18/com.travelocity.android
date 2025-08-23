package com.expedia.analytics.clickstream;

import com.p063eg.clickstream.schema_v5.android_application.PageProductLine;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/analytics/clickstream/ClickstreamConstants;", "", "<init>", "()V", "Companion", "PageLineV4", "PageLineV5", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ClickstreamConstants {

    @NotNull
    public static final String ACCOUNT_CATEGORY = "account";

    @NotNull
    public static final String BOOKING_CATEGORY = "booking";

    @NotNull
    public static final String BOOKING_CONFIRMATION_PAGE = "Booking Confirmation";

    @NotNull
    public static final String BOOKING_FORM_PAGE = "Booking Form";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String HOME_PAGE = "Home";

    @NotNull
    public static final String LANDING_CATEGORY = "landing";

    @NotNull
    public static final String LOB_LAUNCH_PAGE = "Line of Business Launch";

    @NotNull
    public static final String PRODUCT_CATEGORY = "product";

    @NotNull
    public static final String PRODUCT_DETAILS_PAGE = "Product Details";

    @NotNull
    public static final String SEARCH_CATEGORY = "search";

    @NotNull
    public static final String SEARCH_PROPERTY_CARD_CATEGORY = "search_property_card";

    @NotNull
    public static final String SEARCH_RESULTS_DATED_PAGE_DETAILED = "Search Results Lodging Dated";

    @NotNull
    public static final String SEARCH_RESULTS_MAP_DATED_PAGE_DETAILED = "Search Results Map Lodging Dated";

    @NotNull
    public static final String SEARCH_RESULTS_MAP_PACKAGE_PAGE_DETAILED = "Search Results MAP FH Package Hotel";

    @NotNull
    public static final String SEARCH_RESULTS_PACKAGE_PAGE_DETAILED = "Search Results FH Package Hotel";

    @NotNull
    public static final String SEARCH_RESULTS_PAGE = "Search Results";

    @NotNull
    public static final String TRIPS_CATEGORY = "trips";

    /* compiled from: ClickstreamConstants.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/analytics/clickstream/ClickstreamConstants$Companion;", "", "<init>", "()V", "ACCOUNT_CATEGORY", "", "BOOKING_CATEGORY", "LANDING_CATEGORY", "PRODUCT_CATEGORY", "SEARCH_CATEGORY", "TRIPS_CATEGORY", "SEARCH_PROPERTY_CARD_CATEGORY", "BOOKING_FORM_PAGE", "BOOKING_CONFIRMATION_PAGE", "HOME_PAGE", "LOB_LAUNCH_PAGE", "PRODUCT_DETAILS_PAGE", "SEARCH_RESULTS_PAGE", "SEARCH_RESULTS_DATED_PAGE_DETAILED", "SEARCH_RESULTS_MAP_DATED_PAGE_DETAILED", "SEARCH_RESULTS_PACKAGE_PAGE_DETAILED", "SEARCH_RESULTS_MAP_PACKAGE_PAGE_DETAILED", "getPageProductLineV5", "Lcom/eg/clickstream/schema_v5/android_application/PageProductLine;", "productLine", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PageProductLine getPageProductLineV5(String productLine) {
            if (productLine == null) {
                return null;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = productLine.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = "Lodging".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase2)) {
                return PageProductLine.Lodging;
            }
            String lowerCase3 = "Package".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase3)) {
                return PageProductLine.Package;
            }
            String lowerCase4 = "Flight".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase4)) {
                return PageProductLine.Flight;
            }
            String lowerCase5 = "Activity".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase5)) {
                return PageProductLine.Activity;
            }
            String lowerCase6 = "Car".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase6)) {
                return PageProductLine.Car;
            }
            String lowerCase7 = "Cruise".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase7)) {
                return PageProductLine.Cruise;
            }
            String lowerCase8 = "GroundTransportation".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase8)) {
                return PageProductLine.GroundTransportation;
            }
            String lowerCase9 = "Insurance".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase9)) {
                return PageProductLine.Insurance;
            }
            String lowerCase10 = "Rail".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase10)) {
                return PageProductLine.Rail;
            }
            return null;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ClickstreamConstants.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/clickstream/ClickstreamConstants$PageLineV4;", "", "pageProductLine", "Lcom/eg/clickstream/schema_v4/android_application/PageProductLine;", "<init>", "(Ljava/lang/String;ILcom/eg/clickstream/schema_v4/android_application/PageProductLine;)V", "getPageProductLine", "()Lcom/eg/clickstream/schema_v4/android_application/PageProductLine;", "Activity", "Car", "Cruise", "Flight", "GroundTransportation", "Insurance", "Package", "Lodging", "Rail", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PageLineV4 {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PageLineV4[] $VALUES;

        @NotNull
        private final com.p063eg.clickstream.schema_v4.android_application.PageProductLine pageProductLine;
        public static final PageLineV4 Activity = new PageLineV4("Activity", 0, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Activity);
        public static final PageLineV4 Car = new PageLineV4("Car", 1, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Car);
        public static final PageLineV4 Cruise = new PageLineV4("Cruise", 2, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Cruise);
        public static final PageLineV4 Flight = new PageLineV4("Flight", 3, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Flight);
        public static final PageLineV4 GroundTransportation = new PageLineV4("GroundTransportation", 4, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.GroundTransportation);
        public static final PageLineV4 Insurance = new PageLineV4("Insurance", 5, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Insurance);
        public static final PageLineV4 Package = new PageLineV4("Package", 6, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Package);
        public static final PageLineV4 Lodging = new PageLineV4("Lodging", 7, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Lodging);
        public static final PageLineV4 Rail = new PageLineV4("Rail", 8, com.p063eg.clickstream.schema_v4.android_application.PageProductLine.Rail);

        private static final /* synthetic */ PageLineV4[] $values() {
            return new PageLineV4[]{Activity, Car, Cruise, Flight, GroundTransportation, Insurance, Package, Lodging, Rail};
        }

        static {
            PageLineV4[] pageLineV4Arr$values = $values();
            $VALUES = pageLineV4Arr$values;
            $ENTRIES = EnumEntriesKt.m123683a(pageLineV4Arr$values);
        }

        private PageLineV4(String str, int i14, com.p063eg.clickstream.schema_v4.android_application.PageProductLine pageProductLine) {
            this.pageProductLine = pageProductLine;
        }

        @NotNull
        public static EnumEntries<PageLineV4> getEntries() {
            return $ENTRIES;
        }

        public static PageLineV4 valueOf(String str) {
            return (PageLineV4) Enum.valueOf(PageLineV4.class, str);
        }

        public static PageLineV4[] values() {
            return (PageLineV4[]) $VALUES.clone();
        }

        @NotNull
        public final com.p063eg.clickstream.schema_v4.android_application.PageProductLine getPageProductLine() {
            return this.pageProductLine;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ClickstreamConstants.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/clickstream/ClickstreamConstants$PageLineV5;", "", "pageProductLine", "Lcom/eg/clickstream/schema_v5/android_application/PageProductLine;", "<init>", "(Ljava/lang/String;ILcom/eg/clickstream/schema_v5/android_application/PageProductLine;)V", "getPageProductLine", "()Lcom/eg/clickstream/schema_v5/android_application/PageProductLine;", "Activity", "Car", "Cruise", "Flight", "GroundTransportation", "Insurance", "Package", "Lodging", "Rail", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PageLineV5 {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PageLineV5[] $VALUES;

        @NotNull
        private final PageProductLine pageProductLine;
        public static final PageLineV5 Activity = new PageLineV5("Activity", 0, PageProductLine.Activity);
        public static final PageLineV5 Car = new PageLineV5("Car", 1, PageProductLine.Car);
        public static final PageLineV5 Cruise = new PageLineV5("Cruise", 2, PageProductLine.Cruise);
        public static final PageLineV5 Flight = new PageLineV5("Flight", 3, PageProductLine.Flight);
        public static final PageLineV5 GroundTransportation = new PageLineV5("GroundTransportation", 4, PageProductLine.GroundTransportation);
        public static final PageLineV5 Insurance = new PageLineV5("Insurance", 5, PageProductLine.Insurance);
        public static final PageLineV5 Package = new PageLineV5("Package", 6, PageProductLine.Package);
        public static final PageLineV5 Lodging = new PageLineV5("Lodging", 7, PageProductLine.Lodging);
        public static final PageLineV5 Rail = new PageLineV5("Rail", 8, PageProductLine.Rail);

        private static final /* synthetic */ PageLineV5[] $values() {
            return new PageLineV5[]{Activity, Car, Cruise, Flight, GroundTransportation, Insurance, Package, Lodging, Rail};
        }

        static {
            PageLineV5[] pageLineV5Arr$values = $values();
            $VALUES = pageLineV5Arr$values;
            $ENTRIES = EnumEntriesKt.m123683a(pageLineV5Arr$values);
        }

        private PageLineV5(String str, int i14, PageProductLine pageProductLine) {
            this.pageProductLine = pageProductLine;
        }

        @NotNull
        public static EnumEntries<PageLineV5> getEntries() {
            return $ENTRIES;
        }

        public static PageLineV5 valueOf(String str) {
            return (PageLineV5) Enum.valueOf(PageLineV5.class, str);
        }

        public static PageLineV5[] values() {
            return (PageLineV5[]) $VALUES.clone();
        }

        @NotNull
        public final PageProductLine getPageProductLine() {
            return this.pageProductLine;
        }
    }
}
