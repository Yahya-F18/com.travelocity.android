package com.expedia.flights.search.params;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SliceHolder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/search/params/NoFlightsFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", GrowthMobileProviderImpl.MESSAGE, "", "data", "Lcom/expedia/flights/search/params/FlightSearchResponse;", "<init>", "(Ljava/lang/String;Lcom/expedia/flights/search/params/FlightSearchResponse;)V", "getMessage", "()Ljava/lang/String;", "getData", "()Lcom/expedia/flights/search/params/FlightSearchResponse;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NoFlightsFoundException extends Exception {
    public static final int $stable = 8;
    private final FlightSearchResponse data;
    private final String message;

    /* JADX WARN: Multi-variable type inference failed */
    public NoFlightsFoundException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NoFlightsFoundException copy$default(NoFlightsFoundException noFlightsFoundException, String str, FlightSearchResponse flightSearchResponse, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = noFlightsFoundException.message;
        }
        if ((i14 & 2) != 0) {
            flightSearchResponse = noFlightsFoundException.data;
        }
        return noFlightsFoundException.copy(str, flightSearchResponse);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component2, reason: from getter */
    public final FlightSearchResponse getData() {
        return this.data;
    }

    @NotNull
    public final NoFlightsFoundException copy(String message, FlightSearchResponse data) {
        return new NoFlightsFoundException(message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoFlightsFoundException)) {
            return false;
        }
        NoFlightsFoundException noFlightsFoundException = (NoFlightsFoundException) other;
        return Intrinsics.m123810e(this.message, noFlightsFoundException.message) && Intrinsics.m123810e(this.data, noFlightsFoundException.data);
    }

    public final FlightSearchResponse getData() {
        return this.data;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FlightSearchResponse flightSearchResponse = this.data;
        return iHashCode + (flightSearchResponse != null ? flightSearchResponse.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "NoFlightsFoundException(message=" + this.message + ", data=" + this.data + ")";
    }

    public /* synthetic */ NoFlightsFoundException(String str, FlightSearchResponse flightSearchResponse, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : flightSearchResponse);
    }

    public NoFlightsFoundException(String str, FlightSearchResponse flightSearchResponse) {
        this.message = str;
        this.data = flightSearchResponse;
    }
}
