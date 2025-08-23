package p714wr;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.l41;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;

/* compiled from: FlightsFlexibleSearchResultCell.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u0007&)\u001d #!-BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b \u00101R \u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b5\u00106\u001a\u0004\b!\u00104¨\u00067"}, m122960d2 = {"Lwr/m8;", "Lma/m0;", "", "valueText", "labelText", "Lmd0/l41;", "theme", "Lwr/m8$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lwr/m8$b;", "analytics", "Lwr/m8$d;", "domain", "Lwr/m8$e;", "nextSearchCriteria", "Lwr/m8$g;", "selectAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/l41;Lwr/m8$a;Lwr/m8$b;Lwr/m8$d;Lwr/m8$e;Lwr/m8$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", PhoneLaunchActivity.TAG, "Lmd0/l41;", "g", "()Lmd0/l41;", "Lwr/m8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/m8$a;", "Lwr/m8$b;", "b", "()Lwr/m8$b;", "i", "Lwr/m8$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/m8$d;", "j", "Lwr/m8$e;", "()Lwr/m8$e;", "k", "Lwr/m8$g;", "()Lwr/m8$g;", "getSelectAnalytics$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.m8, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsFlexibleSearchResultCell implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String valueText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String labelText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final l41 theme;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Accessibility accessibility;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Domain domain;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final NextSearchCriteria nextSearchCriteria;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectAnalytics selectAnalytics;

    /* compiled from: FlightsFlexibleSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwr/m8$a;", "", "", "departureDate", AppsFlyerConstants.PRICE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m8$a, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String departureDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String price;

        public Accessibility(String str, String str2) {
            this.departureDate = str;
            this.price = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getDepartureDate() {
            return this.departureDate;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) other;
            return Intrinsics.m123810e(this.departureDate, accessibility.departureDate) && Intrinsics.m123810e(this.price, accessibility.price);
        }

        public int hashCode() {
            String str = this.departureDate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.price;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Accessibility(departureDate=" + this.departureDate + ", price=" + this.price + ")";
        }
    }

    /* compiled from: FlightsFlexibleSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwr/m8$b;", "", "", "departureDateDifferential", "priceDifferential", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m8$b, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String departureDateDifferential;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String priceDifferential;

        public Analytics(String str, String str2) {
            this.departureDateDifferential = str;
            this.priceDifferential = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getDepartureDateDifferential() {
            return this.departureDateDifferential;
        }

        /* renamed from: b, reason: from getter */
        public final String getPriceDifferential() {
            return this.priceDifferential;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.departureDateDifferential, analytics.departureDateDifferential) && Intrinsics.m123810e(this.priceDifferential, analytics.priceDifferential);
        }

        public int hashCode() {
            String str = this.departureDateDifferential;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.priceDifferential;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Analytics(departureDateDifferential=" + this.departureDateDifferential + ", priceDifferential=" + this.priceDifferential + ")";
        }
    }

    /* compiled from: FlightsFlexibleSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwr/m8$c;", "", "", "symbol", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m8$c, reason: from toString */
    public static final /* data */ class CurrencyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String symbol;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String code;

        public CurrencyInfo(@NotNull String symbol, @NotNull String code) {
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            Intrinsics.checkNotNullParameter(code, "code");
            this.symbol = symbol;
            this.code = code;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSymbol() {
            return this.symbol;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrencyInfo)) {
                return false;
            }
            CurrencyInfo currencyInfo = (CurrencyInfo) other;
            return Intrinsics.m123810e(this.symbol, currencyInfo.symbol) && Intrinsics.m123810e(this.code, currencyInfo.code);
        }

        public int hashCode() {
            return (this.symbol.hashCode() * 31) + this.code.hashCode();
        }

        @NotNull
        public String toString() {
            return "CurrencyInfo(symbol=" + this.symbol + ", code=" + this.code + ")";
        }
    }

    /* compiled from: FlightsFlexibleSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwr/m8$d;", "", "Lwr/m8$f;", AppsFlyerConstants.PRICE, "<init>", "(Lwr/m8$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/m8$f;", "()Lwr/m8$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m8$d, reason: from toString */
    public static final /* data */ class Domain {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Price price;

        public Domain(@NotNull Price price) {
            Intrinsics.checkNotNullParameter(price, "price");
            this.price = price;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Price getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Domain) && Intrinsics.m123810e(this.price, ((Domain) other).price);
        }

        public int hashCode() {
            return this.price.hashCode();
        }

        @NotNull
        public String toString() {
            return "Domain(price=" + this.price + ")";
        }
    }

    /* compiled from: FlightsFlexibleSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/m8$e;", "", "", "__typename", "Lwr/xa;", "flightsNextJourneyCriteriaValues", "<init>", "(Ljava/lang/String;Lwr/xa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/xa;", "()Lwr/xa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m8$e, reason: from toString */
    public static final /* data */ class NextSearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsNextJourneyCriteriaValues flightsNextJourneyCriteriaValues;

        public NextSearchCriteria(@NotNull String __typename, FlightsNextJourneyCriteriaValues flightsNextJourneyCriteriaValues) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsNextJourneyCriteriaValues = flightsNextJourneyCriteriaValues;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsNextJourneyCriteriaValues getFlightsNextJourneyCriteriaValues() {
            return this.flightsNextJourneyCriteriaValues;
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
            if (!(other instanceof NextSearchCriteria)) {
                return false;
            }
            NextSearchCriteria nextSearchCriteria = (NextSearchCriteria) other;
            return Intrinsics.m123810e(this.__typename, nextSearchCriteria.__typename) && Intrinsics.m123810e(this.flightsNextJourneyCriteriaValues, nextSearchCriteria.flightsNextJourneyCriteriaValues);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsNextJourneyCriteriaValues flightsNextJourneyCriteriaValues = this.flightsNextJourneyCriteriaValues;
            return iHashCode + (flightsNextJourneyCriteriaValues == null ? 0 : flightsNextJourneyCriteriaValues.hashCode());
        }

        @NotNull
        public String toString() {
            return "NextSearchCriteria(__typename=" + this.__typename + ", flightsNextJourneyCriteriaValues=" + this.flightsNextJourneyCriteriaValues + ")";
        }
    }

    /* compiled from: FlightsFlexibleSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lwr/m8$f;", "", "", "amount", "Lwr/m8$c;", "currencyInfo", "<init>", "(DLwr/m8$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "()D", "b", "Lwr/m8$c;", "()Lwr/m8$c;", "getCurrencyInfo$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m8$f, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double amount;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CurrencyInfo currencyInfo;

        public Price(double d14, CurrencyInfo currencyInfo) {
            this.amount = d14;
            this.currencyInfo = currencyInfo;
        }

        /* renamed from: a, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        /* renamed from: b, reason: from getter */
        public final CurrencyInfo getCurrencyInfo() {
            return this.currencyInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Double.compare(this.amount, price.amount) == 0 && Intrinsics.m123810e(this.currencyInfo, price.currencyInfo);
        }

        public int hashCode() {
            int iHashCode = Double.hashCode(this.amount) * 31;
            CurrencyInfo currencyInfo = this.currencyInfo;
            return iHashCode + (currencyInfo == null ? 0 : currencyInfo.hashCode());
        }

        @NotNull
        public String toString() {
            return "Price(amount=" + this.amount + ", currencyInfo=" + this.currencyInfo + ")";
        }
    }

    /* compiled from: FlightsFlexibleSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/m8$g;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.m8$g, reason: from toString */
    public static final /* data */ class SelectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public SelectAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof SelectAnalytics)) {
                return false;
            }
            SelectAnalytics selectAnalytics = (SelectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, selectAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, selectAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    public FlightsFlexibleSearchResultCell(String str, String str2, @NotNull l41 theme, @NotNull Accessibility accessibility, Analytics analytics, Domain domain, NextSearchCriteria nextSearchCriteria, @NotNull SelectAnalytics selectAnalytics) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(selectAnalytics, "selectAnalytics");
        this.valueText = str;
        this.labelText = str2;
        this.theme = theme;
        this.accessibility = accessibility;
        this.analytics = analytics;
        this.domain = domain;
        this.nextSearchCriteria = nextSearchCriteria;
        this.selectAnalytics = selectAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final Domain getDomain() {
        return this.domain;
    }

    /* renamed from: d, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    /* renamed from: e, reason: from getter */
    public final NextSearchCriteria getNextSearchCriteria() {
        return this.nextSearchCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsFlexibleSearchResultCell)) {
            return false;
        }
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell = (FlightsFlexibleSearchResultCell) other;
        return Intrinsics.m123810e(this.valueText, flightsFlexibleSearchResultCell.valueText) && Intrinsics.m123810e(this.labelText, flightsFlexibleSearchResultCell.labelText) && this.theme == flightsFlexibleSearchResultCell.theme && Intrinsics.m123810e(this.accessibility, flightsFlexibleSearchResultCell.accessibility) && Intrinsics.m123810e(this.analytics, flightsFlexibleSearchResultCell.analytics) && Intrinsics.m123810e(this.domain, flightsFlexibleSearchResultCell.domain) && Intrinsics.m123810e(this.nextSearchCriteria, flightsFlexibleSearchResultCell.nextSearchCriteria) && Intrinsics.m123810e(this.selectAnalytics, flightsFlexibleSearchResultCell.selectAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final SelectAnalytics getSelectAnalytics() {
        return this.selectAnalytics;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final l41 getTheme() {
        return this.theme;
    }

    /* renamed from: h, reason: from getter */
    public final String getValueText() {
        return this.valueText;
    }

    public int hashCode() {
        String str = this.valueText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.labelText;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.theme.hashCode()) * 31) + this.accessibility.hashCode()) * 31;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        Domain domain = this.domain;
        int iHashCode4 = (iHashCode3 + (domain == null ? 0 : domain.hashCode())) * 31;
        NextSearchCriteria nextSearchCriteria = this.nextSearchCriteria;
        return ((iHashCode4 + (nextSearchCriteria != null ? nextSearchCriteria.hashCode() : 0)) * 31) + this.selectAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsFlexibleSearchResultCell(valueText=" + this.valueText + ", labelText=" + this.labelText + ", theme=" + this.theme + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", domain=" + this.domain + ", nextSearchCriteria=" + this.nextSearchCriteria + ", selectAnalytics=" + this.selectAnalytics + ")";
    }
}
