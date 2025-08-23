package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.CostInsightCollectionInput;
import md0.CostInsightDataInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001f"}, m122960d2 = {"Lbz1/x;", "", "", "monthId", "", "Lmd0/s50;", "flightInsights", "Lmd0/u50;", "foodInsight", "stayInsights", "<init>", "(Ljava/lang/String;Ljava/util/List;Lmd0/u50;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getMonthId", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/u50;", "()Lmd0/u50;", "d", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.x, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCECostEstimates {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String monthId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<CostInsightCollectionInput> flightInsights;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final CostInsightDataInput foodInsight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<CostInsightCollectionInput> stayInsights;

    public TCECostEstimates(@NotNull String monthId, List<CostInsightCollectionInput> list, CostInsightDataInput costInsightDataInput, List<CostInsightCollectionInput> list2) {
        Intrinsics.checkNotNullParameter(monthId, "monthId");
        this.monthId = monthId;
        this.flightInsights = list;
        this.foodInsight = costInsightDataInput;
        this.stayInsights = list2;
    }

    /* renamed from: a */
    public final List<CostInsightCollectionInput> m30670a() {
        return this.flightInsights;
    }

    /* renamed from: b, reason: from getter */
    public final CostInsightDataInput getFoodInsight() {
        return this.foodInsight;
    }

    /* renamed from: c */
    public final List<CostInsightCollectionInput> m30672c() {
        return this.stayInsights;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCECostEstimates)) {
            return false;
        }
        TCECostEstimates tCECostEstimates = (TCECostEstimates) other;
        return Intrinsics.m123810e(this.monthId, tCECostEstimates.monthId) && Intrinsics.m123810e(this.flightInsights, tCECostEstimates.flightInsights) && Intrinsics.m123810e(this.foodInsight, tCECostEstimates.foodInsight) && Intrinsics.m123810e(this.stayInsights, tCECostEstimates.stayInsights);
    }

    public int hashCode() {
        int iHashCode = this.monthId.hashCode() * 31;
        List<CostInsightCollectionInput> list = this.flightInsights;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CostInsightDataInput costInsightDataInput = this.foodInsight;
        int iHashCode3 = (iHashCode2 + (costInsightDataInput == null ? 0 : costInsightDataInput.hashCode())) * 31;
        List<CostInsightCollectionInput> list2 = this.stayInsights;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TCECostEstimates(monthId=" + this.monthId + ", flightInsights=" + this.flightInsights + ", foodInsight=" + this.foodInsight + ", stayInsights=" + this.stayInsights + ")";
    }
}
