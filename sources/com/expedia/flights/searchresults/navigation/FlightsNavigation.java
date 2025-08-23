package com.expedia.flights.searchresults.navigation;

import android.net.Uri;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsNavigation.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/searchresults/navigation/FlightsNavigation;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "FSF", "FSR", "FIS", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation$FIS;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation$FSF;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation$FSR;", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsNavigation {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: FlightsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/searchresults/navigation/FlightsNavigation$FIS;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation;", "<init>", "()V", "createRoute", "", "deeplink", "Landroid/net/Uri;", "equals", "", "other", "", "hashCode", "", "toString", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FIS extends FlightsNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final FIS INSTANCE = new FIS();

        private FIS() {
            super("flight_info_site/{deeplink}", null);
        }

        @NotNull
        public final String createRoute(@NotNull Uri deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            return "flight_info_site/" + deeplink;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FIS);
        }

        public int hashCode() {
            return 103404817;
        }

        @NotNull
        public String toString() {
            return "FIS";
        }
    }

    /* compiled from: FlightsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/searchresults/navigation/FlightsNavigation$FSF;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FSF extends FlightsNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final FSF INSTANCE = new FSF();

        private FSF() {
            super("flight_search_form", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FSF);
        }

        public int hashCode() {
            return 103405114;
        }

        @NotNull
        public String toString() {
            return "FSF";
        }
    }

    /* compiled from: FlightsNavigation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u0005HÖ\u0001¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/searchresults/navigation/FlightsNavigation$FSR;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation;", "<init>", "()V", "createRoute", "", "deeplink", "equals", "", "other", "", "hashCode", "", "toString", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FSR extends FlightsNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final FSR INSTANCE = new FSR();

        private FSR() {
            super("flight_search_results/{deeplink}", null);
        }

        @NotNull
        public final String createRoute(@NotNull String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            return "flight_search_results/" + deeplink;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FSR);
        }

        public int hashCode() {
            return 103405126;
        }

        @NotNull
        public String toString() {
            return "FSR";
        }
    }

    public /* synthetic */ FlightsNavigation(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    private FlightsNavigation(String str) {
        this.route = str;
    }
}
