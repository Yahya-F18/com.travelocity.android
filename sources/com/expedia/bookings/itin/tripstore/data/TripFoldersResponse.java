package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFoldersResponse.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFoldersResponse;", "", "responseType", "", "data", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "errors", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderServiceErrorResponse;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getResponseType", "()Ljava/lang/String;", "getData", "()Ljava/util/List;", "getErrors", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripFoldersResponse {
    public static final int $stable = 8;
    private final List<TripFolder> data;
    private final List<TripFolderServiceErrorResponse> errors;

    @NotNull
    private final String responseType;

    public TripFoldersResponse(@NotNull String responseType, List<TripFolder> list, List<TripFolderServiceErrorResponse> list2) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.responseType = responseType;
        this.data = list;
        this.errors = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripFoldersResponse copy$default(TripFoldersResponse tripFoldersResponse, String str, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripFoldersResponse.responseType;
        }
        if ((i14 & 2) != 0) {
            list = tripFoldersResponse.data;
        }
        if ((i14 & 4) != 0) {
            list2 = tripFoldersResponse.errors;
        }
        return tripFoldersResponse.copy(str, list, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getResponseType() {
        return this.responseType;
    }

    public final List<TripFolder> component2() {
        return this.data;
    }

    public final List<TripFolderServiceErrorResponse> component3() {
        return this.errors;
    }

    @NotNull
    public final TripFoldersResponse copy(@NotNull String responseType, List<TripFolder> data, List<TripFolderServiceErrorResponse> errors) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        return new TripFoldersResponse(responseType, data, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripFoldersResponse)) {
            return false;
        }
        TripFoldersResponse tripFoldersResponse = (TripFoldersResponse) other;
        return Intrinsics.m123810e(this.responseType, tripFoldersResponse.responseType) && Intrinsics.m123810e(this.data, tripFoldersResponse.data) && Intrinsics.m123810e(this.errors, tripFoldersResponse.errors);
    }

    public final List<TripFolder> getData() {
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
        List<TripFolder> list = this.data;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<TripFolderServiceErrorResponse> list2 = this.errors;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripFoldersResponse(responseType=" + this.responseType + ", data=" + this.data + ", errors=" + this.errors + ")";
    }
}
