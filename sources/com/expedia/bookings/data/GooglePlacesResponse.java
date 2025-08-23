package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/GooglePlacesResponse;", "", "status", "", "result", "Lcom/expedia/bookings/data/PlaceResult;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/PlaceResult;)V", "getStatus", "()Ljava/lang/String;", "getResult", "()Lcom/expedia/bookings/data/PlaceResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GooglePlacesResponse {

    @InterfaceC55851c("result")
    @NotNull
    private final PlaceResult result;

    @InterfaceC55851c("status")
    @NotNull
    private final String status;

    public GooglePlacesResponse(@NotNull String status, @NotNull PlaceResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = status;
        this.result = result;
    }

    public static /* synthetic */ GooglePlacesResponse copy$default(GooglePlacesResponse googlePlacesResponse, String str, PlaceResult placeResult, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = googlePlacesResponse.status;
        }
        if ((i14 & 2) != 0) {
            placeResult = googlePlacesResponse.result;
        }
        return googlePlacesResponse.copy(str, placeResult);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PlaceResult getResult() {
        return this.result;
    }

    @NotNull
    public final GooglePlacesResponse copy(@NotNull String status, @NotNull PlaceResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return new GooglePlacesResponse(status, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePlacesResponse)) {
            return false;
        }
        GooglePlacesResponse googlePlacesResponse = (GooglePlacesResponse) other;
        return Intrinsics.m123810e(this.status, googlePlacesResponse.status) && Intrinsics.m123810e(this.result, googlePlacesResponse.result);
    }

    @NotNull
    public final PlaceResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + this.result.hashCode();
    }

    @NotNull
    public String toString() {
        return "GooglePlacesResponse(status=" + this.status + ", result=" + this.result + ")";
    }
}
