package com.expedia.bookings.services.merch;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC51171vu;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;", "", "", "numberOfCampaigns", "", "modulePlacement", "", "Lmd0/vu;", "productsFilter", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getNumberOfCampaigns", "Ljava/lang/String;", "getModulePlacement", "Ljava/util/List;", "getProductsFilter", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CampaignRecommendationsQueryParams {
    private final String modulePlacement;
    private final Integer numberOfCampaigns;

    @NotNull
    private final List<EnumC51171vu> productsFilter;

    /* JADX WARN: Multi-variable type inference failed */
    public CampaignRecommendationsQueryParams(Integer num, String str, @NotNull List<? extends EnumC51171vu> productsFilter) {
        Intrinsics.checkNotNullParameter(productsFilter, "productsFilter");
        this.numberOfCampaigns = num;
        this.modulePlacement = str;
        this.productsFilter = productsFilter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CampaignRecommendationsQueryParams copy$default(CampaignRecommendationsQueryParams campaignRecommendationsQueryParams, Integer num, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = campaignRecommendationsQueryParams.numberOfCampaigns;
        }
        if ((i14 & 2) != 0) {
            str = campaignRecommendationsQueryParams.modulePlacement;
        }
        if ((i14 & 4) != 0) {
            list = campaignRecommendationsQueryParams.productsFilter;
        }
        return campaignRecommendationsQueryParams.copy(num, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getNumberOfCampaigns() {
        return this.numberOfCampaigns;
    }

    /* renamed from: component2, reason: from getter */
    public final String getModulePlacement() {
        return this.modulePlacement;
    }

    @NotNull
    public final List<EnumC51171vu> component3() {
        return this.productsFilter;
    }

    @NotNull
    public final CampaignRecommendationsQueryParams copy(Integer numberOfCampaigns, String modulePlacement, @NotNull List<? extends EnumC51171vu> productsFilter) {
        Intrinsics.checkNotNullParameter(productsFilter, "productsFilter");
        return new CampaignRecommendationsQueryParams(numberOfCampaigns, modulePlacement, productsFilter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampaignRecommendationsQueryParams)) {
            return false;
        }
        CampaignRecommendationsQueryParams campaignRecommendationsQueryParams = (CampaignRecommendationsQueryParams) other;
        return Intrinsics.m123810e(this.numberOfCampaigns, campaignRecommendationsQueryParams.numberOfCampaigns) && Intrinsics.m123810e(this.modulePlacement, campaignRecommendationsQueryParams.modulePlacement) && Intrinsics.m123810e(this.productsFilter, campaignRecommendationsQueryParams.productsFilter);
    }

    public final String getModulePlacement() {
        return this.modulePlacement;
    }

    public final Integer getNumberOfCampaigns() {
        return this.numberOfCampaigns;
    }

    @NotNull
    public final List<EnumC51171vu> getProductsFilter() {
        return this.productsFilter;
    }

    public int hashCode() {
        Integer num = this.numberOfCampaigns;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.modulePlacement;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.productsFilter.hashCode();
    }

    @NotNull
    public String toString() {
        return "CampaignRecommendationsQueryParams(numberOfCampaigns=" + this.numberOfCampaigns + ", modulePlacement=" + this.modulePlacement + ", productsFilter=" + this.productsFilter + ")";
    }

    public /* synthetic */ CampaignRecommendationsQueryParams(Integer num, String str, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? C41062e.m123518e(EnumC51171vu.f205042i) : list);
    }
}
