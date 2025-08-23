package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JJ\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0002\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/InsuranceDetails;", "", "isTripCareEnabled", "", "uri", "", "lobDetails", "Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetails;", "tripCareMetadata", "Lcom/expedia/bookings/itin/tripstore/data/TripCareMetadata;", "additionalDetails", "Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetails;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetails;Lcom/expedia/bookings/itin/tripstore/data/TripCareMetadata;Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetails;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUri", "()Ljava/lang/String;", "getLobDetails", "()Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetails;", "getTripCareMetadata", "()Lcom/expedia/bookings/itin/tripstore/data/TripCareMetadata;", "getAdditionalDetails", "()Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetails;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/InsuranceLobDetails;Lcom/expedia/bookings/itin/tripstore/data/TripCareMetadata;Lcom/expedia/bookings/itin/tripstore/data/InsuranceAdditionalDetails;)Lcom/expedia/bookings/itin/tripstore/data/InsuranceDetails;", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class InsuranceDetails {
    private final InsuranceAdditionalDetails additionalDetails;
    private final Boolean isTripCareEnabled;
    private final InsuranceLobDetails lobDetails;
    private final TripCareMetadata tripCareMetadata;
    private final String uri;

    public InsuranceDetails(Boolean bool, String str, InsuranceLobDetails insuranceLobDetails, TripCareMetadata tripCareMetadata, InsuranceAdditionalDetails insuranceAdditionalDetails) {
        this.isTripCareEnabled = bool;
        this.uri = str;
        this.lobDetails = insuranceLobDetails;
        this.tripCareMetadata = tripCareMetadata;
        this.additionalDetails = insuranceAdditionalDetails;
    }

    public static /* synthetic */ InsuranceDetails copy$default(InsuranceDetails insuranceDetails, Boolean bool, String str, InsuranceLobDetails insuranceLobDetails, TripCareMetadata tripCareMetadata, InsuranceAdditionalDetails insuranceAdditionalDetails, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = insuranceDetails.isTripCareEnabled;
        }
        if ((i14 & 2) != 0) {
            str = insuranceDetails.uri;
        }
        if ((i14 & 4) != 0) {
            insuranceLobDetails = insuranceDetails.lobDetails;
        }
        if ((i14 & 8) != 0) {
            tripCareMetadata = insuranceDetails.tripCareMetadata;
        }
        if ((i14 & 16) != 0) {
            insuranceAdditionalDetails = insuranceDetails.additionalDetails;
        }
        InsuranceAdditionalDetails insuranceAdditionalDetails2 = insuranceAdditionalDetails;
        InsuranceLobDetails insuranceLobDetails2 = insuranceLobDetails;
        return insuranceDetails.copy(bool, str, insuranceLobDetails2, tripCareMetadata, insuranceAdditionalDetails2);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getIsTripCareEnabled() {
        return this.isTripCareEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* renamed from: component3, reason: from getter */
    public final InsuranceLobDetails getLobDetails() {
        return this.lobDetails;
    }

    /* renamed from: component4, reason: from getter */
    public final TripCareMetadata getTripCareMetadata() {
        return this.tripCareMetadata;
    }

    /* renamed from: component5, reason: from getter */
    public final InsuranceAdditionalDetails getAdditionalDetails() {
        return this.additionalDetails;
    }

    @NotNull
    public final InsuranceDetails copy(Boolean isTripCareEnabled, String uri, InsuranceLobDetails lobDetails, TripCareMetadata tripCareMetadata, InsuranceAdditionalDetails additionalDetails) {
        return new InsuranceDetails(isTripCareEnabled, uri, lobDetails, tripCareMetadata, additionalDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceDetails)) {
            return false;
        }
        InsuranceDetails insuranceDetails = (InsuranceDetails) other;
        return Intrinsics.m123810e(this.isTripCareEnabled, insuranceDetails.isTripCareEnabled) && Intrinsics.m123810e(this.uri, insuranceDetails.uri) && Intrinsics.m123810e(this.lobDetails, insuranceDetails.lobDetails) && Intrinsics.m123810e(this.tripCareMetadata, insuranceDetails.tripCareMetadata) && Intrinsics.m123810e(this.additionalDetails, insuranceDetails.additionalDetails);
    }

    public final InsuranceAdditionalDetails getAdditionalDetails() {
        return this.additionalDetails;
    }

    public final InsuranceLobDetails getLobDetails() {
        return this.lobDetails;
    }

    public final TripCareMetadata getTripCareMetadata() {
        return this.tripCareMetadata;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        Boolean bool = this.isTripCareEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.uri;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        InsuranceLobDetails insuranceLobDetails = this.lobDetails;
        int iHashCode3 = (iHashCode2 + (insuranceLobDetails == null ? 0 : insuranceLobDetails.hashCode())) * 31;
        TripCareMetadata tripCareMetadata = this.tripCareMetadata;
        int iHashCode4 = (iHashCode3 + (tripCareMetadata == null ? 0 : tripCareMetadata.hashCode())) * 31;
        InsuranceAdditionalDetails insuranceAdditionalDetails = this.additionalDetails;
        return iHashCode4 + (insuranceAdditionalDetails != null ? insuranceAdditionalDetails.hashCode() : 0);
    }

    public final Boolean isTripCareEnabled() {
        return this.isTripCareEnabled;
    }

    @NotNull
    public String toString() {
        return "InsuranceDetails(isTripCareEnabled=" + this.isTripCareEnabled + ", uri=" + this.uri + ", lobDetails=" + this.lobDetails + ", tripCareMetadata=" + this.tripCareMetadata + ", additionalDetails=" + this.additionalDetails + ")";
    }
}
