package com.appsflyer.internal;

/* loaded from: classes12.dex */
public class AFd1hSDK {
    public final long getRevenue;

    public AFd1hSDK(long j14) {
        this.getRevenue = j14;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.getRevenue == ((AFd1hSDK) obj).getRevenue;
    }

    public int hashCode() {
        long j14 = this.getRevenue;
        return (int) (j14 ^ (j14 >>> 32));
    }
}
