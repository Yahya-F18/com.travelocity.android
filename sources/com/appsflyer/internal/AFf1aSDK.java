package com.appsflyer.internal;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public final class AFf1aSDK {

    @JvmField
    public final long AFAdRevenueData;

    @JvmField
    public final boolean getMediationNetwork;

    @JvmField
    @NotNull
    public final String getRevenue;

    public AFf1aSDK(@NotNull String str, long j14, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "");
        this.getRevenue = str;
        this.AFAdRevenueData = j14;
        this.getMediationNetwork = z14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFf1aSDK)) {
            return false;
        }
        AFf1aSDK aFf1aSDK = (AFf1aSDK) obj;
        return Intrinsics.m123810e(this.getRevenue, aFf1aSDK.getRevenue) && this.AFAdRevenueData == aFf1aSDK.AFAdRevenueData && this.getMediationNetwork == aFf1aSDK.getMediationNetwork;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((this.getRevenue.hashCode() * 31) + Long.hashCode(this.AFAdRevenueData)) * 31;
        boolean z14 = this.getMediationNetwork;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return iHashCode + i14;
    }

    @NotNull
    public final String toString() {
        return "AFUninstallToken(token=" + this.getRevenue + ", receivedTime=" + this.AFAdRevenueData + ", isQueued=" + this.getMediationNetwork + ")";
    }
}
