package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CostEstimatesFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001c \u0019B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u0017\u0010\u001d¨\u0006#"}, m122960d2 = {"Ldn/b1;", "Lma/m0;", "", "month", "", "Ldn/b1$a;", "flightInsights", "Ldn/b1$b;", "foodInsight", "Ldn/b1$c;", "stayInsights", "<init>", "(Ljava/lang/String;Ljava/util/List;Ldn/b1$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ldn/b1$b;", "b", "()Ldn/b1$b;", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.b1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CostEstimatesFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String month;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<FlightInsight> flightInsights;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FoodInsight foodInsight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<StayInsight> stayInsights;

    /* compiled from: CostEstimatesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/b1$a;", "", "", "__typename", "Ldn/g1;", "costInsightCollectionFragment", "<init>", "(Ljava/lang/String;Ldn/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/g1;", "()Ldn/g1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.b1$a, reason: from toString */
    public static final /* data */ class FlightInsight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CostInsightCollectionFragment costInsightCollectionFragment;

        public FlightInsight(@NotNull String __typename, @NotNull CostInsightCollectionFragment costInsightCollectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(costInsightCollectionFragment, "costInsightCollectionFragment");
            this.__typename = __typename;
            this.costInsightCollectionFragment = costInsightCollectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CostInsightCollectionFragment getCostInsightCollectionFragment() {
            return this.costInsightCollectionFragment;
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
            if (!(other instanceof FlightInsight)) {
                return false;
            }
            FlightInsight flightInsight = (FlightInsight) other;
            return Intrinsics.m123810e(this.__typename, flightInsight.__typename) && Intrinsics.m123810e(this.costInsightCollectionFragment, flightInsight.costInsightCollectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.costInsightCollectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightInsight(__typename=" + this.__typename + ", costInsightCollectionFragment=" + this.costInsightCollectionFragment + ")";
        }
    }

    /* compiled from: CostEstimatesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/b1$b;", "", "", "__typename", "Ldn/j1;", "costInsightDataFragment", "<init>", "(Ljava/lang/String;Ldn/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/j1;", "()Ldn/j1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.b1$b, reason: from toString */
    public static final /* data */ class FoodInsight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CostInsightDataFragment costInsightDataFragment;

        public FoodInsight(@NotNull String __typename, @NotNull CostInsightDataFragment costInsightDataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(costInsightDataFragment, "costInsightDataFragment");
            this.__typename = __typename;
            this.costInsightDataFragment = costInsightDataFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CostInsightDataFragment getCostInsightDataFragment() {
            return this.costInsightDataFragment;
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
            if (!(other instanceof FoodInsight)) {
                return false;
            }
            FoodInsight foodInsight = (FoodInsight) other;
            return Intrinsics.m123810e(this.__typename, foodInsight.__typename) && Intrinsics.m123810e(this.costInsightDataFragment, foodInsight.costInsightDataFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.costInsightDataFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FoodInsight(__typename=" + this.__typename + ", costInsightDataFragment=" + this.costInsightDataFragment + ")";
        }
    }

    /* compiled from: CostEstimatesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/b1$c;", "", "", "__typename", "Ldn/g1;", "costInsightCollectionFragment", "<init>", "(Ljava/lang/String;Ldn/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/g1;", "()Ldn/g1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.b1$c, reason: from toString */
    public static final /* data */ class StayInsight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CostInsightCollectionFragment costInsightCollectionFragment;

        public StayInsight(@NotNull String __typename, @NotNull CostInsightCollectionFragment costInsightCollectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(costInsightCollectionFragment, "costInsightCollectionFragment");
            this.__typename = __typename;
            this.costInsightCollectionFragment = costInsightCollectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CostInsightCollectionFragment getCostInsightCollectionFragment() {
            return this.costInsightCollectionFragment;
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
            if (!(other instanceof StayInsight)) {
                return false;
            }
            StayInsight stayInsight = (StayInsight) other;
            return Intrinsics.m123810e(this.__typename, stayInsight.__typename) && Intrinsics.m123810e(this.costInsightCollectionFragment, stayInsight.costInsightCollectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.costInsightCollectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StayInsight(__typename=" + this.__typename + ", costInsightCollectionFragment=" + this.costInsightCollectionFragment + ")";
        }
    }

    public CostEstimatesFragment(String str, List<FlightInsight> list, FoodInsight foodInsight, List<StayInsight> list2) {
        this.month = str;
        this.flightInsights = list;
        this.foodInsight = foodInsight;
        this.stayInsights = list2;
    }

    /* renamed from: a */
    public final List<FlightInsight> m65749a() {
        return this.flightInsights;
    }

    /* renamed from: b, reason: from getter */
    public final FoodInsight getFoodInsight() {
        return this.foodInsight;
    }

    /* renamed from: c, reason: from getter */
    public final String getMonth() {
        return this.month;
    }

    /* renamed from: d */
    public final List<StayInsight> m65752d() {
        return this.stayInsights;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CostEstimatesFragment)) {
            return false;
        }
        CostEstimatesFragment costEstimatesFragment = (CostEstimatesFragment) other;
        return Intrinsics.m123810e(this.month, costEstimatesFragment.month) && Intrinsics.m123810e(this.flightInsights, costEstimatesFragment.flightInsights) && Intrinsics.m123810e(this.foodInsight, costEstimatesFragment.foodInsight) && Intrinsics.m123810e(this.stayInsights, costEstimatesFragment.stayInsights);
    }

    public int hashCode() {
        String str = this.month;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<FlightInsight> list = this.flightInsights;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        FoodInsight foodInsight = this.foodInsight;
        int iHashCode3 = (iHashCode2 + (foodInsight == null ? 0 : foodInsight.hashCode())) * 31;
        List<StayInsight> list2 = this.stayInsights;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CostEstimatesFragment(month=" + this.month + ", flightInsights=" + this.flightInsights + ", foodInsight=" + this.foodInsight + ", stayInsights=" + this.stayInsights + ")";
    }
}
