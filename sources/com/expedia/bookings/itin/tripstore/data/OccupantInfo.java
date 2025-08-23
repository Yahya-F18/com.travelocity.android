package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/OccupantInfo;", "", "adultCount", "", "childCount", "infantCount", "childAndInfantCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAdultCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChildCount", "getInfantCount", "getChildAndInfantCount", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/expedia/bookings/itin/tripstore/data/OccupantInfo;", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OccupantInfo {
    private final Integer adultCount;
    private final Integer childAndInfantCount;
    private final Integer childCount;
    private final Integer infantCount;

    public OccupantInfo(Integer num, Integer num2, Integer num3, Integer num4) {
        this.adultCount = num;
        this.childCount = num2;
        this.infantCount = num3;
        this.childAndInfantCount = num4;
    }

    public static /* synthetic */ OccupantInfo copy$default(OccupantInfo occupantInfo, Integer num, Integer num2, Integer num3, Integer num4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = occupantInfo.adultCount;
        }
        if ((i14 & 2) != 0) {
            num2 = occupantInfo.childCount;
        }
        if ((i14 & 4) != 0) {
            num3 = occupantInfo.infantCount;
        }
        if ((i14 & 8) != 0) {
            num4 = occupantInfo.childAndInfantCount;
        }
        return occupantInfo.copy(num, num2, num3, num4);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getAdultCount() {
        return this.adultCount;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getChildCount() {
        return this.childCount;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getInfantCount() {
        return this.infantCount;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getChildAndInfantCount() {
        return this.childAndInfantCount;
    }

    @NotNull
    public final OccupantInfo copy(Integer adultCount, Integer childCount, Integer infantCount, Integer childAndInfantCount) {
        return new OccupantInfo(adultCount, childCount, infantCount, childAndInfantCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OccupantInfo)) {
            return false;
        }
        OccupantInfo occupantInfo = (OccupantInfo) other;
        return Intrinsics.m123810e(this.adultCount, occupantInfo.adultCount) && Intrinsics.m123810e(this.childCount, occupantInfo.childCount) && Intrinsics.m123810e(this.infantCount, occupantInfo.infantCount) && Intrinsics.m123810e(this.childAndInfantCount, occupantInfo.childAndInfantCount);
    }

    public final Integer getAdultCount() {
        return this.adultCount;
    }

    public final Integer getChildAndInfantCount() {
        return this.childAndInfantCount;
    }

    public final Integer getChildCount() {
        return this.childCount;
    }

    public final Integer getInfantCount() {
        return this.infantCount;
    }

    public int hashCode() {
        Integer num = this.adultCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.childCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.infantCount;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.childAndInfantCount;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OccupantInfo(adultCount=" + this.adultCount + ", childCount=" + this.childCount + ", infantCount=" + this.infantCount + ", childAndInfantCount=" + this.childAndInfantCount + ")";
    }
}
