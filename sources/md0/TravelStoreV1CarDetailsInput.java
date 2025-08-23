package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelStoreV1CarDetailsInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0014"}, m122960d2 = {"Lmd0/ro3;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "cleaningSafetyInformation", "b", "periodPricing", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "showAds", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ro3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TravelStoreV1CarDetailsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean cleaningSafetyInformation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean periodPricing;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showAds;

    /* renamed from: a, reason: from getter */
    public final boolean getCleaningSafetyInformation() {
        return this.cleaningSafetyInformation;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getPeriodPricing() {
        return this.periodPricing;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowAds() {
        return this.showAds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelStoreV1CarDetailsInput)) {
            return false;
        }
        TravelStoreV1CarDetailsInput travelStoreV1CarDetailsInput = (TravelStoreV1CarDetailsInput) other;
        return this.cleaningSafetyInformation == travelStoreV1CarDetailsInput.cleaningSafetyInformation && this.periodPricing == travelStoreV1CarDetailsInput.periodPricing && this.showAds == travelStoreV1CarDetailsInput.showAds;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.cleaningSafetyInformation) * 31) + Boolean.hashCode(this.periodPricing)) * 31) + Boolean.hashCode(this.showAds);
    }

    @NotNull
    public String toString() {
        return "TravelStoreV1CarDetailsInput(cleaningSafetyInformation=" + this.cleaningSafetyInformation + ", periodPricing=" + this.periodPricing + ", showAds=" + this.showAds + ")";
    }
}
