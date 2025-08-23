package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FuelPolicy;", "", "type", "", "localizedFuelPolicyDesc", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getLocalizedFuelPolicyDesc", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FuelPolicy {
    private final String localizedFuelPolicyDesc;
    private final String type;

    public FuelPolicy(String str, String str2) {
        this.type = str;
        this.localizedFuelPolicyDesc = str2;
    }

    public static /* synthetic */ FuelPolicy copy$default(FuelPolicy fuelPolicy, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = fuelPolicy.type;
        }
        if ((i14 & 2) != 0) {
            str2 = fuelPolicy.localizedFuelPolicyDesc;
        }
        return fuelPolicy.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLocalizedFuelPolicyDesc() {
        return this.localizedFuelPolicyDesc;
    }

    @NotNull
    public final FuelPolicy copy(String type, String localizedFuelPolicyDesc) {
        return new FuelPolicy(type, localizedFuelPolicyDesc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FuelPolicy)) {
            return false;
        }
        FuelPolicy fuelPolicy = (FuelPolicy) other;
        return Intrinsics.m123810e(this.type, fuelPolicy.type) && Intrinsics.m123810e(this.localizedFuelPolicyDesc, fuelPolicy.localizedFuelPolicyDesc);
    }

    public final String getLocalizedFuelPolicyDesc() {
        return this.localizedFuelPolicyDesc;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.localizedFuelPolicyDesc;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FuelPolicy(type=" + this.type + ", localizedFuelPolicyDesc=" + this.localizedFuelPolicyDesc + ")";
    }
}
