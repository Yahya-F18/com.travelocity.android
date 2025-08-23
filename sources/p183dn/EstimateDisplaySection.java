package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EstimateDisplaySection.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0019\"\u001eB?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldn/i5;", "Lma/m0;", "", "analyticsPayload", "totalTripEstimate", "perTravelerEstimate", "", "Ldn/i5$a;", "estimatePerCategory", "Ldn/i5$c;", "moreInfoTrigger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ldn/i5$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "Ljava/util/List;", "b", "()Ljava/util/List;", "h", "Ldn/i5$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldn/i5$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.i5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EstimateDisplaySection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String analyticsPayload;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String totalTripEstimate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String perTravelerEstimate;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<EstimatePerCategory> estimatePerCategory;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MoreInfoTrigger moreInfoTrigger;

    /* compiled from: EstimateDisplaySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/i5$a;", "", "", "__typename", "Ldn/y0;", "costEstimatePerCategoryFragment", "<init>", "(Ljava/lang/String;Ldn/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/y0;", "()Ldn/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.i5$a, reason: from toString */
    public static final /* data */ class EstimatePerCategory {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CostEstimatePerCategoryFragment costEstimatePerCategoryFragment;

        public EstimatePerCategory(@NotNull String __typename, @NotNull CostEstimatePerCategoryFragment costEstimatePerCategoryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(costEstimatePerCategoryFragment, "costEstimatePerCategoryFragment");
            this.__typename = __typename;
            this.costEstimatePerCategoryFragment = costEstimatePerCategoryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CostEstimatePerCategoryFragment getCostEstimatePerCategoryFragment() {
            return this.costEstimatePerCategoryFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EstimatePerCategory)) {
                return false;
            }
            EstimatePerCategory estimatePerCategory = (EstimatePerCategory) other;
            return Intrinsics.m123810e(this.__typename, estimatePerCategory.__typename) && Intrinsics.m123810e(this.costEstimatePerCategoryFragment, estimatePerCategory.costEstimatePerCategoryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.costEstimatePerCategoryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EstimatePerCategory(__typename=" + this.__typename + ", costEstimatePerCategoryFragment=" + this.costEstimatePerCategoryFragment + ")";
        }
    }

    /* compiled from: EstimateDisplaySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/i5$b;", "", "", "__typename", "Ldn/f5;", "egdsMoreInfoTrigger", "<init>", "(Ljava/lang/String;Ldn/f5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/f5;", "()Ldn/f5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.i5$b, reason: from toString */
    public static final /* data */ class MoreInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsMoreInfoTrigger egdsMoreInfoTrigger;

        public MoreInfo(@NotNull String __typename, @NotNull EgdsMoreInfoTrigger egdsMoreInfoTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsMoreInfoTrigger, "egdsMoreInfoTrigger");
            this.__typename = __typename;
            this.egdsMoreInfoTrigger = egdsMoreInfoTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsMoreInfoTrigger getEgdsMoreInfoTrigger() {
            return this.egdsMoreInfoTrigger;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoreInfo)) {
                return false;
            }
            MoreInfo moreInfo = (MoreInfo) other;
            return Intrinsics.m123810e(this.__typename, moreInfo.__typename) && Intrinsics.m123810e(this.egdsMoreInfoTrigger, moreInfo.egdsMoreInfoTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsMoreInfoTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "MoreInfo(__typename=" + this.__typename + ", egdsMoreInfoTrigger=" + this.egdsMoreInfoTrigger + ")";
        }
    }

    /* compiled from: EstimateDisplaySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Ldn/i5$c;", "", "Ldn/i5$b;", "moreInfo", "", "moreInfoAnalytics", "moreInfoTriggerActionAnalytics", "<init>", "(Ldn/i5$b;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldn/i5$b;", "()Ldn/i5$b;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.i5$c, reason: from toString */
    public static final /* data */ class MoreInfoTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final MoreInfo moreInfo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String moreInfoAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String moreInfoTriggerActionAnalytics;

        public MoreInfoTrigger(MoreInfo moreInfo, String str, String str2) {
            this.moreInfo = moreInfo;
            this.moreInfoAnalytics = str;
            this.moreInfoTriggerActionAnalytics = str2;
        }

        /* renamed from: a, reason: from getter */
        public final MoreInfo getMoreInfo() {
            return this.moreInfo;
        }

        /* renamed from: b, reason: from getter */
        public final String getMoreInfoAnalytics() {
            return this.moreInfoAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getMoreInfoTriggerActionAnalytics() {
            return this.moreInfoTriggerActionAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoreInfoTrigger)) {
                return false;
            }
            MoreInfoTrigger moreInfoTrigger = (MoreInfoTrigger) other;
            return Intrinsics.m123810e(this.moreInfo, moreInfoTrigger.moreInfo) && Intrinsics.m123810e(this.moreInfoAnalytics, moreInfoTrigger.moreInfoAnalytics) && Intrinsics.m123810e(this.moreInfoTriggerActionAnalytics, moreInfoTrigger.moreInfoTriggerActionAnalytics);
        }

        public int hashCode() {
            MoreInfo moreInfo = this.moreInfo;
            int iHashCode = (moreInfo == null ? 0 : moreInfo.hashCode()) * 31;
            String str = this.moreInfoAnalytics;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.moreInfoTriggerActionAnalytics;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MoreInfoTrigger(moreInfo=" + this.moreInfo + ", moreInfoAnalytics=" + this.moreInfoAnalytics + ", moreInfoTriggerActionAnalytics=" + this.moreInfoTriggerActionAnalytics + ")";
        }
    }

    public EstimateDisplaySection(String str, String str2, String str3, List<EstimatePerCategory> list, MoreInfoTrigger moreInfoTrigger) {
        this.analyticsPayload = str;
        this.totalTripEstimate = str2;
        this.perTravelerEstimate = str3;
        this.estimatePerCategory = list;
        this.moreInfoTrigger = moreInfoTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final String getAnalyticsPayload() {
        return this.analyticsPayload;
    }

    /* renamed from: b */
    public final List<EstimatePerCategory> m66045b() {
        return this.estimatePerCategory;
    }

    /* renamed from: c, reason: from getter */
    public final MoreInfoTrigger getMoreInfoTrigger() {
        return this.moreInfoTrigger;
    }

    /* renamed from: d, reason: from getter */
    public final String getPerTravelerEstimate() {
        return this.perTravelerEstimate;
    }

    /* renamed from: e, reason: from getter */
    public final String getTotalTripEstimate() {
        return this.totalTripEstimate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimateDisplaySection)) {
            return false;
        }
        EstimateDisplaySection estimateDisplaySection = (EstimateDisplaySection) other;
        return Intrinsics.m123810e(this.analyticsPayload, estimateDisplaySection.analyticsPayload) && Intrinsics.m123810e(this.totalTripEstimate, estimateDisplaySection.totalTripEstimate) && Intrinsics.m123810e(this.perTravelerEstimate, estimateDisplaySection.perTravelerEstimate) && Intrinsics.m123810e(this.estimatePerCategory, estimateDisplaySection.estimatePerCategory) && Intrinsics.m123810e(this.moreInfoTrigger, estimateDisplaySection.moreInfoTrigger);
    }

    public int hashCode() {
        String str = this.analyticsPayload;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totalTripEstimate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.perTravelerEstimate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<EstimatePerCategory> list = this.estimatePerCategory;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        MoreInfoTrigger moreInfoTrigger = this.moreInfoTrigger;
        return iHashCode4 + (moreInfoTrigger != null ? moreInfoTrigger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EstimateDisplaySection(analyticsPayload=" + this.analyticsPayload + ", totalTripEstimate=" + this.totalTripEstimate + ", perTravelerEstimate=" + this.perTravelerEstimate + ", estimatePerCategory=" + this.estimatePerCategory + ", moreInfoTrigger=" + this.moreInfoTrigger + ")";
    }
}
