package se2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fd2.LodgingPropertiesCarouselData;
import java.util.List;
import kd3.EGDSTab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p586rv.NestedListingContainerFragment;
import ue2.ContainerHeadingData;

/* compiled from: RegionSearchCarouselData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d¨\u0006\""}, m122960d2 = {"Lse2/a;", "", "Lue2/a;", "headerData", "", "Lkd3/a;", "destinationTabs", "Lrv/a$c;", "impressionAnalytics", "Lfd2/f;", "carousels", "<init>", "(Lue2/a;Ljava/util/List;Lrv/a$c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lue2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lue2/a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lrv/a$c;", "getImpressionAnalytics", "()Lrv/a$c;", "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RegionSearchCarouselData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ContainerHeadingData headerData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSTab> destinationTabs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final NestedListingContainerFragment.ImpressionAnalytics impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LodgingPropertiesCarouselData> carousels;

    public RegionSearchCarouselData(ContainerHeadingData containerHeadingData, @NotNull List<EGDSTab> destinationTabs, NestedListingContainerFragment.ImpressionAnalytics impressionAnalytics, @NotNull List<LodgingPropertiesCarouselData> carousels) {
        Intrinsics.checkNotNullParameter(destinationTabs, "destinationTabs");
        Intrinsics.checkNotNullParameter(carousels, "carousels");
        this.headerData = containerHeadingData;
        this.destinationTabs = destinationTabs;
        this.impressionAnalytics = impressionAnalytics;
        this.carousels = carousels;
    }

    @NotNull
    /* renamed from: a */
    public final List<LodgingPropertiesCarouselData> m214542a() {
        return this.carousels;
    }

    @NotNull
    /* renamed from: b */
    public final List<EGDSTab> m214543b() {
        return this.destinationTabs;
    }

    /* renamed from: c, reason: from getter */
    public final ContainerHeadingData getHeaderData() {
        return this.headerData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionSearchCarouselData)) {
            return false;
        }
        RegionSearchCarouselData regionSearchCarouselData = (RegionSearchCarouselData) other;
        return Intrinsics.m123810e(this.headerData, regionSearchCarouselData.headerData) && Intrinsics.m123810e(this.destinationTabs, regionSearchCarouselData.destinationTabs) && Intrinsics.m123810e(this.impressionAnalytics, regionSearchCarouselData.impressionAnalytics) && Intrinsics.m123810e(this.carousels, regionSearchCarouselData.carousels);
    }

    public int hashCode() {
        ContainerHeadingData containerHeadingData = this.headerData;
        int iHashCode = (((containerHeadingData == null ? 0 : containerHeadingData.hashCode()) * 31) + this.destinationTabs.hashCode()) * 31;
        NestedListingContainerFragment.ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        return ((iHashCode + (impressionAnalytics != null ? impressionAnalytics.hashCode() : 0)) * 31) + this.carousels.hashCode();
    }

    @NotNull
    public String toString() {
        return "RegionSearchCarouselData(headerData=" + this.headerData + ", destinationTabs=" + this.destinationTabs + ", impressionAnalytics=" + this.impressionAnalytics + ", carousels=" + this.carousels + ")";
    }
}
