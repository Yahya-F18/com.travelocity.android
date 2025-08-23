package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.CoordinatesInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001a\u0010 ¨\u0006!"}, m122960d2 = {"Lcd2/f3;", "", "Lcd2/g3;", "sponsoredContentLodgingData", "", "regionId", "", "Lmd0/m50;", "mapBounds", "Lmd0/w23;", "propertySearchCriteriaInput", "<init>", "(Lcd2/g3;Ljava/lang/String;Ljava/util/List;Lmd0/w23;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcd2/g3;", "d", "()Lcd2/g3;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lmd0/w23;", "()Lmd0/w23;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.f3, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SponsoredContentCarouselLodgingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SponsoredContentLodgingData sponsoredContentLodgingData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String regionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<CoordinatesInput> mapBounds;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertySearchCriteriaInput propertySearchCriteriaInput;

    public SponsoredContentCarouselLodgingData(@NotNull SponsoredContentLodgingData sponsoredContentLodgingData, String str, List<CoordinatesInput> list, @NotNull PropertySearchCriteriaInput propertySearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(sponsoredContentLodgingData, "sponsoredContentLodgingData");
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "propertySearchCriteriaInput");
        this.sponsoredContentLodgingData = sponsoredContentLodgingData;
        this.regionId = str;
        this.mapBounds = list;
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
    }

    /* renamed from: a */
    public final List<CoordinatesInput> m32451a() {
        return this.mapBounds;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    /* renamed from: c, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SponsoredContentLodgingData getSponsoredContentLodgingData() {
        return this.sponsoredContentLodgingData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentCarouselLodgingData)) {
            return false;
        }
        SponsoredContentCarouselLodgingData sponsoredContentCarouselLodgingData = (SponsoredContentCarouselLodgingData) other;
        return Intrinsics.m123810e(this.sponsoredContentLodgingData, sponsoredContentCarouselLodgingData.sponsoredContentLodgingData) && Intrinsics.m123810e(this.regionId, sponsoredContentCarouselLodgingData.regionId) && Intrinsics.m123810e(this.mapBounds, sponsoredContentCarouselLodgingData.mapBounds) && Intrinsics.m123810e(this.propertySearchCriteriaInput, sponsoredContentCarouselLodgingData.propertySearchCriteriaInput);
    }

    public int hashCode() {
        int iHashCode = this.sponsoredContentLodgingData.hashCode() * 31;
        String str = this.regionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<CoordinatesInput> list = this.mapBounds;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.propertySearchCriteriaInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "SponsoredContentCarouselLodgingData(sponsoredContentLodgingData=" + this.sponsoredContentLodgingData + ", regionId=" + this.regionId + ", mapBounds=" + this.mapBounds + ", propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ")";
    }
}
