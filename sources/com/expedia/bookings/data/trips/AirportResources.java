package com.expedia.bookings.data.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightStats.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/trips/AirportResources;", "", "departureGate", "", "departureTerminal", "arrivalTerminal", "arrivalGate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDepartureGate", "()Ljava/lang/String;", "getDepartureTerminal", "getArrivalTerminal", "getArrivalGate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AirportResources {
    private final String arrivalGate;
    private final String arrivalTerminal;
    private final String departureGate;
    private final String departureTerminal;

    public AirportResources(String str, String str2, String str3, String str4) {
        this.departureGate = str;
        this.departureTerminal = str2;
        this.arrivalTerminal = str3;
        this.arrivalGate = str4;
    }

    public static /* synthetic */ AirportResources copy$default(AirportResources airportResources, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = airportResources.departureGate;
        }
        if ((i14 & 2) != 0) {
            str2 = airportResources.departureTerminal;
        }
        if ((i14 & 4) != 0) {
            str3 = airportResources.arrivalTerminal;
        }
        if ((i14 & 8) != 0) {
            str4 = airportResources.arrivalGate;
        }
        return airportResources.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDepartureGate() {
        return this.departureGate;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDepartureTerminal() {
        return this.departureTerminal;
    }

    /* renamed from: component3, reason: from getter */
    public final String getArrivalTerminal() {
        return this.arrivalTerminal;
    }

    /* renamed from: component4, reason: from getter */
    public final String getArrivalGate() {
        return this.arrivalGate;
    }

    @NotNull
    public final AirportResources copy(String departureGate, String departureTerminal, String arrivalTerminal, String arrivalGate) {
        return new AirportResources(departureGate, departureTerminal, arrivalTerminal, arrivalGate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AirportResources)) {
            return false;
        }
        AirportResources airportResources = (AirportResources) other;
        return Intrinsics.m123810e(this.departureGate, airportResources.departureGate) && Intrinsics.m123810e(this.departureTerminal, airportResources.departureTerminal) && Intrinsics.m123810e(this.arrivalTerminal, airportResources.arrivalTerminal) && Intrinsics.m123810e(this.arrivalGate, airportResources.arrivalGate);
    }

    public final String getArrivalGate() {
        return this.arrivalGate;
    }

    public final String getArrivalTerminal() {
        return this.arrivalTerminal;
    }

    public final String getDepartureGate() {
        return this.departureGate;
    }

    public final String getDepartureTerminal() {
        return this.departureTerminal;
    }

    public int hashCode() {
        String str = this.departureGate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.departureTerminal;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.arrivalTerminal;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.arrivalGate;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AirportResources(departureGate=" + this.departureGate + ", departureTerminal=" + this.departureTerminal + ", arrivalTerminal=" + this.arrivalTerminal + ", arrivalGate=" + this.arrivalGate + ")";
    }
}
