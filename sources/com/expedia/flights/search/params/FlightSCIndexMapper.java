package com.expedia.flights.search.params;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsSponsoredContentAd;

/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014¨\u0006 "}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightSCIndexMapper;", "", "", "sponsoredContentIndex", "Lcom/expedia/flights/search/params/FlightsSponsoredContentType;", "sponsoredContentType", "Lwr/md$a;", "sponsoredContentPlacement", "<init>", "(ILcom/expedia/flights/search/params/FlightsSponsoredContentType;Lwr/md$a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "component2", "()Lcom/expedia/flights/search/params/FlightsSponsoredContentType;", "component3", "()Lwr/md$a;", "copy", "(ILcom/expedia/flights/search/params/FlightsSponsoredContentType;Lwr/md$a;)Lcom/expedia/flights/search/params/FlightSCIndexMapper;", "", "toString", "()Ljava/lang/String;", "I", "getSponsoredContentIndex", "Lcom/expedia/flights/search/params/FlightsSponsoredContentType;", "getSponsoredContentType", "Lwr/md$a;", "getSponsoredContentPlacement", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSCIndexMapper {
    public static final int $stable = 8;
    private final int sponsoredContentIndex;

    @NotNull
    private final FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement;

    @NotNull
    private final FlightsSponsoredContentType sponsoredContentType;

    public FlightSCIndexMapper(int i14, @NotNull FlightsSponsoredContentType sponsoredContentType, @NotNull FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement) {
        Intrinsics.checkNotNullParameter(sponsoredContentType, "sponsoredContentType");
        Intrinsics.checkNotNullParameter(sponsoredContentPlacement, "sponsoredContentPlacement");
        this.sponsoredContentIndex = i14;
        this.sponsoredContentType = sponsoredContentType;
        this.sponsoredContentPlacement = sponsoredContentPlacement;
    }

    public static /* synthetic */ FlightSCIndexMapper copy$default(FlightSCIndexMapper flightSCIndexMapper, int i14, FlightsSponsoredContentType flightsSponsoredContentType, FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = flightSCIndexMapper.sponsoredContentIndex;
        }
        if ((i15 & 2) != 0) {
            flightsSponsoredContentType = flightSCIndexMapper.sponsoredContentType;
        }
        if ((i15 & 4) != 0) {
            sponsoredContentPlacement = flightSCIndexMapper.sponsoredContentPlacement;
        }
        return flightSCIndexMapper.copy(i14, flightsSponsoredContentType, sponsoredContentPlacement);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSponsoredContentIndex() {
        return this.sponsoredContentIndex;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final FlightsSponsoredContentType getSponsoredContentType() {
        return this.sponsoredContentType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final FlightsSponsoredContentAd.SponsoredContentPlacement getSponsoredContentPlacement() {
        return this.sponsoredContentPlacement;
    }

    @NotNull
    public final FlightSCIndexMapper copy(int sponsoredContentIndex, @NotNull FlightsSponsoredContentType sponsoredContentType, @NotNull FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement) {
        Intrinsics.checkNotNullParameter(sponsoredContentType, "sponsoredContentType");
        Intrinsics.checkNotNullParameter(sponsoredContentPlacement, "sponsoredContentPlacement");
        return new FlightSCIndexMapper(sponsoredContentIndex, sponsoredContentType, sponsoredContentPlacement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightSCIndexMapper) && this.sponsoredContentIndex == ((FlightSCIndexMapper) other).sponsoredContentIndex;
    }

    public final int getSponsoredContentIndex() {
        return this.sponsoredContentIndex;
    }

    @NotNull
    public final FlightsSponsoredContentAd.SponsoredContentPlacement getSponsoredContentPlacement() {
        return this.sponsoredContentPlacement;
    }

    @NotNull
    public final FlightsSponsoredContentType getSponsoredContentType() {
        return this.sponsoredContentType;
    }

    public int hashCode() {
        return this.sponsoredContentIndex;
    }

    @NotNull
    public String toString() {
        return "FlightSCIndexMapper(sponsoredContentIndex=" + this.sponsoredContentIndex + ", sponsoredContentType=" + this.sponsoredContentType + ", sponsoredContentPlacement=" + this.sponsoredContentPlacement + ")";
    }
}
