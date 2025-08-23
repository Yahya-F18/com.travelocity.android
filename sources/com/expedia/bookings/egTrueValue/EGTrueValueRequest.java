package com.expedia.bookings.egTrueValue;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTrueValueRequest.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/egTrueValue/EGTrueValueRequest;", "", "tripNumber", "", "siteId", "", "email", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getTripNumber", "()Ljava/lang/String;", "getSiteId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEmail", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/expedia/bookings/egTrueValue/EGTrueValueRequest;", "equals", "", "other", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EGTrueValueRequest {
    public static final int $stable = 0;
    private final String email;
    private final Integer siteId;

    @NotNull
    private final String tripNumber;

    public EGTrueValueRequest(@NotNull String tripNumber, Integer num, String str) {
        Intrinsics.checkNotNullParameter(tripNumber, "tripNumber");
        this.tripNumber = tripNumber;
        this.siteId = num;
        this.email = str;
    }

    public static /* synthetic */ EGTrueValueRequest copy$default(EGTrueValueRequest eGTrueValueRequest, String str, Integer num, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGTrueValueRequest.tripNumber;
        }
        if ((i14 & 2) != 0) {
            num = eGTrueValueRequest.siteId;
        }
        if ((i14 & 4) != 0) {
            str2 = eGTrueValueRequest.email;
        }
        return eGTrueValueRequest.copy(str, num, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripNumber() {
        return this.tripNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getSiteId() {
        return this.siteId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final EGTrueValueRequest copy(@NotNull String tripNumber, Integer siteId, String email) {
        Intrinsics.checkNotNullParameter(tripNumber, "tripNumber");
        return new EGTrueValueRequest(tripNumber, siteId, email);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGTrueValueRequest)) {
            return false;
        }
        EGTrueValueRequest eGTrueValueRequest = (EGTrueValueRequest) other;
        return Intrinsics.m123810e(this.tripNumber, eGTrueValueRequest.tripNumber) && Intrinsics.m123810e(this.siteId, eGTrueValueRequest.siteId) && Intrinsics.m123810e(this.email, eGTrueValueRequest.email);
    }

    public final String getEmail() {
        return this.email;
    }

    public final Integer getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final String getTripNumber() {
        return this.tripNumber;
    }

    public int hashCode() {
        int iHashCode = this.tripNumber.hashCode() * 31;
        Integer num = this.siteId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.email;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGTrueValueRequest(tripNumber=" + this.tripNumber + ", siteId=" + this.siteId + ", email=" + this.email + ")";
    }
}
