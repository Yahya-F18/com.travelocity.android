package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbz1/y;", "", "", "analytics", "totalEstimatedPrice", "estimatedPerTravelerPrice", "", "Lbz1/w;", "estimatedPerCategory", "Lbz1/b0;", "moreInfoTrigger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbz1/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "Lbz1/b0;", "()Lbz1/b0;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.y, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCEEstimatedResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String totalEstimatedPrice;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String estimatedPerTravelerPrice;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TCECategoryPrice> estimatedPerCategory;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TCEMoreInfoTrigger moreInfoTrigger;

    public TCEEstimatedResult(@NotNull String analytics, @NotNull String totalEstimatedPrice, @NotNull String estimatedPerTravelerPrice, @NotNull List<TCECategoryPrice> estimatedPerCategory, @NotNull TCEMoreInfoTrigger moreInfoTrigger) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(totalEstimatedPrice, "totalEstimatedPrice");
        Intrinsics.checkNotNullParameter(estimatedPerTravelerPrice, "estimatedPerTravelerPrice");
        Intrinsics.checkNotNullParameter(estimatedPerCategory, "estimatedPerCategory");
        Intrinsics.checkNotNullParameter(moreInfoTrigger, "moreInfoTrigger");
        this.analytics = analytics;
        this.totalEstimatedPrice = totalEstimatedPrice;
        this.estimatedPerTravelerPrice = estimatedPerTravelerPrice;
        this.estimatedPerCategory = estimatedPerCategory;
        this.moreInfoTrigger = moreInfoTrigger;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<TCECategoryPrice> m30674b() {
        return this.estimatedPerCategory;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEstimatedPerTravelerPrice() {
        return this.estimatedPerTravelerPrice;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TCEMoreInfoTrigger getMoreInfoTrigger() {
        return this.moreInfoTrigger;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTotalEstimatedPrice() {
        return this.totalEstimatedPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCEEstimatedResult)) {
            return false;
        }
        TCEEstimatedResult tCEEstimatedResult = (TCEEstimatedResult) other;
        return Intrinsics.m123810e(this.analytics, tCEEstimatedResult.analytics) && Intrinsics.m123810e(this.totalEstimatedPrice, tCEEstimatedResult.totalEstimatedPrice) && Intrinsics.m123810e(this.estimatedPerTravelerPrice, tCEEstimatedResult.estimatedPerTravelerPrice) && Intrinsics.m123810e(this.estimatedPerCategory, tCEEstimatedResult.estimatedPerCategory) && Intrinsics.m123810e(this.moreInfoTrigger, tCEEstimatedResult.moreInfoTrigger);
    }

    public int hashCode() {
        return (((((((this.analytics.hashCode() * 31) + this.totalEstimatedPrice.hashCode()) * 31) + this.estimatedPerTravelerPrice.hashCode()) * 31) + this.estimatedPerCategory.hashCode()) * 31) + this.moreInfoTrigger.hashCode();
    }

    @NotNull
    public String toString() {
        return "TCEEstimatedResult(analytics=" + this.analytics + ", totalEstimatedPrice=" + this.totalEstimatedPrice + ", estimatedPerTravelerPrice=" + this.estimatedPerTravelerPrice + ", estimatedPerCategory=" + this.estimatedPerCategory + ", moreInfoTrigger=" + this.moreInfoTrigger + ")";
    }
}
