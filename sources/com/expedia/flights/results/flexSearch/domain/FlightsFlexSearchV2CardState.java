package com.expedia.flights.results.flexSearch.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;

/* compiled from: FlightsFlexSearchV2CardState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState;", "", "<init>", "()V", "Loading", "Loaded", "LoadedWithCheapestPrice", "Error", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$Error;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$Loaded;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$LoadedWithCheapestPrice;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$Loading;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsFlexSearchV2CardState {
    public static final int $stable = 0;

    /* compiled from: FlightsFlexSearchV2CardState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$Error;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Error extends FlightsFlexSearchV2CardState {
        public static final int $stable = 8;

        @NotNull
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.throwable;
        }
    }

    /* compiled from: FlightsFlexSearchV2CardState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$Loaded;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState;", "Lap/a$e;", "result", "<init>", "(Lap/a$e;)V", "Lap/a$e;", "getResult", "()Lap/a$e;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Loaded extends FlightsFlexSearchV2CardState {
        public static final int $stable = FlightsFlexibleDiscoverySearchQuery.FlexibleSearch.f27302e;

        @NotNull
        private final FlightsFlexibleDiscoverySearchQuery.FlexibleSearch result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loaded(@NotNull FlightsFlexibleDiscoverySearchQuery.FlexibleSearch result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        @NotNull
        public final FlightsFlexibleDiscoverySearchQuery.FlexibleSearch getResult() {
            return this.result;
        }
    }

    /* compiled from: FlightsFlexSearchV2CardState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$LoadedWithCheapestPrice;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState;", "Lap/a$e;", "result", "", "cheapestPrice", "<init>", "(Lap/a$e;Ljava/lang/String;)V", "Lap/a$e;", "getResult", "()Lap/a$e;", "Ljava/lang/String;", "getCheapestPrice", "()Ljava/lang/String;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LoadedWithCheapestPrice extends FlightsFlexSearchV2CardState {
        public static final int $stable = FlightsFlexibleDiscoverySearchQuery.FlexibleSearch.f27302e;

        @NotNull
        private final String cheapestPrice;

        @NotNull
        private final FlightsFlexibleDiscoverySearchQuery.FlexibleSearch result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadedWithCheapestPrice(@NotNull FlightsFlexibleDiscoverySearchQuery.FlexibleSearch result, @NotNull String cheapestPrice) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(cheapestPrice, "cheapestPrice");
            this.result = result;
            this.cheapestPrice = cheapestPrice;
        }

        @NotNull
        public final String getCheapestPrice() {
            return this.cheapestPrice;
        }

        @NotNull
        public final FlightsFlexibleDiscoverySearchQuery.FlexibleSearch getResult() {
            return this.result;
        }
    }

    /* compiled from: FlightsFlexSearchV2CardState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState$Loading;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loading extends FlightsFlexSearchV2CardState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -849332234;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }

    public /* synthetic */ FlightsFlexSearchV2CardState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FlightsFlexSearchV2CardState() {
    }
}
