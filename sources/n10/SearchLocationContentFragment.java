package n10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import ke.UIPrimaryFloatingActionButtonFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: SearchLocationContentFragment.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001d!\u0017\u001b\u0019B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%¨\u0006&"}, m122960d2 = {"Ln10/t;", "Lma/m0;", "Ln10/t$b;", Constants.DEEPLINK_CATEGORIES_KEY, "Ln10/t$c;", "clearInput", "Ln10/t$d;", "close", "Ln10/t$e;", "currentLocation", "<init>", "(Ln10/t$b;Ln10/t$c;Ln10/t$d;Ln10/t$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ln10/t$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln10/t$b;", "e", "Ln10/t$c;", "b", "()Ln10/t$c;", PhoneLaunchActivity.TAG, "Ln10/t$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln10/t$d;", "g", "Ln10/t$e;", "()Ln10/t$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n10.t, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchLocationContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Categories categories;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClearInput clearInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Close close;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CurrentLocation currentLocation;

    /* compiled from: SearchLocationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln10/t$a;", "", "", "__typename", "Lq10/u1;", "searchFormClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lq10/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/u1;", "()Lq10/u1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n10.t$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;

        public Analytics(@NotNull String __typename, @NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchFormClientSideAnalyticsFragment, "searchFormClientSideAnalyticsFragment");
            this.__typename = __typename;
            this.searchFormClientSideAnalyticsFragment = searchFormClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchFormClientSideAnalyticsFragment getSearchFormClientSideAnalyticsFragment() {
            return this.searchFormClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.searchFormClientSideAnalyticsFragment, analytics.searchFormClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", searchFormClientSideAnalyticsFragment=" + this.searchFormClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: SearchLocationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b!\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\"\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b#\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b$\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b%\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b&\u0010\u0013R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b'\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b(\u0010\u0013¨\u0006)"}, m122960d2 = {"Ln10/t$b;", "", "", PlaceTypes.ADDRESS, PlaceTypes.AIRPORT, "alternate", "attraction", "city", "history", Constants.PRODUCT_HOTEL, "metroStation", "nearby", "popular", "trainStation", "trending", "trendingSearch", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n10.t$b, reason: from toString */
    public static final /* data */ class Categories {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String address;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String airport;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String alternate;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String attraction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String city;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String history;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String hotel;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String metroStation;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final String nearby;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final String popular;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final String trainStation;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final String trending;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final String trendingSearch;

        public Categories(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
            this.address = str;
            this.airport = str2;
            this.alternate = str3;
            this.attraction = str4;
            this.city = str5;
            this.history = str6;
            this.hotel = str7;
            this.metroStation = str8;
            this.nearby = str9;
            this.popular = str10;
            this.trainStation = str11;
            this.trending = str12;
            this.trendingSearch = str13;
        }

        /* renamed from: a, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        /* renamed from: b, reason: from getter */
        public final String getAirport() {
            return this.airport;
        }

        /* renamed from: c, reason: from getter */
        public final String getAlternate() {
            return this.alternate;
        }

        /* renamed from: d, reason: from getter */
        public final String getAttraction() {
            return this.attraction;
        }

        /* renamed from: e, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Categories)) {
                return false;
            }
            Categories categories = (Categories) other;
            return Intrinsics.m123810e(this.address, categories.address) && Intrinsics.m123810e(this.airport, categories.airport) && Intrinsics.m123810e(this.alternate, categories.alternate) && Intrinsics.m123810e(this.attraction, categories.attraction) && Intrinsics.m123810e(this.city, categories.city) && Intrinsics.m123810e(this.history, categories.history) && Intrinsics.m123810e(this.hotel, categories.hotel) && Intrinsics.m123810e(this.metroStation, categories.metroStation) && Intrinsics.m123810e(this.nearby, categories.nearby) && Intrinsics.m123810e(this.popular, categories.popular) && Intrinsics.m123810e(this.trainStation, categories.trainStation) && Intrinsics.m123810e(this.trending, categories.trending) && Intrinsics.m123810e(this.trendingSearch, categories.trendingSearch);
        }

        /* renamed from: f, reason: from getter */
        public final String getHistory() {
            return this.history;
        }

        /* renamed from: g, reason: from getter */
        public final String getHotel() {
            return this.hotel;
        }

        /* renamed from: h, reason: from getter */
        public final String getMetroStation() {
            return this.metroStation;
        }

        public int hashCode() {
            String str = this.address;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.airport;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.alternate;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.attraction;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.city;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.history;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.hotel;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.metroStation;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.nearby;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.popular;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.trainStation;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.trending;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.trendingSearch;
            return iHashCode12 + (str13 != null ? str13.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final String getNearby() {
            return this.nearby;
        }

        /* renamed from: j, reason: from getter */
        public final String getPopular() {
            return this.popular;
        }

        /* renamed from: k, reason: from getter */
        public final String getTrainStation() {
            return this.trainStation;
        }

        /* renamed from: l, reason: from getter */
        public final String getTrending() {
            return this.trending;
        }

        /* renamed from: m, reason: from getter */
        public final String getTrendingSearch() {
            return this.trendingSearch;
        }

        @NotNull
        public String toString() {
            return "Categories(address=" + this.address + ", airport=" + this.airport + ", alternate=" + this.alternate + ", attraction=" + this.attraction + ", city=" + this.city + ", history=" + this.history + ", hotel=" + this.hotel + ", metroStation=" + this.metroStation + ", nearby=" + this.nearby + ", popular=" + this.popular + ", trainStation=" + this.trainStation + ", trending=" + this.trending + ", trendingSearch=" + this.trendingSearch + ")";
        }
    }

    /* compiled from: SearchLocationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln10/t$c;", "", "", "__typename", "Lke/y2;", "uIPrimaryFloatingActionButtonFragment", "<init>", "(Ljava/lang/String;Lke/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/y2;", "()Lke/y2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n10.t$c, reason: from toString */
    public static final /* data */ class ClearInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIPrimaryFloatingActionButtonFragment uIPrimaryFloatingActionButtonFragment;

        public ClearInput(@NotNull String __typename, @NotNull UIPrimaryFloatingActionButtonFragment uIPrimaryFloatingActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIPrimaryFloatingActionButtonFragment, "uIPrimaryFloatingActionButtonFragment");
            this.__typename = __typename;
            this.uIPrimaryFloatingActionButtonFragment = uIPrimaryFloatingActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIPrimaryFloatingActionButtonFragment getUIPrimaryFloatingActionButtonFragment() {
            return this.uIPrimaryFloatingActionButtonFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClearInput)) {
                return false;
            }
            ClearInput clearInput = (ClearInput) other;
            return Intrinsics.m123810e(this.__typename, clearInput.__typename) && Intrinsics.m123810e(this.uIPrimaryFloatingActionButtonFragment, clearInput.uIPrimaryFloatingActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIPrimaryFloatingActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClearInput(__typename=" + this.__typename + ", uIPrimaryFloatingActionButtonFragment=" + this.uIPrimaryFloatingActionButtonFragment + ")";
        }
    }

    /* compiled from: SearchLocationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Ln10/t$d;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ln10/t$a;", "analytics", "egdsElementId", "primary", "<init>", "(Ljava/lang/String;Ln10/t$a;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/t$a;", "()Ln10/t$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n10.t$d, reason: from toString */
    public static final /* data */ class Close {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String primary;

        public Close(String str, Analytics analytics, String str2, String str3) {
            this.accessibility = str;
            this.analytics = analytics;
            this.egdsElementId = str2;
            this.primary = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        /* renamed from: d, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Close)) {
                return false;
            }
            Close close = (Close) other;
            return Intrinsics.m123810e(this.accessibility, close.accessibility) && Intrinsics.m123810e(this.analytics, close.analytics) && Intrinsics.m123810e(this.egdsElementId, close.egdsElementId) && Intrinsics.m123810e(this.primary, close.primary);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Analytics analytics = this.analytics;
            int iHashCode2 = (iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31;
            String str2 = this.egdsElementId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.primary;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Close(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", egdsElementId=" + this.egdsElementId + ", primary=" + this.primary + ")";
        }
    }

    /* compiled from: SearchLocationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ln10/t$e;", "", "", "disabledAccessibility", "disabledText", "locationText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n10.t$e, reason: from toString */
    public static final /* data */ class CurrentLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disabledAccessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disabledText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String locationText;

        public CurrentLocation(@NotNull String disabledAccessibility, @NotNull String disabledText, @NotNull String locationText) {
            Intrinsics.checkNotNullParameter(disabledAccessibility, "disabledAccessibility");
            Intrinsics.checkNotNullParameter(disabledText, "disabledText");
            Intrinsics.checkNotNullParameter(locationText, "locationText");
            this.disabledAccessibility = disabledAccessibility;
            this.disabledText = disabledText;
            this.locationText = locationText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDisabledAccessibility() {
            return this.disabledAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisabledText() {
            return this.disabledText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getLocationText() {
            return this.locationText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentLocation)) {
                return false;
            }
            CurrentLocation currentLocation = (CurrentLocation) other;
            return Intrinsics.m123810e(this.disabledAccessibility, currentLocation.disabledAccessibility) && Intrinsics.m123810e(this.disabledText, currentLocation.disabledText) && Intrinsics.m123810e(this.locationText, currentLocation.locationText);
        }

        public int hashCode() {
            return (((this.disabledAccessibility.hashCode() * 31) + this.disabledText.hashCode()) * 31) + this.locationText.hashCode();
        }

        @NotNull
        public String toString() {
            return "CurrentLocation(disabledAccessibility=" + this.disabledAccessibility + ", disabledText=" + this.disabledText + ", locationText=" + this.locationText + ")";
        }
    }

    public SearchLocationContentFragment(Categories categories, @NotNull ClearInput clearInput, @NotNull Close close, CurrentLocation currentLocation) {
        Intrinsics.checkNotNullParameter(clearInput, "clearInput");
        Intrinsics.checkNotNullParameter(close, "close");
        this.categories = categories;
        this.clearInput = clearInput;
        this.close = close;
        this.currentLocation = currentLocation;
    }

    /* renamed from: a, reason: from getter */
    public final Categories getCategories() {
        return this.categories;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClearInput getClearInput() {
        return this.clearInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Close getClose() {
        return this.close;
    }

    /* renamed from: d, reason: from getter */
    public final CurrentLocation getCurrentLocation() {
        return this.currentLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationContentFragment)) {
            return false;
        }
        SearchLocationContentFragment searchLocationContentFragment = (SearchLocationContentFragment) other;
        return Intrinsics.m123810e(this.categories, searchLocationContentFragment.categories) && Intrinsics.m123810e(this.clearInput, searchLocationContentFragment.clearInput) && Intrinsics.m123810e(this.close, searchLocationContentFragment.close) && Intrinsics.m123810e(this.currentLocation, searchLocationContentFragment.currentLocation);
    }

    public int hashCode() {
        Categories categories = this.categories;
        int iHashCode = (((((categories == null ? 0 : categories.hashCode()) * 31) + this.clearInput.hashCode()) * 31) + this.close.hashCode()) * 31;
        CurrentLocation currentLocation = this.currentLocation;
        return iHashCode + (currentLocation != null ? currentLocation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationContentFragment(categories=" + this.categories + ", clearInput=" + this.clearInput + ", close=" + this.close + ", currentLocation=" + this.currentLocation + ")";
    }
}
