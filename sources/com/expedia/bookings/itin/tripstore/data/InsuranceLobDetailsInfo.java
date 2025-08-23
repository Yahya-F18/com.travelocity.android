package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;", "", "uri", "", "isTripCareEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getUri", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetailsInfo;", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class InsuranceLobDetailsInfo {
    private final Boolean isTripCareEnabled;
    private final String uri;

    public InsuranceLobDetailsInfo(String str, Boolean bool) {
        this.uri = str;
        this.isTripCareEnabled = bool;
    }

    public static /* synthetic */ InsuranceLobDetailsInfo copy$default(InsuranceLobDetailsInfo insuranceLobDetailsInfo, String str, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = insuranceLobDetailsInfo.uri;
        }
        if ((i14 & 2) != 0) {
            bool = insuranceLobDetailsInfo.isTripCareEnabled;
        }
        return insuranceLobDetailsInfo.copy(str, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsTripCareEnabled() {
        return this.isTripCareEnabled;
    }

    @NotNull
    public final InsuranceLobDetailsInfo copy(String uri, Boolean isTripCareEnabled) {
        return new InsuranceLobDetailsInfo(uri, isTripCareEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceLobDetailsInfo)) {
            return false;
        }
        InsuranceLobDetailsInfo insuranceLobDetailsInfo = (InsuranceLobDetailsInfo) other;
        return Intrinsics.m123810e(this.uri, insuranceLobDetailsInfo.uri) && Intrinsics.m123810e(this.isTripCareEnabled, insuranceLobDetailsInfo.isTripCareEnabled);
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isTripCareEnabled;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isTripCareEnabled() {
        return this.isTripCareEnabled;
    }

    @NotNull
    public String toString() {
        return "InsuranceLobDetailsInfo(uri=" + this.uri + ", isTripCareEnabled=" + this.isTripCareEnabled + ")";
    }
}
