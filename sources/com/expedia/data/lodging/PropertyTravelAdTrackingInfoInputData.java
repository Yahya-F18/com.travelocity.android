package com.expedia.data.lodging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyTravelAdTrackingInfoInputData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J[\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, m122960d2 = {"Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "", "beaconIssued", "", "candidateHmGuid", "position", "rank", "slots", "testVersionOverride", "trackingData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBeaconIssued", "()Ljava/lang/String;", "getCandidateHmGuid", "getPosition", "getRank", "getSlots", "getTestVersionOverride", "getTrackingData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PropertyTravelAdTrackingInfoInputData {
    public static final int $stable = 0;
    private final String beaconIssued;
    private final String candidateHmGuid;
    private final String position;
    private final String rank;
    private final String slots;
    private final String testVersionOverride;

    @NotNull
    private final String trackingData;

    public PropertyTravelAdTrackingInfoInputData(String str, String str2, String str3, String str4, String str5, String str6, @NotNull String trackingData) {
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        this.beaconIssued = str;
        this.candidateHmGuid = str2;
        this.position = str3;
        this.rank = str4;
        this.slots = str5;
        this.testVersionOverride = str6;
        this.trackingData = trackingData;
    }

    public static /* synthetic */ PropertyTravelAdTrackingInfoInputData copy$default(PropertyTravelAdTrackingInfoInputData propertyTravelAdTrackingInfoInputData, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyTravelAdTrackingInfoInputData.beaconIssued;
        }
        if ((i14 & 2) != 0) {
            str2 = propertyTravelAdTrackingInfoInputData.candidateHmGuid;
        }
        if ((i14 & 4) != 0) {
            str3 = propertyTravelAdTrackingInfoInputData.position;
        }
        if ((i14 & 8) != 0) {
            str4 = propertyTravelAdTrackingInfoInputData.rank;
        }
        if ((i14 & 16) != 0) {
            str5 = propertyTravelAdTrackingInfoInputData.slots;
        }
        if ((i14 & 32) != 0) {
            str6 = propertyTravelAdTrackingInfoInputData.testVersionOverride;
        }
        if ((i14 & 64) != 0) {
            str7 = propertyTravelAdTrackingInfoInputData.trackingData;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return propertyTravelAdTrackingInfoInputData.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getBeaconIssued() {
        return this.beaconIssued;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCandidateHmGuid() {
        return this.candidateHmGuid;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRank() {
        return this.rank;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSlots() {
        return this.slots;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTestVersionOverride() {
        return this.testVersionOverride;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getTrackingData() {
        return this.trackingData;
    }

    @NotNull
    public final PropertyTravelAdTrackingInfoInputData copy(String beaconIssued, String candidateHmGuid, String position, String rank, String slots, String testVersionOverride, @NotNull String trackingData) {
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        return new PropertyTravelAdTrackingInfoInputData(beaconIssued, candidateHmGuid, position, rank, slots, testVersionOverride, trackingData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyTravelAdTrackingInfoInputData)) {
            return false;
        }
        PropertyTravelAdTrackingInfoInputData propertyTravelAdTrackingInfoInputData = (PropertyTravelAdTrackingInfoInputData) other;
        return Intrinsics.m123810e(this.beaconIssued, propertyTravelAdTrackingInfoInputData.beaconIssued) && Intrinsics.m123810e(this.candidateHmGuid, propertyTravelAdTrackingInfoInputData.candidateHmGuid) && Intrinsics.m123810e(this.position, propertyTravelAdTrackingInfoInputData.position) && Intrinsics.m123810e(this.rank, propertyTravelAdTrackingInfoInputData.rank) && Intrinsics.m123810e(this.slots, propertyTravelAdTrackingInfoInputData.slots) && Intrinsics.m123810e(this.testVersionOverride, propertyTravelAdTrackingInfoInputData.testVersionOverride) && Intrinsics.m123810e(this.trackingData, propertyTravelAdTrackingInfoInputData.trackingData);
    }

    public final String getBeaconIssued() {
        return this.beaconIssued;
    }

    public final String getCandidateHmGuid() {
        return this.candidateHmGuid;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getRank() {
        return this.rank;
    }

    public final String getSlots() {
        return this.slots;
    }

    public final String getTestVersionOverride() {
        return this.testVersionOverride;
    }

    @NotNull
    public final String getTrackingData() {
        return this.trackingData;
    }

    public int hashCode() {
        String str = this.beaconIssued;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.candidateHmGuid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.position;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rank;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.slots;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.testVersionOverride;
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.trackingData.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyTravelAdTrackingInfoInputData(beaconIssued=" + this.beaconIssued + ", candidateHmGuid=" + this.candidateHmGuid + ", position=" + this.position + ", rank=" + this.rank + ", slots=" + this.slots + ", testVersionOverride=" + this.testVersionOverride + ", trackingData=" + this.trackingData + ")";
    }
}
