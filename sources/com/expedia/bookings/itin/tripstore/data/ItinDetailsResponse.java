package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinDetailsResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinDetailsResponse;", "", "responseType", "", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "getResponseType", "()Ljava/lang/String;", "getItin", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinDetailsResponse {

    @InterfaceC55851c("responseData")
    private final Itin itin;
    private final String responseType;

    public ItinDetailsResponse(String str, Itin itin) {
        this.responseType = str;
        this.itin = itin;
    }

    public static /* synthetic */ ItinDetailsResponse copy$default(ItinDetailsResponse itinDetailsResponse, String str, Itin itin, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = itinDetailsResponse.responseType;
        }
        if ((i14 & 2) != 0) {
            itin = itinDetailsResponse.itin;
        }
        return itinDetailsResponse.copy(str, itin);
    }

    /* renamed from: component1, reason: from getter */
    public final String getResponseType() {
        return this.responseType;
    }

    /* renamed from: component2, reason: from getter */
    public final Itin getItin() {
        return this.itin;
    }

    @NotNull
    public final ItinDetailsResponse copy(String responseType, Itin itin) {
        return new ItinDetailsResponse(responseType, itin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinDetailsResponse)) {
            return false;
        }
        ItinDetailsResponse itinDetailsResponse = (ItinDetailsResponse) other;
        return Intrinsics.m123810e(this.responseType, itinDetailsResponse.responseType) && Intrinsics.m123810e(this.itin, itinDetailsResponse.itin);
    }

    public final Itin getItin() {
        return this.itin;
    }

    public final String getResponseType() {
        return this.responseType;
    }

    public int hashCode() {
        String str = this.responseType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Itin itin = this.itin;
        return iHashCode + (itin != null ? itin.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItinDetailsResponse(responseType=" + this.responseType + ", itin=" + this.itin + ")";
    }
}
