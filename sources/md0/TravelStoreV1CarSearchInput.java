package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelStoreV1CarSearchInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0004R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u001d\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001c\u0010\u000eR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001e\u0010\u0016¨\u0006 "}, m122960d2 = {"Lmd0/so3;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "cleaningSafetyInformation", "b", "Ljava/lang/String;", "defaultSortOption", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "filterOptions", "d", "messagingOptions", "e", "periodPricing", PhoneLaunchActivity.TAG, "showAds", "g", "sortOptions", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.so3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TravelStoreV1CarSearchInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean cleaningSafetyInformation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String defaultSortOption;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> filterOptions;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> messagingOptions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean periodPricing;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean showAds;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> sortOptions;

    /* renamed from: a, reason: from getter */
    public final boolean getCleaningSafetyInformation() {
        return this.cleaningSafetyInformation;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDefaultSortOption() {
        return this.defaultSortOption;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m158114c() {
        return this.filterOptions;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m158115d() {
        return this.messagingOptions;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getPeriodPricing() {
        return this.periodPricing;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelStoreV1CarSearchInput)) {
            return false;
        }
        TravelStoreV1CarSearchInput travelStoreV1CarSearchInput = (TravelStoreV1CarSearchInput) other;
        return this.cleaningSafetyInformation == travelStoreV1CarSearchInput.cleaningSafetyInformation && Intrinsics.m123810e(this.defaultSortOption, travelStoreV1CarSearchInput.defaultSortOption) && Intrinsics.m123810e(this.filterOptions, travelStoreV1CarSearchInput.filterOptions) && Intrinsics.m123810e(this.messagingOptions, travelStoreV1CarSearchInput.messagingOptions) && this.periodPricing == travelStoreV1CarSearchInput.periodPricing && this.showAds == travelStoreV1CarSearchInput.showAds && Intrinsics.m123810e(this.sortOptions, travelStoreV1CarSearchInput.sortOptions);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShowAds() {
        return this.showAds;
    }

    @NotNull
    /* renamed from: g */
    public final List<String> m158118g() {
        return this.sortOptions;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.cleaningSafetyInformation) * 31) + this.defaultSortOption.hashCode()) * 31) + this.filterOptions.hashCode()) * 31) + this.messagingOptions.hashCode()) * 31) + Boolean.hashCode(this.periodPricing)) * 31) + Boolean.hashCode(this.showAds)) * 31) + this.sortOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelStoreV1CarSearchInput(cleaningSafetyInformation=" + this.cleaningSafetyInformation + ", defaultSortOption=" + this.defaultSortOption + ", filterOptions=" + this.filterOptions + ", messagingOptions=" + this.messagingOptions + ", periodPricing=" + this.periodPricing + ", showAds=" + this.showAds + ", sortOptions=" + this.sortOptions + ")";
    }
}
