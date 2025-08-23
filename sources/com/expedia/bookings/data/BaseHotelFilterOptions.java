package com.expedia.bookings.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.SelectedValueInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseHotelFilterOptions.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0007\b&\u0018\u0000 &2\u00020\u0001:\u0004#$%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190 H&J\b\u0010!\u001a\u00020\fH&J\u0006\u0010\"\u001a\u00020\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/BaseHotelFilterOptions;", "", "<init>", "()V", "filterStarRatings", "", "", "getFilterStarRatings", "()Ljava/util/List;", "setFilterStarRatings", "(Ljava/util/List;)V", "filterVipOnly", "", "getFilterVipOnly", "()Z", "setFilterVipOnly", "(Z)V", "userSort", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "getUserSort", "()Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "setUserSort", "(Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;)V", Constants.HOTEL_FILTER_AMENITIES_KEY, "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "getAmenities", "()Ljava/util/HashSet;", "setAmenities", "(Ljava/util/HashSet;)V", "getFiltersQueryMap", "", "isEmpty", "isNotEmpty", "SortType", "Selections", "Amenities", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseHotelFilterOptions {

    @NotNull
    public static final String SEARCH_CRITERIA_IS_INVALIDATE_DATE_KEY = "isInvalidatedDate";
    private boolean filterVipOnly;
    private SortType userSort;

    @NotNull
    private List<Integer> filterStarRatings = C41063f.m123527n();

    @NotNull
    private HashSet<String> amenities = new HashSet<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BaseHotelFilterOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/BaseHotelFilterOptions$Amenities;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "PETS", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Amenities {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Amenities[] $VALUES;
        public static final Amenities PETS = new Amenities("PETS", 0, 17);
        private final int id;

        private static final /* synthetic */ Amenities[] $values() {
            return new Amenities[]{PETS};
        }

        static {
            Amenities[] amenitiesArr$values = $values();
            $VALUES = amenitiesArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(amenitiesArr$values);
        }

        private Amenities(String str, int i14, int i15) {
            this.id = i15;
        }

        @NotNull
        public static EnumEntries<Amenities> getEntries() {
            return $ENTRIES;
        }

        public static Amenities valueOf(String str) {
            return (Amenities) Enum.valueOf(Amenities.class, str);
        }

        public static Amenities[] values() {
            return (Amenities[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BaseHotelFilterOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/BaseHotelFilterOptions$Selections;", "", "Lmd0/t93;", "item", "<init>", "(Ljava/lang/String;ILmd0/t93;)V", "Lmd0/t93;", "getItem", "()Lmd0/t93;", "HOUSE_RULES_GROUP_PETS_ALLOWED", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Selections {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Selections[] $VALUES;
        public static final Selections HOUSE_RULES_GROUP_PETS_ALLOWED = new Selections("HOUSE_RULES_GROUP_PETS_ALLOWED", 0, new SelectedValueInput("house_rules_group", "pets_allowed"));

        @NotNull
        private final SelectedValueInput item;

        private static final /* synthetic */ Selections[] $values() {
            return new Selections[]{HOUSE_RULES_GROUP_PETS_ALLOWED};
        }

        static {
            Selections[] selectionsArr$values = $values();
            $VALUES = selectionsArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(selectionsArr$values);
        }

        private Selections(String str, int i14, SelectedValueInput selectedValueInput) {
            this.item = selectedValueInput;
        }

        @NotNull
        public static EnumEntries<Selections> getEntries() {
            return $ENTRIES;
        }

        public static Selections valueOf(String str) {
            return (Selections) Enum.valueOf(Selections.class, str);
        }

        public static Selections[] values() {
            return (Selections[]) $VALUES.clone();
        }

        @NotNull
        public final SelectedValueInput getItem() {
            return this.item;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BaseHotelFilterOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "", "sortName", "", "packageSortName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getSortName", "()Ljava/lang/String;", "getPackageSortName", "EXPERT_PICKS", "STARS", "PRICE", "REVIEWS", "DISTANCE", "MOBILE_DEALS", "PACKAGE_SAVINGS", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SortType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SortType[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        @NotNull
        private final String packageSortName;

        @NotNull
        private final String sortName;
        public static final SortType EXPERT_PICKS = new SortType("EXPERT_PICKS", 0, "ExpertPicks", "FEATURED");
        public static final SortType STARS = new SortType("STARS", 1, "StarRatingDesc", "");
        public static final SortType PRICE = new SortType("PRICE", 2, "PriceAsc", "PRICE_ASCENDING");
        public static final SortType REVIEWS = new SortType("REVIEWS", 3, "Reviews", "REVIEWS");
        public static final SortType DISTANCE = new SortType("DISTANCE", 4, "Distance", "");
        public static final SortType MOBILE_DEALS = new SortType("MOBILE_DEALS", 5, "Deals", "");
        public static final SortType PACKAGE_SAVINGS = new SortType("PACKAGE_SAVINGS", 6, "", "PACKAGE_SAVINGS");

        /* compiled from: BaseHotelFilterOptions.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType$Companion;", "", "<init>", "()V", "fromDeeplinkString", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "sortString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final SortType fromDeeplinkString(String sortString) {
                String lowerCase;
                if (sortString != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    lowerCase = sortString.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (lowerCase == null) {
                    return null;
                }
                switch (lowerCase.hashCode()) {
                    case -938102371:
                        if (!lowerCase.equals("rating")) {
                            return null;
                        }
                        break;
                    case -934348968:
                        if (!lowerCase.equals(Navigation.NAV_CUSTOMER_RECOMMENDATION)) {
                            return null;
                        }
                        break;
                    case -121228462:
                        if (lowerCase.equals("discounts")) {
                            return SortType.MOBILE_DEALS;
                        }
                        return null;
                    case 95457671:
                        if (lowerCase.equals(Constants.COMMSCENTER_EXPLORE_DEALS_ENDPOINT)) {
                            return SortType.MOBILE_DEALS;
                        }
                        return null;
                    case 106934601:
                        if (lowerCase.equals(AppsFlyerConstants.PRICE)) {
                            return SortType.PRICE;
                        }
                        return null;
                    case 1437916763:
                        if (lowerCase.equals("recommended")) {
                            return SortType.EXPERT_PICKS;
                        }
                        return null;
                    case 1998855541:
                        if (!lowerCase.equals("guestrating")) {
                            return null;
                        }
                        break;
                    default:
                        return null;
                }
                return SortType.REVIEWS;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ SortType[] $values() {
            return new SortType[]{EXPERT_PICKS, STARS, PRICE, REVIEWS, DISTANCE, MOBILE_DEALS, PACKAGE_SAVINGS};
        }

        static {
            SortType[] sortTypeArr$values = $values();
            $VALUES = sortTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(sortTypeArr$values);
            INSTANCE = new Companion(null);
        }

        private SortType(String str, int i14, String str2, String str3) {
            this.sortName = str2;
            this.packageSortName = str3;
        }

        @NotNull
        public static EnumEntries<SortType> getEntries() {
            return $ENTRIES;
        }

        public static SortType valueOf(String str) {
            return (SortType) Enum.valueOf(SortType.class, str);
        }

        public static SortType[] values() {
            return (SortType[]) $VALUES.clone();
        }

        @NotNull
        public final String getPackageSortName() {
            return this.packageSortName;
        }

        @NotNull
        public final String getSortName() {
            return this.sortName;
        }
    }

    @NotNull
    public final HashSet<String> getAmenities() {
        return this.amenities;
    }

    @NotNull
    public final List<Integer> getFilterStarRatings() {
        return this.filterStarRatings;
    }

    public final boolean getFilterVipOnly() {
        return this.filterVipOnly;
    }

    @NotNull
    public abstract Map<String, String> getFiltersQueryMap();

    public final SortType getUserSort() {
        return this.userSort;
    }

    public abstract boolean isEmpty();

    public final boolean isNotEmpty() {
        return !isEmpty();
    }

    public final void setAmenities(@NotNull HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.amenities = hashSet;
    }

    public final void setFilterStarRatings(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.filterStarRatings = list;
    }

    public final void setFilterVipOnly(boolean z14) {
        this.filterVipOnly = z14;
    }

    public final void setUserSort(SortType sortType) {
        this.userSort = sortType;
    }
}
