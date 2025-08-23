package com.expedia.legacy.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.l41;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FlexibleSearchResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012RJ\u0010\u0013\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00160\u0014j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016`\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleAccessibility", "getTitleAccessibility", "setTitleAccessibility", "analytics", "Lcom/expedia/legacy/data/FlexibleSearchResponse$Analytics;", "getAnalytics", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$Analytics;", "setAnalytics", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$Analytics;)V", "resultsGrid", "Ljava/util/ArrayList;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "Lkotlin/collections/ArrayList;", "getResultsGrid", "()Ljava/util/ArrayList;", "setResultsGrid", "(Ljava/util/ArrayList;)V", "Analytics", "FlexCellResult", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexibleSearchResponse {
    public static final int $stable = 8;
    public Analytics analytics;
    public ArrayList<ArrayList<FlexCellResult>> resultsGrid;
    public String title;
    public String titleAccessibility;

    /* compiled from: FlexibleSearchResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$Analytics;", "", "<init>", "()V", "priceFillRate", "", "getPriceFillRate", "()Ljava/lang/String;", "setPriceFillRate", "(Ljava/lang/String;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Analytics {
        public static final int $stable = 8;
        public String priceFillRate;

        @NotNull
        public final String getPriceFillRate() {
            String str = this.priceFillRate;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("priceFillRate");
            return null;
        }

        public final void setPriceFillRate(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.priceFillRate = str;
        }
    }

    /* compiled from: FlexibleSearchResponse.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u00045678B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00069"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "", "<init>", "()V", "", "isSearchedDateResult", "()Z", "isCheapestResult", "", "valueText", "Ljava/lang/String;", "getValueText", "()Ljava/lang/String;", "setValueText", "(Ljava/lang/String;)V", "labelText", "getLabelText", "setLabelText", "Lmd0/l41;", "theme", "Lmd0/l41;", "getTheme", "()Lmd0/l41;", "setTheme", "(Lmd0/l41;)V", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Accessibility;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Accessibility;", "getAccessibility", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Accessibility;", "setAccessibility", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Accessibility;)V", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Analytics;", "analytics", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Analytics;", "getAnalytics", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Analytics;", "setAnalytics", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Analytics;)V", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain;", "domain", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain;", "getDomain", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain;", "setDomain", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain;)V", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues;", "nextJourneyCriteriaValues", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues;", "getNextJourneyCriteriaValues", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues;", "setNextJourneyCriteriaValues", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues;)V", "Accessibility", "Analytics", "Domain", "FlightsNextJourneyCriteriaValues", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FlexCellResult {
        public static final int $stable = 8;
        private Accessibility accessibility;
        private Analytics analytics;
        private Domain domain;
        private String labelText;
        private FlightsNextJourneyCriteriaValues nextJourneyCriteriaValues;
        private l41 theme;
        private String valueText;

        /* compiled from: FlexibleSearchResponse.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Accessibility;", "", "<init>", "()V", "departureDate", "", "getDepartureDate", "()Ljava/lang/String;", "setDepartureDate", "(Ljava/lang/String;)V", AppsFlyerConstants.PRICE, "getPrice", "setPrice", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Accessibility {
            public static final int $stable = 8;
            private String departureDate;
            private String price;

            public final String getDepartureDate() {
                return this.departureDate;
            }

            public final String getPrice() {
                return this.price;
            }

            public final void setDepartureDate(String str) {
                this.departureDate = str;
            }

            public final void setPrice(String str) {
                this.price = str;
            }
        }

        /* compiled from: FlexibleSearchResponse.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Analytics;", "", "<init>", "()V", "departureDateDifferential", "", "getDepartureDateDifferential", "()Ljava/lang/String;", "setDepartureDateDifferential", "(Ljava/lang/String;)V", "priceDifferential", "getPriceDifferential", "setPriceDifferential", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Analytics {
            public static final int $stable = 8;
            private String departureDateDifferential;
            private String priceDifferential;

            public final String getDepartureDateDifferential() {
                return this.departureDateDifferential;
            }

            public final String getPriceDifferential() {
                return this.priceDifferential;
            }

            public final void setDepartureDateDifferential(String str) {
                this.departureDateDifferential = str;
            }

            public final void setPriceDifferential(String str) {
                this.priceDifferential = str;
            }
        }

        /* compiled from: FlexibleSearchResponse.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain;", "", "<init>", "()V", AppsFlyerConstants.PRICE, "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price;", "getPrice", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price;", "setPrice", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price;)V", "Price", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Domain {
            public static final int $stable = 8;
            private Price price;

            /* compiled from: FlexibleSearchResponse.kt */
            @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price;", "", "<init>", "()V", "amount", "", "getAmount", "()Ljava/lang/Double;", "setAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "currencyInfo", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price$CurrencyInfo;", "getCurrencyInfo", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price$CurrencyInfo;", "setCurrencyInfo", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price$CurrencyInfo;)V", "CurrencyInfo", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            public static final class Price {
                public static final int $stable = 8;
                private Double amount;
                private CurrencyInfo currencyInfo;

                /* compiled from: FlexibleSearchResponse.kt */
                @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price$CurrencyInfo;", "", "<init>", "()V", "symbol", "", "getSymbol", "()Ljava/lang/String;", "setSymbol", "(Ljava/lang/String;)V", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "getCode", "setCode", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
                public static final class CurrencyInfo {
                    public static final int $stable = 8;
                    private String code;
                    private String symbol;

                    public final String getCode() {
                        return this.code;
                    }

                    public final String getSymbol() {
                        return this.symbol;
                    }

                    public final void setCode(String str) {
                        this.code = str;
                    }

                    public final void setSymbol(String str) {
                        this.symbol = str;
                    }
                }

                public final Double getAmount() {
                    return this.amount;
                }

                public final CurrencyInfo getCurrencyInfo() {
                    return this.currencyInfo;
                }

                public final void setAmount(Double d14) {
                    this.amount = d14;
                }

                public final void setCurrencyInfo(CurrencyInfo currencyInfo) {
                    this.currencyInfo = currencyInfo;
                }
            }

            public final Price getPrice() {
                return this.price;
            }

            public final void setPrice(Price price) {
                this.price = price;
            }
        }

        /* compiled from: FlexibleSearchResponse.kt */
        @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues;", "", "<init>", "()V", "journeyCriteria", "Ljava/util/ArrayList;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria;", "Lkotlin/collections/ArrayList;", "getJourneyCriteria", "()Ljava/util/ArrayList;", "setJourneyCriteria", "(Ljava/util/ArrayList;)V", "JourneyCriteria", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class FlightsNextJourneyCriteriaValues {
            public static final int $stable = 8;
            private ArrayList<JourneyCriteria> journeyCriteria;

            /* compiled from: FlexibleSearchResponse.kt */
            @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria;", "", "<init>", "()V", "destination", "", "getDestination", "()Ljava/lang/String;", "setDestination", "(Ljava/lang/String;)V", "departureDate", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria$DepartureDate;", "getDepartureDate", "()Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria$DepartureDate;", "setDepartureDate", "(Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria$DepartureDate;)V", "flightsCabinClass", "getFlightsCabinClass", "setFlightsCabinClass", "origin", "getOrigin", "setOrigin", "DepartureDate", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            public static final class JourneyCriteria {
                public static final int $stable = 8;
                private DepartureDate departureDate;
                private String destination;
                private String flightsCabinClass;
                private String origin;

                /* compiled from: FlexibleSearchResponse.kt */
                @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria$DepartureDate;", "", "<init>", "()V", "day", "", "getDay", "()I", "setDay", "(I)V", "month", "getMonth", "setMonth", "year", "getYear", "setYear", "toLocalDate", "Lorg/joda/time/LocalDate;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
                public static final class DepartureDate {
                    public static final int $stable = 8;
                    private int day;
                    private int month;
                    private int year;

                    public final int getDay() {
                        return this.day;
                    }

                    public final int getMonth() {
                        return this.month;
                    }

                    public final int getYear() {
                        return this.year;
                    }

                    public final void setDay(int i14) {
                        this.day = i14;
                    }

                    public final void setMonth(int i14) {
                        this.month = i14;
                    }

                    public final void setYear(int i14) {
                        this.year = i14;
                    }

                    @NotNull
                    public final LocalDate toLocalDate() {
                        return new LocalDate(this.year, this.month, this.day);
                    }
                }

                public final DepartureDate getDepartureDate() {
                    return this.departureDate;
                }

                public final String getDestination() {
                    return this.destination;
                }

                public final String getFlightsCabinClass() {
                    return this.flightsCabinClass;
                }

                public final String getOrigin() {
                    return this.origin;
                }

                public final void setDepartureDate(DepartureDate departureDate) {
                    this.departureDate = departureDate;
                }

                public final void setDestination(String str) {
                    this.destination = str;
                }

                public final void setFlightsCabinClass(String str) {
                    this.flightsCabinClass = str;
                }

                public final void setOrigin(String str) {
                    this.origin = str;
                }
            }

            public final ArrayList<JourneyCriteria> getJourneyCriteria() {
                return this.journeyCriteria;
            }

            public final void setJourneyCriteria(ArrayList<JourneyCriteria> arrayList) {
                this.journeyCriteria = arrayList;
            }
        }

        /* compiled from: FlexibleSearchResponse.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[l41.values().length];
                try {
                    iArr[l41.f194802k.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[l41.f194803l.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[l41.f194804m.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[l41.f194805n.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[l41.f194800i.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final Accessibility getAccessibility() {
            return this.accessibility;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final Domain getDomain() {
            return this.domain;
        }

        public final String getLabelText() {
            return this.labelText;
        }

        public final FlightsNextJourneyCriteriaValues getNextJourneyCriteriaValues() {
            return this.nextJourneyCriteriaValues;
        }

        public final l41 getTheme() {
            return this.theme;
        }

        public final String getValueText() {
            return this.valueText;
        }

        public final boolean isCheapestResult() {
            l41 l41Var = this.theme;
            int i14 = l41Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[l41Var.ordinal()];
            return i14 == 2 || i14 == 5;
        }

        public final boolean isSearchedDateResult() {
            l41 l41Var = this.theme;
            int i14 = l41Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[l41Var.ordinal()];
            return i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4;
        }

        public final void setAccessibility(Accessibility accessibility) {
            this.accessibility = accessibility;
        }

        public final void setAnalytics(Analytics analytics) {
            this.analytics = analytics;
        }

        public final void setDomain(Domain domain) {
            this.domain = domain;
        }

        public final void setLabelText(String str) {
            this.labelText = str;
        }

        public final void setNextJourneyCriteriaValues(FlightsNextJourneyCriteriaValues flightsNextJourneyCriteriaValues) {
            this.nextJourneyCriteriaValues = flightsNextJourneyCriteriaValues;
        }

        public final void setTheme(l41 l41Var) {
            this.theme = l41Var;
        }

        public final void setValueText(String str) {
            this.valueText = str;
        }
    }

    @NotNull
    public final Analytics getAnalytics() {
        Analytics analytics = this.analytics;
        if (analytics != null) {
            return analytics;
        }
        Intrinsics.m123828w("analytics");
        return null;
    }

    @NotNull
    public final ArrayList<ArrayList<FlexCellResult>> getResultsGrid() {
        ArrayList<ArrayList<FlexCellResult>> arrayList = this.resultsGrid;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.m123828w("resultsGrid");
        return null;
    }

    @NotNull
    public final String getTitle() {
        String str = this.title;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("title");
        return null;
    }

    @NotNull
    public final String getTitleAccessibility() {
        String str = this.titleAccessibility;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("titleAccessibility");
        return null;
    }

    public final void setAnalytics(@NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<set-?>");
        this.analytics = analytics;
    }

    public final void setResultsGrid(@NotNull ArrayList<ArrayList<FlexCellResult>> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.resultsGrid = arrayList;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTitleAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleAccessibility = str;
    }
}
