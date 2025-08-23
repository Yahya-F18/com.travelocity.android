package bz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.CostInsightCollectionInput;
import md0.CostInsightDataInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010Jh\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b!\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b\"\u0010+¨\u0006,"}, m122960d2 = {"Lbz1/z;", "", "", "isNewLocationIdentified", "", "sourceLabel", "destinationLabel", "Lbz1/c0;", "searchParams", "Lmd0/u50;", "foodInsight", "", "Lmd0/s50;", "stayInsights", "flightInsights", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lbz1/c0;Lmd0/u50;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLjava/lang/String;Ljava/lang/String;Lbz1/c0;Lmd0/u50;Ljava/util/List;Ljava/util/List;)Lbz1/z;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "i", "()Z", "b", "Ljava/lang/String;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lbz1/c0;", PhoneLaunchActivity.TAG, "()Lbz1/c0;", "e", "Lmd0/u50;", "()Lmd0/u50;", "Ljava/util/List;", "h", "()Ljava/util/List;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.z, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCEInputEstimatePayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isNewLocationIdentified;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sourceLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String destinationLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TCESearchParams searchParams;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CostInsightDataInput foodInsight;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<CostInsightCollectionInput> stayInsights;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<CostInsightCollectionInput> flightInsights;

    public TCEInputEstimatePayload() {
        this(false, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: b */
    public static /* synthetic */ TCEInputEstimatePayload m30678b(TCEInputEstimatePayload tCEInputEstimatePayload, boolean z14, String str, String str2, TCESearchParams tCESearchParams, CostInsightDataInput u50Var, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = tCEInputEstimatePayload.isNewLocationIdentified;
        }
        if ((i14 & 2) != 0) {
            str = tCEInputEstimatePayload.sourceLabel;
        }
        if ((i14 & 4) != 0) {
            str2 = tCEInputEstimatePayload.destinationLabel;
        }
        if ((i14 & 8) != 0) {
            tCESearchParams = tCEInputEstimatePayload.searchParams;
        }
        if ((i14 & 16) != 0) {
            u50Var = tCEInputEstimatePayload.foodInsight;
        }
        if ((i14 & 32) != 0) {
            list = tCEInputEstimatePayload.stayInsights;
        }
        if ((i14 & 64) != 0) {
            list2 = tCEInputEstimatePayload.flightInsights;
        }
        List list3 = list;
        List list4 = list2;
        CostInsightDataInput u50Var2 = u50Var;
        String str3 = str2;
        return tCEInputEstimatePayload.m30679a(z14, str, str3, tCESearchParams, u50Var2, list3, list4);
    }

    @NotNull
    /* renamed from: a */
    public final TCEInputEstimatePayload m30679a(boolean isNewLocationIdentified, @NotNull String sourceLabel, @NotNull String destinationLabel, @NotNull TCESearchParams searchParams, CostInsightDataInput foodInsight, List<CostInsightCollectionInput> stayInsights, List<CostInsightCollectionInput> flightInsights) {
        Intrinsics.checkNotNullParameter(sourceLabel, "sourceLabel");
        Intrinsics.checkNotNullParameter(destinationLabel, "destinationLabel");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return new TCEInputEstimatePayload(isNewLocationIdentified, sourceLabel, destinationLabel, searchParams, foodInsight, stayInsights, flightInsights);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDestinationLabel() {
        return this.destinationLabel;
    }

    /* renamed from: d */
    public final List<CostInsightCollectionInput> m30681d() {
        return this.flightInsights;
    }

    /* renamed from: e, reason: from getter */
    public final CostInsightDataInput getFoodInsight() {
        return this.foodInsight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCEInputEstimatePayload)) {
            return false;
        }
        TCEInputEstimatePayload tCEInputEstimatePayload = (TCEInputEstimatePayload) other;
        return this.isNewLocationIdentified == tCEInputEstimatePayload.isNewLocationIdentified && Intrinsics.m123810e(this.sourceLabel, tCEInputEstimatePayload.sourceLabel) && Intrinsics.m123810e(this.destinationLabel, tCEInputEstimatePayload.destinationLabel) && Intrinsics.m123810e(this.searchParams, tCEInputEstimatePayload.searchParams) && Intrinsics.m123810e(this.foodInsight, tCEInputEstimatePayload.foodInsight) && Intrinsics.m123810e(this.stayInsights, tCEInputEstimatePayload.stayInsights) && Intrinsics.m123810e(this.flightInsights, tCEInputEstimatePayload.flightInsights);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TCESearchParams getSearchParams() {
        return this.searchParams;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getSourceLabel() {
        return this.sourceLabel;
    }

    /* renamed from: h */
    public final List<CostInsightCollectionInput> m30685h() {
        return this.stayInsights;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.isNewLocationIdentified) * 31) + this.sourceLabel.hashCode()) * 31) + this.destinationLabel.hashCode()) * 31) + this.searchParams.hashCode()) * 31;
        CostInsightDataInput u50Var = this.foodInsight;
        int iHashCode2 = (iHashCode + (u50Var == null ? 0 : u50Var.hashCode())) * 31;
        List<CostInsightCollectionInput> list = this.stayInsights;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<CostInsightCollectionInput> list2 = this.flightInsights;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsNewLocationIdentified() {
        return this.isNewLocationIdentified;
    }

    @NotNull
    public String toString() {
        return "TCEInputEstimatePayload(isNewLocationIdentified=" + this.isNewLocationIdentified + ", sourceLabel=" + this.sourceLabel + ", destinationLabel=" + this.destinationLabel + ", searchParams=" + this.searchParams + ", foodInsight=" + this.foodInsight + ", stayInsights=" + this.stayInsights + ", flightInsights=" + this.flightInsights + ")";
    }

    public TCEInputEstimatePayload(boolean z14, @NotNull String sourceLabel, @NotNull String destinationLabel, @NotNull TCESearchParams searchParams, CostInsightDataInput u50Var, List<CostInsightCollectionInput> list, List<CostInsightCollectionInput> list2) {
        Intrinsics.checkNotNullParameter(sourceLabel, "sourceLabel");
        Intrinsics.checkNotNullParameter(destinationLabel, "destinationLabel");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.isNewLocationIdentified = z14;
        this.sourceLabel = sourceLabel;
        this.destinationLabel = destinationLabel;
        this.searchParams = searchParams;
        this.foodInsight = u50Var;
        this.stayInsights = list;
        this.flightInsights = list2;
    }

    public /* synthetic */ TCEInputEstimatePayload(boolean z14, String str, String str2, TCESearchParams tCESearchParams, CostInsightDataInput u50Var, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? "" : str, (i14 & 4) == 0 ? str2 : "", (i14 & 8) != 0 ? new TCESearchParams(null, null, null, 0, 0, 0, 63, null) : tCESearchParams, (i14 & 16) != 0 ? null : u50Var, (i14 & 32) != 0 ? null : list, (i14 & 64) != 0 ? null : list2);
    }
}
