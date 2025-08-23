package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolderAddResponse.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponse;", "", "responseType", "", "data", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponseData;", "errors", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderServiceErrorResponse;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponseData;Ljava/util/List;)V", "getResponseType", "()Ljava/lang/String;", "getData", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponseData;", "getErrors", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripFolderAddResponse {
    public static final int $stable = 8;
    private final TripFolderAddResponseData data;
    private final List<TripFolderServiceErrorResponse> errors;

    @NotNull
    private final String responseType;

    public TripFolderAddResponse(@NotNull String responseType, TripFolderAddResponseData tripFolderAddResponseData, List<TripFolderServiceErrorResponse> list) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.responseType = responseType;
        this.data = tripFolderAddResponseData;
        this.errors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripFolderAddResponse copy$default(TripFolderAddResponse tripFolderAddResponse, String str, TripFolderAddResponseData tripFolderAddResponseData, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripFolderAddResponse.responseType;
        }
        if ((i14 & 2) != 0) {
            tripFolderAddResponseData = tripFolderAddResponse.data;
        }
        if ((i14 & 4) != 0) {
            list = tripFolderAddResponse.errors;
        }
        return tripFolderAddResponse.copy(str, tripFolderAddResponseData, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getResponseType() {
        return this.responseType;
    }

    /* renamed from: component2, reason: from getter */
    public final TripFolderAddResponseData getData() {
        return this.data;
    }

    public final List<TripFolderServiceErrorResponse> component3() {
        return this.errors;
    }

    @NotNull
    public final TripFolderAddResponse copy(@NotNull String responseType, TripFolderAddResponseData data, List<TripFolderServiceErrorResponse> errors) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        return new TripFolderAddResponse(responseType, data, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripFolderAddResponse)) {
            return false;
        }
        TripFolderAddResponse tripFolderAddResponse = (TripFolderAddResponse) other;
        return Intrinsics.m123810e(this.responseType, tripFolderAddResponse.responseType) && Intrinsics.m123810e(this.data, tripFolderAddResponse.data) && Intrinsics.m123810e(this.errors, tripFolderAddResponse.errors);
    }

    public final TripFolderAddResponseData getData() {
        return this.data;
    }

    public final List<TripFolderServiceErrorResponse> getErrors() {
        return this.errors;
    }

    @NotNull
    public final String getResponseType() {
        return this.responseType;
    }

    public int hashCode() {
        int iHashCode = this.responseType.hashCode() * 31;
        TripFolderAddResponseData tripFolderAddResponseData = this.data;
        int iHashCode2 = (iHashCode + (tripFolderAddResponseData == null ? 0 : tripFolderAddResponseData.hashCode())) * 31;
        List<TripFolderServiceErrorResponse> list = this.errors;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripFolderAddResponse(responseType=" + this.responseType + ", data=" + this.data + ", errors=" + this.errors + ")";
    }
}
