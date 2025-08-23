package com.expedia.bookings.apollographql.type;

import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PropertySort.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0081\u0002\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/PropertySort;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "AARP_MEMBER_DISCOUNT", "BEST", "BEST_DEAL", "BUDGET", "DEPARTURE_EARLY_TO_LATE", "DEPARTURE_LATE_TO_EARLY", "DISTANCE", "DURATION_LONG_TO_SHORT", "DURATION_SHORT_TO_LONG", "LUXURY", "MAXIMUM_SAVINGS", "MAXIMUM_SAVINGS_PERCENT", "MEMBER_PRICING", "PACKAGE_SAVINGS", "PRICE_HIGH_TO_LOW", "PRICE_LOW_TO_HIGH", "PRICE_RELEVANT", "PROPERTY_CLASS", "PROPERTY_NAME", "RECOMMENDED", "REVIEW", "REVIEW_COUNT", "REVIEW_PRICE", "REVIEW_RELEVANT", "VACATION_RENTAL", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertySort {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PropertySort[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final PropertySort AARP_MEMBER_DISCOUNT = new PropertySort("AARP_MEMBER_DISCOUNT", 0, "AARP_MEMBER_DISCOUNT");
    public static final PropertySort BEST = new PropertySort("BEST", 1, "BEST");
    public static final PropertySort BEST_DEAL = new PropertySort("BEST_DEAL", 2, "BEST_DEAL");
    public static final PropertySort BUDGET = new PropertySort("BUDGET", 3, "BUDGET");
    public static final PropertySort DEPARTURE_EARLY_TO_LATE = new PropertySort("DEPARTURE_EARLY_TO_LATE", 4, "DEPARTURE_EARLY_TO_LATE");
    public static final PropertySort DEPARTURE_LATE_TO_EARLY = new PropertySort("DEPARTURE_LATE_TO_EARLY", 5, "DEPARTURE_LATE_TO_EARLY");
    public static final PropertySort DISTANCE = new PropertySort("DISTANCE", 6, "DISTANCE");
    public static final PropertySort DURATION_LONG_TO_SHORT = new PropertySort("DURATION_LONG_TO_SHORT", 7, "DURATION_LONG_TO_SHORT");
    public static final PropertySort DURATION_SHORT_TO_LONG = new PropertySort("DURATION_SHORT_TO_LONG", 8, "DURATION_SHORT_TO_LONG");
    public static final PropertySort LUXURY = new PropertySort("LUXURY", 9, "LUXURY");
    public static final PropertySort MAXIMUM_SAVINGS = new PropertySort("MAXIMUM_SAVINGS", 10, "MAXIMUM_SAVINGS");
    public static final PropertySort MAXIMUM_SAVINGS_PERCENT = new PropertySort("MAXIMUM_SAVINGS_PERCENT", 11, "MAXIMUM_SAVINGS_PERCENT");
    public static final PropertySort MEMBER_PRICING = new PropertySort("MEMBER_PRICING", 12, "MEMBER_PRICING");
    public static final PropertySort PACKAGE_SAVINGS = new PropertySort("PACKAGE_SAVINGS", 13, "PACKAGE_SAVINGS");
    public static final PropertySort PRICE_HIGH_TO_LOW = new PropertySort("PRICE_HIGH_TO_LOW", 14, "PRICE_HIGH_TO_LOW");
    public static final PropertySort PRICE_LOW_TO_HIGH = new PropertySort("PRICE_LOW_TO_HIGH", 15, "PRICE_LOW_TO_HIGH");
    public static final PropertySort PRICE_RELEVANT = new PropertySort("PRICE_RELEVANT", 16, "PRICE_RELEVANT");
    public static final PropertySort PROPERTY_CLASS = new PropertySort("PROPERTY_CLASS", 17, "PROPERTY_CLASS");
    public static final PropertySort PROPERTY_NAME = new PropertySort("PROPERTY_NAME", 18, "PROPERTY_NAME");
    public static final PropertySort RECOMMENDED = new PropertySort("RECOMMENDED", 19, "RECOMMENDED");
    public static final PropertySort REVIEW = new PropertySort("REVIEW", 20, "REVIEW");
    public static final PropertySort REVIEW_COUNT = new PropertySort("REVIEW_COUNT", 21, "REVIEW_COUNT");
    public static final PropertySort REVIEW_PRICE = new PropertySort("REVIEW_PRICE", 22, "REVIEW_PRICE");
    public static final PropertySort REVIEW_RELEVANT = new PropertySort("REVIEW_RELEVANT", 23, "REVIEW_RELEVANT");
    public static final PropertySort VACATION_RENTAL = new PropertySort("VACATION_RENTAL", 24, "VACATION_RENTAL");
    public static final PropertySort UNKNOWN__ = new PropertySort("UNKNOWN__", 25, "UNKNOWN__");

    /* compiled from: PropertySort.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/PropertySort$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/PropertySort;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/PropertySort;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/PropertySort;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<PropertySort> getKnownEntries() {
            return C41063f.m123530q(PropertySort.AARP_MEMBER_DISCOUNT, PropertySort.BEST, PropertySort.BEST_DEAL, PropertySort.BUDGET, PropertySort.DEPARTURE_EARLY_TO_LATE, PropertySort.DEPARTURE_LATE_TO_EARLY, PropertySort.DISTANCE, PropertySort.DURATION_LONG_TO_SHORT, PropertySort.DURATION_SHORT_TO_LONG, PropertySort.LUXURY, PropertySort.MAXIMUM_SAVINGS, PropertySort.MAXIMUM_SAVINGS_PERCENT, PropertySort.MEMBER_PRICING, PropertySort.PACKAGE_SAVINGS, PropertySort.PRICE_HIGH_TO_LOW, PropertySort.PRICE_LOW_TO_HIGH, PropertySort.PRICE_RELEVANT, PropertySort.PROPERTY_CLASS, PropertySort.PROPERTY_NAME, PropertySort.RECOMMENDED, PropertySort.REVIEW, PropertySort.REVIEW_COUNT, PropertySort.REVIEW_PRICE, PropertySort.REVIEW_RELEVANT, PropertySort.VACATION_RENTAL);
        }

        @NotNull
        public final C46474g0 getType() {
            return PropertySort.type;
        }

        @Deprecated
        @NotNull
        public final PropertySort[] knownValues() {
            return (PropertySort[]) getKnownEntries().toArray(new PropertySort[0]);
        }

        @NotNull
        public final PropertySort safeValueOf(@NotNull String rawValue) {
            PropertySort next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<PropertySort> it = PropertySort.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            PropertySort propertySort = next;
            return propertySort == null ? PropertySort.UNKNOWN__ : propertySort;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PropertySort[] $values() {
        return new PropertySort[]{AARP_MEMBER_DISCOUNT, BEST, BEST_DEAL, BUDGET, DEPARTURE_EARLY_TO_LATE, DEPARTURE_LATE_TO_EARLY, DISTANCE, DURATION_LONG_TO_SHORT, DURATION_SHORT_TO_LONG, LUXURY, MAXIMUM_SAVINGS, MAXIMUM_SAVINGS_PERCENT, MEMBER_PRICING, PACKAGE_SAVINGS, PRICE_HIGH_TO_LOW, PRICE_LOW_TO_HIGH, PRICE_RELEVANT, PROPERTY_CLASS, PROPERTY_NAME, RECOMMENDED, REVIEW, REVIEW_COUNT, REVIEW_PRICE, REVIEW_RELEVANT, VACATION_RENTAL, UNKNOWN__};
    }

    static {
        PropertySort[] propertySortArr$values = $values();
        $VALUES = propertySortArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(propertySortArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("PropertySort", C41063f.m123530q("AARP_MEMBER_DISCOUNT", "BEST", "BEST_DEAL", "BUDGET", "DEPARTURE_EARLY_TO_LATE", "DEPARTURE_LATE_TO_EARLY", "DISTANCE", "DURATION_LONG_TO_SHORT", "DURATION_SHORT_TO_LONG", "LUXURY", "MAXIMUM_SAVINGS", "MAXIMUM_SAVINGS_PERCENT", "MEMBER_PRICING", "PACKAGE_SAVINGS", "PRICE_HIGH_TO_LOW", "PRICE_LOW_TO_HIGH", "PRICE_RELEVANT", "PROPERTY_CLASS", "PROPERTY_NAME", "RECOMMENDED", "REVIEW", "REVIEW_COUNT", "REVIEW_PRICE", "REVIEW_RELEVANT", "VACATION_RENTAL"));
    }

    private PropertySort(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<PropertySort> getEntries() {
        return $ENTRIES;
    }

    public static PropertySort valueOf(String str) {
        return (PropertySort) Enum.valueOf(PropertySort.class, str);
    }

    public static PropertySort[] values() {
        return (PropertySort[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
