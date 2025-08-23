package com.expedia.bookings.data.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsShareUrlShortenResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/trips/TripsShareUrlShortenResponse;", "", "long_url", "", "short_url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLong_url", "()Ljava/lang/String;", "getShort_url", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripsShareUrlShortenResponse {

    @NotNull
    private final String long_url;

    @NotNull
    private final String short_url;

    public TripsShareUrlShortenResponse(@NotNull String long_url, @NotNull String short_url) {
        Intrinsics.checkNotNullParameter(long_url, "long_url");
        Intrinsics.checkNotNullParameter(short_url, "short_url");
        this.long_url = long_url;
        this.short_url = short_url;
    }

    public static /* synthetic */ TripsShareUrlShortenResponse copy$default(TripsShareUrlShortenResponse tripsShareUrlShortenResponse, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsShareUrlShortenResponse.long_url;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsShareUrlShortenResponse.short_url;
        }
        return tripsShareUrlShortenResponse.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLong_url() {
        return this.long_url;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getShort_url() {
        return this.short_url;
    }

    @NotNull
    public final TripsShareUrlShortenResponse copy(@NotNull String long_url, @NotNull String short_url) {
        Intrinsics.checkNotNullParameter(long_url, "long_url");
        Intrinsics.checkNotNullParameter(short_url, "short_url");
        return new TripsShareUrlShortenResponse(long_url, short_url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsShareUrlShortenResponse)) {
            return false;
        }
        TripsShareUrlShortenResponse tripsShareUrlShortenResponse = (TripsShareUrlShortenResponse) other;
        return Intrinsics.m123810e(this.long_url, tripsShareUrlShortenResponse.long_url) && Intrinsics.m123810e(this.short_url, tripsShareUrlShortenResponse.short_url);
    }

    @NotNull
    public final String getLong_url() {
        return this.long_url;
    }

    @NotNull
    public final String getShort_url() {
        return this.short_url;
    }

    public int hashCode() {
        return (this.long_url.hashCode() * 31) + this.short_url.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsShareUrlShortenResponse(long_url=" + this.long_url + ", short_url=" + this.short_url + ")";
    }
}
