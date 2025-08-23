package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/PointsDetails;", "", "m_pointValue", "", "m_pointDescription", "m_bonusPointsText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getM_pointValue", "()Ljava/lang/String;", "getM_pointDescription", "getM_bonusPointsText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PointsDetails {
    private final String m_bonusPointsText;
    private final String m_pointDescription;
    private final String m_pointValue;

    public PointsDetails(String str, String str2, String str3) {
        this.m_pointValue = str;
        this.m_pointDescription = str2;
        this.m_bonusPointsText = str3;
    }

    public static /* synthetic */ PointsDetails copy$default(PointsDetails pointsDetails, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pointsDetails.m_pointValue;
        }
        if ((i14 & 2) != 0) {
            str2 = pointsDetails.m_pointDescription;
        }
        if ((i14 & 4) != 0) {
            str3 = pointsDetails.m_bonusPointsText;
        }
        return pointsDetails.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getM_pointValue() {
        return this.m_pointValue;
    }

    /* renamed from: component2, reason: from getter */
    public final String getM_pointDescription() {
        return this.m_pointDescription;
    }

    /* renamed from: component3, reason: from getter */
    public final String getM_bonusPointsText() {
        return this.m_bonusPointsText;
    }

    @NotNull
    public final PointsDetails copy(String m_pointValue, String m_pointDescription, String m_bonusPointsText) {
        return new PointsDetails(m_pointValue, m_pointDescription, m_bonusPointsText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsDetails)) {
            return false;
        }
        PointsDetails pointsDetails = (PointsDetails) other;
        return Intrinsics.m123810e(this.m_pointValue, pointsDetails.m_pointValue) && Intrinsics.m123810e(this.m_pointDescription, pointsDetails.m_pointDescription) && Intrinsics.m123810e(this.m_bonusPointsText, pointsDetails.m_bonusPointsText);
    }

    public final String getM_bonusPointsText() {
        return this.m_bonusPointsText;
    }

    public final String getM_pointDescription() {
        return this.m_pointDescription;
    }

    public final String getM_pointValue() {
        return this.m_pointValue;
    }

    public int hashCode() {
        String str = this.m_pointValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.m_pointDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.m_bonusPointsText;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PointsDetails(m_pointValue=" + this.m_pointValue + ", m_pointDescription=" + this.m_pointDescription + ", m_bonusPointsText=" + this.m_bonusPointsText + ")";
    }
}
