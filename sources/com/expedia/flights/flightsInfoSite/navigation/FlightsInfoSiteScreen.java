package com.expedia.flights.flightsInfoSite.navigation;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteScreen.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "FlightsInfoSiteParentScreen", "FlightDetailsScreen", "SeatDetailsScreen", "BagDetailsScreen", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$BagDetailsScreen;", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$FlightDetailsScreen;", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$FlightsInfoSiteParentScreen;", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$SeatDetailsScreen;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsInfoSiteScreen {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: FlightsInfoSiteScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$BagDetailsScreen;", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class BagDetailsScreen extends FlightsInfoSiteScreen {
        public static final int $stable = 0;

        @NotNull
        public static final BagDetailsScreen INSTANCE = new BagDetailsScreen();

        private BagDetailsScreen() {
            super("BAGS", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BagDetailsScreen);
        }

        public int hashCode() {
            return 454059266;
        }

        @NotNull
        public String toString() {
            return "BagDetailsScreen";
        }
    }

    /* compiled from: FlightsInfoSiteScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$FlightDetailsScreen;", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightDetailsScreen extends FlightsInfoSiteScreen {
        public static final int $stable = 0;

        @NotNull
        public static final FlightDetailsScreen INSTANCE = new FlightDetailsScreen();

        private FlightDetailsScreen() {
            super("FLIGHT_DETAILS", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FlightDetailsScreen);
        }

        public int hashCode() {
            return 2027915874;
        }

        @NotNull
        public String toString() {
            return "FlightDetailsScreen";
        }
    }

    /* compiled from: FlightsInfoSiteScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$FlightsInfoSiteParentScreen;", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightsInfoSiteParentScreen extends FlightsInfoSiteScreen {
        public static final int $stable = 0;

        @NotNull
        public static final FlightsInfoSiteParentScreen INSTANCE = new FlightsInfoSiteParentScreen();

        private FlightsInfoSiteParentScreen() {
            super("FlightsInfoSiteParentScreen", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FlightsInfoSiteParentScreen);
        }

        public int hashCode() {
            return 712186290;
        }

        @NotNull
        public String toString() {
            return "FlightsInfoSiteParentScreen";
        }
    }

    /* compiled from: FlightsInfoSiteScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen$SeatDetailsScreen;", "Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SeatDetailsScreen extends FlightsInfoSiteScreen {
        public static final int $stable = 0;

        @NotNull
        public static final SeatDetailsScreen INSTANCE = new SeatDetailsScreen();

        private SeatDetailsScreen() {
            super("SEATS", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SeatDetailsScreen);
        }

        public int hashCode() {
            return -1944792083;
        }

        @NotNull
        public String toString() {
            return "SeatDetailsScreen";
        }
    }

    public /* synthetic */ FlightsInfoSiteScreen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    private FlightsInfoSiteScreen(String str) {
        this.route = str;
    }
}
