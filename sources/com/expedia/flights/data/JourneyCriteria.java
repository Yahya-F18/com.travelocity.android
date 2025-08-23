package com.expedia.flights.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: JourneySearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/flights/data/JourneyCriteria;", "", "origin", "", "destination", "departureDate", "Lorg/joda/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/LocalDate;)V", "getOrigin", "()Ljava/lang/String;", "getDestination", "getDepartureDate", "()Lorg/joda/time/LocalDate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyCriteria {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate departureDate;

    @NotNull
    private final String destination;

    @NotNull
    private final String origin;

    public JourneyCriteria(@NotNull String origin, @NotNull String destination, @NotNull LocalDate departureDate) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
    }

    public static /* synthetic */ JourneyCriteria copy$default(JourneyCriteria journeyCriteria, String str, String str2, LocalDate localDate, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = journeyCriteria.origin;
        }
        if ((i14 & 2) != 0) {
            str2 = journeyCriteria.destination;
        }
        if ((i14 & 4) != 0) {
            localDate = journeyCriteria.departureDate;
        }
        return journeyCriteria.copy(str, str2, localDate);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final LocalDate getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    public final JourneyCriteria copy(@NotNull String origin, @NotNull String destination, @NotNull LocalDate departureDate) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        return new JourneyCriteria(origin, destination, departureDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyCriteria)) {
            return false;
        }
        JourneyCriteria journeyCriteria = (JourneyCriteria) other;
        return Intrinsics.m123810e(this.origin, journeyCriteria.origin) && Intrinsics.m123810e(this.destination, journeyCriteria.destination) && Intrinsics.m123810e(this.departureDate, journeyCriteria.departureDate);
    }

    @NotNull
    public final LocalDate getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        return (((this.origin.hashCode() * 31) + this.destination.hashCode()) * 31) + this.departureDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneyCriteria(origin=" + this.origin + ", destination=" + this.destination + ", departureDate=" + this.departureDate + ")";
    }
}
