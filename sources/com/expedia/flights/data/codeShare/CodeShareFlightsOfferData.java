package com.expedia.flights.data.codeShare;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsStandardOffer;

/* compiled from: CodeShareFlightsOfferData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006!"}, m122960d2 = {"Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "", "Lwr/k6;", "flightsDetailsAndFares", "", "journeyContinuationId", "", "Lwr/cf$b;", "airlines", "<init>", "(Lwr/k6;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Lwr/k6;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "copy", "(Lwr/k6;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwr/k6;", "getFlightsDetailsAndFares", "Ljava/lang/String;", "getJourneyContinuationId", "Ljava/util/List;", "getAirlines", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CodeShareFlightsOfferData {
    public static final int $stable = 8;
    private final List<FlightsStandardOffer.Airline> airlines;

    @NotNull
    private final FlightsDetailsAndFaresPresentation flightsDetailsAndFares;

    @NotNull
    private final String journeyContinuationId;

    public CodeShareFlightsOfferData(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFares, @NotNull String journeyContinuationId, List<FlightsStandardOffer.Airline> list) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFares, "flightsDetailsAndFares");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        this.flightsDetailsAndFares = flightsDetailsAndFares;
        this.journeyContinuationId = journeyContinuationId;
        this.airlines = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CodeShareFlightsOfferData copy$default(CodeShareFlightsOfferData codeShareFlightsOfferData, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsDetailsAndFaresPresentation = codeShareFlightsOfferData.flightsDetailsAndFares;
        }
        if ((i14 & 2) != 0) {
            str = codeShareFlightsOfferData.journeyContinuationId;
        }
        if ((i14 & 4) != 0) {
            list = codeShareFlightsOfferData.airlines;
        }
        return codeShareFlightsOfferData.copy(flightsDetailsAndFaresPresentation, str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightsDetailsAndFaresPresentation getFlightsDetailsAndFares() {
        return this.flightsDetailsAndFares;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public final List<FlightsStandardOffer.Airline> component3() {
        return this.airlines;
    }

    @NotNull
    public final CodeShareFlightsOfferData copy(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFares, @NotNull String journeyContinuationId, List<FlightsStandardOffer.Airline> airlines) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFares, "flightsDetailsAndFares");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        return new CodeShareFlightsOfferData(flightsDetailsAndFares, journeyContinuationId, airlines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CodeShareFlightsOfferData)) {
            return false;
        }
        CodeShareFlightsOfferData codeShareFlightsOfferData = (CodeShareFlightsOfferData) other;
        return Intrinsics.m123810e(this.flightsDetailsAndFares, codeShareFlightsOfferData.flightsDetailsAndFares) && Intrinsics.m123810e(this.journeyContinuationId, codeShareFlightsOfferData.journeyContinuationId) && Intrinsics.m123810e(this.airlines, codeShareFlightsOfferData.airlines);
    }

    public final List<FlightsStandardOffer.Airline> getAirlines() {
        return this.airlines;
    }

    @NotNull
    public final FlightsDetailsAndFaresPresentation getFlightsDetailsAndFares() {
        return this.flightsDetailsAndFares;
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public int hashCode() {
        int iHashCode = ((this.flightsDetailsAndFares.hashCode() * 31) + this.journeyContinuationId.hashCode()) * 31;
        List<FlightsStandardOffer.Airline> list = this.airlines;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "CodeShareFlightsOfferData(flightsDetailsAndFares=" + this.flightsDetailsAndFares + ", journeyContinuationId=" + this.journeyContinuationId + ", airlines=" + this.airlines + ")";
    }
}
