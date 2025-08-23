package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceDetailPrimingForCarInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001cR%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u001c¨\u0006#"}, m122960d2 = {"Lmd0/jq1;", "", "", CarConstants.CAR_OFFER_TOKEN, "Lma/w0;", "continuationContextualId", "Lmd0/rq1;", "dropOffLocation", "pickUpLocation", "Lmd0/uq1;", "rewardPointsSelection", "", "selectedAccessories", "<init>", "(Ljava/lang/String;Lma/w0;Lma/w0;Lmd0/rq1;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/rq1;", "()Lmd0/rq1;", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jq1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InsuranceDetailPrimingForCarInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String carOfferToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> continuationContextualId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsuranceLocationInput> dropOffLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsuranceLocationInput pickUpLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<uq1> rewardPointsSelection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> selectedAccessories;

    /* JADX WARN: Multi-variable type inference failed */
    public InsuranceDetailPrimingForCarInput(@NotNull String carOfferToken, @NotNull AbstractC46506w0<String> continuationContextualId, @NotNull AbstractC46506w0<InsuranceLocationInput> dropOffLocation, @NotNull InsuranceLocationInput pickUpLocation, @NotNull AbstractC46506w0<? extends uq1> rewardPointsSelection, @NotNull AbstractC46506w0<? extends List<String>> selectedAccessories) {
        Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
        Intrinsics.checkNotNullParameter(continuationContextualId, "continuationContextualId");
        Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        Intrinsics.checkNotNullParameter(rewardPointsSelection, "rewardPointsSelection");
        Intrinsics.checkNotNullParameter(selectedAccessories, "selectedAccessories");
        this.carOfferToken = carOfferToken;
        this.continuationContextualId = continuationContextualId;
        this.dropOffLocation = dropOffLocation;
        this.pickUpLocation = pickUpLocation;
        this.rewardPointsSelection = rewardPointsSelection;
        this.selectedAccessories = selectedAccessories;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCarOfferToken() {
        return this.carOfferToken;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m152280b() {
        return this.continuationContextualId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<InsuranceLocationInput> m152281c() {
        return this.dropOffLocation;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InsuranceLocationInput getPickUpLocation() {
        return this.pickUpLocation;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<uq1> m152283e() {
        return this.rewardPointsSelection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceDetailPrimingForCarInput)) {
            return false;
        }
        InsuranceDetailPrimingForCarInput insuranceDetailPrimingForCarInput = (InsuranceDetailPrimingForCarInput) other;
        return Intrinsics.m123810e(this.carOfferToken, insuranceDetailPrimingForCarInput.carOfferToken) && Intrinsics.m123810e(this.continuationContextualId, insuranceDetailPrimingForCarInput.continuationContextualId) && Intrinsics.m123810e(this.dropOffLocation, insuranceDetailPrimingForCarInput.dropOffLocation) && Intrinsics.m123810e(this.pickUpLocation, insuranceDetailPrimingForCarInput.pickUpLocation) && Intrinsics.m123810e(this.rewardPointsSelection, insuranceDetailPrimingForCarInput.rewardPointsSelection) && Intrinsics.m123810e(this.selectedAccessories, insuranceDetailPrimingForCarInput.selectedAccessories);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<String>> m152284f() {
        return this.selectedAccessories;
    }

    public int hashCode() {
        return (((((((((this.carOfferToken.hashCode() * 31) + this.continuationContextualId.hashCode()) * 31) + this.dropOffLocation.hashCode()) * 31) + this.pickUpLocation.hashCode()) * 31) + this.rewardPointsSelection.hashCode()) * 31) + this.selectedAccessories.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsuranceDetailPrimingForCarInput(carOfferToken=" + this.carOfferToken + ", continuationContextualId=" + this.continuationContextualId + ", dropOffLocation=" + this.dropOffLocation + ", pickUpLocation=" + this.pickUpLocation + ", rewardPointsSelection=" + this.rewardPointsSelection + ", selectedAccessories=" + this.selectedAccessories + ")";
    }
}
