package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveCarOfferAttributesInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, m122960d2 = {"Lmd0/h04;", "", "", "categoryCode", "fuelAcCode", "offerToken", "Lmd0/wv2;", "searchCriteria", "transmissionDriveCode", "typeCode", "vendorCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/wv2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/wv2;", "()Lmd0/wv2;", "e", PhoneLaunchActivity.TAG, "g", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.h04, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsSaveCarOfferAttributesInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String categoryCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fuelAcCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String offerToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryCarCriteriaInput searchCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String transmissionDriveCode;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typeCode;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String vendorCode;

    public TripsSaveCarOfferAttributesInput(@NotNull String categoryCode, @NotNull String fuelAcCode, @NotNull String offerToken, @NotNull PrimaryCarCriteriaInput searchCriteria, @NotNull String transmissionDriveCode, @NotNull String typeCode, @NotNull String vendorCode) {
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(fuelAcCode, "fuelAcCode");
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(transmissionDriveCode, "transmissionDriveCode");
        Intrinsics.checkNotNullParameter(typeCode, "typeCode");
        Intrinsics.checkNotNullParameter(vendorCode, "vendorCode");
        this.categoryCode = categoryCode;
        this.fuelAcCode = fuelAcCode;
        this.offerToken = offerToken;
        this.searchCriteria = searchCriteria;
        this.transmissionDriveCode = transmissionDriveCode;
        this.typeCode = typeCode;
        this.vendorCode = vendorCode;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFuelAcCode() {
        return this.fuelAcCode;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PrimaryCarCriteriaInput getSearchCriteria() {
        return this.searchCriteria;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTransmissionDriveCode() {
        return this.transmissionDriveCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSaveCarOfferAttributesInput)) {
            return false;
        }
        TripsSaveCarOfferAttributesInput tripsSaveCarOfferAttributesInput = (TripsSaveCarOfferAttributesInput) other;
        return Intrinsics.m123810e(this.categoryCode, tripsSaveCarOfferAttributesInput.categoryCode) && Intrinsics.m123810e(this.fuelAcCode, tripsSaveCarOfferAttributesInput.fuelAcCode) && Intrinsics.m123810e(this.offerToken, tripsSaveCarOfferAttributesInput.offerToken) && Intrinsics.m123810e(this.searchCriteria, tripsSaveCarOfferAttributesInput.searchCriteria) && Intrinsics.m123810e(this.transmissionDriveCode, tripsSaveCarOfferAttributesInput.transmissionDriveCode) && Intrinsics.m123810e(this.typeCode, tripsSaveCarOfferAttributesInput.typeCode) && Intrinsics.m123810e(this.vendorCode, tripsSaveCarOfferAttributesInput.vendorCode);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTypeCode() {
        return this.typeCode;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getVendorCode() {
        return this.vendorCode;
    }

    public int hashCode() {
        return (((((((((((this.categoryCode.hashCode() * 31) + this.fuelAcCode.hashCode()) * 31) + this.offerToken.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.transmissionDriveCode.hashCode()) * 31) + this.typeCode.hashCode()) * 31) + this.vendorCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsSaveCarOfferAttributesInput(categoryCode=" + this.categoryCode + ", fuelAcCode=" + this.fuelAcCode + ", offerToken=" + this.offerToken + ", searchCriteria=" + this.searchCriteria + ", transmissionDriveCode=" + this.transmissionDriveCode + ", typeCode=" + this.typeCode + ", vendorCode=" + this.vendorCode + ")";
    }
}
