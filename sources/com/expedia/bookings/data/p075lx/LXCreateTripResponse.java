package com.expedia.bookings.data.p075lx;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCreateTripResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXCreateTripResponse;", "", "tripid", "", "errors", "", "Lcom/expedia/bookings/data/lx/ErrorInfo;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTripid", "()Ljava/lang/String;", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXCreateTripResponse {
    private final List<ErrorInfo> errors;
    private final String tripid;

    public LXCreateTripResponse(String str, List<ErrorInfo> list) {
        this.tripid = str;
        this.errors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LXCreateTripResponse copy$default(LXCreateTripResponse lXCreateTripResponse, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXCreateTripResponse.tripid;
        }
        if ((i14 & 2) != 0) {
            list = lXCreateTripResponse.errors;
        }
        return lXCreateTripResponse.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTripid() {
        return this.tripid;
    }

    public final List<ErrorInfo> component2() {
        return this.errors;
    }

    @NotNull
    public final LXCreateTripResponse copy(String tripid, List<ErrorInfo> errors) {
        return new LXCreateTripResponse(tripid, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXCreateTripResponse)) {
            return false;
        }
        LXCreateTripResponse lXCreateTripResponse = (LXCreateTripResponse) other;
        return Intrinsics.m123810e(this.tripid, lXCreateTripResponse.tripid) && Intrinsics.m123810e(this.errors, lXCreateTripResponse.errors);
    }

    public final List<ErrorInfo> getErrors() {
        return this.errors;
    }

    public final String getTripid() {
        return this.tripid;
    }

    public int hashCode() {
        String str = this.tripid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ErrorInfo> list = this.errors;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXCreateTripResponse(tripid=" + this.tripid + ", errors=" + this.errors + ")";
    }
}
