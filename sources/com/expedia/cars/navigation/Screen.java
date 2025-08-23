package com.expedia.cars.navigation;

import com.expedia.cars.utils.Navigation;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsNavigation.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\f\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "SRP", "SortAndFilter", "Suggestions", "Calendar", "CarDialog", "CarDetail", "CustomerRecommendation", "PriceDetails", "DropOffSelection", "WebView", "PackageCheckout", "CarMapsOnPdp", "Lcom/expedia/cars/navigation/Screen$Calendar;", "Lcom/expedia/cars/navigation/Screen$CarDetail;", "Lcom/expedia/cars/navigation/Screen$CarDialog;", "Lcom/expedia/cars/navigation/Screen$CarMapsOnPdp;", "Lcom/expedia/cars/navigation/Screen$CustomerRecommendation;", "Lcom/expedia/cars/navigation/Screen$DropOffSelection;", "Lcom/expedia/cars/navigation/Screen$PackageCheckout;", "Lcom/expedia/cars/navigation/Screen$PriceDetails;", "Lcom/expedia/cars/navigation/Screen$SRP;", "Lcom/expedia/cars/navigation/Screen$SortAndFilter;", "Lcom/expedia/cars/navigation/Screen$Suggestions;", "Lcom/expedia/cars/navigation/Screen$WebView;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class Screen {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$Calendar;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Calendar extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final Calendar INSTANCE = new Calendar();

        private Calendar() {
            super("calendar", null);
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$CarDetail;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "data", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CarDetail extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final CarDetail INSTANCE = new CarDetail();

        private CarDetail() {
            super("details/{context}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return "details/" + data;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$CarDialog;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "data", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CarDialog extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final CarDialog INSTANCE = new CarDialog();

        private CarDialog() {
            super("carDialog/{data}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return "carDialog/" + data;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$CarMapsOnPdp;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "data", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CarMapsOnPdp extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final CarMapsOnPdp INSTANCE = new CarMapsOnPdp();

        private CarMapsOnPdp() {
            super("CarMapsOnPdp/{data}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return "CarMapsOnPdp/" + data;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$CustomerRecommendation;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "data", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CustomerRecommendation extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final CustomerRecommendation INSTANCE = new CustomerRecommendation();

        private CustomerRecommendation() {
            super("customerRecommendation/{review}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return "customerRecommendation/" + data;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$DropOffSelection;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "url", Navigation.NAV_PRIMARY_PARAMS, "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DropOffSelection extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final DropOffSelection INSTANCE = new DropOffSelection();

        private DropOffSelection() {
            super("dropOff/{context}/{primaryParams}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String url, @NotNull String primaryParams) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(primaryParams, "primaryParams");
            return "dropOff/" + url + AgentHeaderCreator.AGENT_DIVIDER + primaryParams;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$PackageCheckout;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "offerToken", "priceToken", "baseRoute", "getBaseRoute", "()Ljava/lang/String;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PackageCheckout extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final PackageCheckout INSTANCE = new PackageCheckout();

        @NotNull
        private static final String baseRoute = "packageCheckout/";

        private PackageCheckout() {
            super("packageCheckout/{offerToken}/{priceToken}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String offerToken, @NotNull String priceToken) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            Intrinsics.checkNotNullParameter(priceToken, "priceToken");
            return "packageCheckout/" + offerToken + AgentHeaderCreator.AGENT_DIVIDER + priceToken;
        }

        @NotNull
        public final String getBaseRoute() {
            return baseRoute;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$PriceDetails;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "data", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PriceDetails extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final PriceDetails INSTANCE = new PriceDetails();

        private PriceDetails() {
            super("priceDetails/{data}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return "priceDetails/" + data;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$SRP;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SRP extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final SRP INSTANCE = new SRP();

        private SRP() {
            super("srp", null);
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$SortAndFilter;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", Navigation.NAV_FROM_MAP_SCREEN, "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SortAndFilter extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final SortAndFilter INSTANCE = new SortAndFilter();

        private SortAndFilter() {
            super("sortAndFilter/{isFromMapScreen}", null);
        }

        public static /* synthetic */ String createRoute$default(SortAndFilter sortAndFilter, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return sortAndFilter.createRoute(z14);
        }

        @NotNull
        public final String createRoute(boolean isFromMapScreen) {
            return "sortAndFilter/" + isFromMapScreen;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$Suggestions;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", Navigation.NAV_IS_DEST_KEY, "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Suggestions extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final Suggestions INSTANCE = new Suggestions();

        private Suggestions() {
            super("locSuggestion/{isDest}", null);
        }

        @NotNull
        public final String createRoute(boolean isDest) {
            return "locSuggestion/" + isDest;
        }
    }

    /* compiled from: CarsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/navigation/Screen$WebView;", "Lcom/expedia/cars/navigation/Screen;", "<init>", "()V", "createRoute", "", "url", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class WebView extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final WebView INSTANCE = new WebView();

        private WebView() {
            super("webView/{url}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return "webView/" + url;
        }
    }

    public /* synthetic */ Screen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    private Screen(String str) {
        this.route = str;
    }
}
