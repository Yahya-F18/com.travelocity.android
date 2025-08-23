package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CostEstimatorInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b(\u0010\u0018R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b)\u0010\u001eR%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b*\u0010\u001e¨\u0006+"}, m122960d2 = {"Lmd0/q50;", "", "Lma/w0;", "", "destinationRegionId", "", "Lmd0/s50;", "flightInsights", "Lmd0/u50;", "foodInsight", "", "isNewDestinationIdentified", "month", "", "numDays", "numRooms", "numTravelers", "sourceRegionId", "stayInsights", "<init>", "(Lma/w0;Lma/w0;Lma/w0;ZLma/w0;IIILma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "j", "()Z", "e", PhoneLaunchActivity.TAG, "I", "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.q50, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CostEstimatorInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> destinationRegionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CostInsightCollectionInput>> flightInsights;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CostInsightDataInput> foodInsight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isNewDestinationIdentified;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> month;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int numDays;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int numRooms;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int numTravelers;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sourceRegionId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CostInsightCollectionInput>> stayInsights;

    /* JADX WARN: Multi-variable type inference failed */
    public CostEstimatorInput(@NotNull AbstractC46506w0<String> destinationRegionId, @NotNull AbstractC46506w0<? extends List<CostInsightCollectionInput>> flightInsights, @NotNull AbstractC46506w0<CostInsightDataInput> foodInsight, boolean z14, @NotNull AbstractC46506w0<String> month, int i14, int i15, int i16, @NotNull AbstractC46506w0<String> sourceRegionId, @NotNull AbstractC46506w0<? extends List<CostInsightCollectionInput>> stayInsights) {
        Intrinsics.checkNotNullParameter(destinationRegionId, "destinationRegionId");
        Intrinsics.checkNotNullParameter(flightInsights, "flightInsights");
        Intrinsics.checkNotNullParameter(foodInsight, "foodInsight");
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(sourceRegionId, "sourceRegionId");
        Intrinsics.checkNotNullParameter(stayInsights, "stayInsights");
        this.destinationRegionId = destinationRegionId;
        this.flightInsights = flightInsights;
        this.foodInsight = foodInsight;
        this.isNewDestinationIdentified = z14;
        this.month = month;
        this.numDays = i14;
        this.numRooms = i15;
        this.numTravelers = i16;
        this.sourceRegionId = sourceRegionId;
        this.stayInsights = stayInsights;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m156017a() {
        return this.destinationRegionId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<CostInsightCollectionInput>> m156018b() {
        return this.flightInsights;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<CostInsightDataInput> m156019c() {
        return this.foodInsight;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m156020d() {
        return this.month;
    }

    /* renamed from: e, reason: from getter */
    public final int getNumDays() {
        return this.numDays;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CostEstimatorInput)) {
            return false;
        }
        CostEstimatorInput costEstimatorInput = (CostEstimatorInput) other;
        return Intrinsics.m123810e(this.destinationRegionId, costEstimatorInput.destinationRegionId) && Intrinsics.m123810e(this.flightInsights, costEstimatorInput.flightInsights) && Intrinsics.m123810e(this.foodInsight, costEstimatorInput.foodInsight) && this.isNewDestinationIdentified == costEstimatorInput.isNewDestinationIdentified && Intrinsics.m123810e(this.month, costEstimatorInput.month) && this.numDays == costEstimatorInput.numDays && this.numRooms == costEstimatorInput.numRooms && this.numTravelers == costEstimatorInput.numTravelers && Intrinsics.m123810e(this.sourceRegionId, costEstimatorInput.sourceRegionId) && Intrinsics.m123810e(this.stayInsights, costEstimatorInput.stayInsights);
    }

    /* renamed from: f, reason: from getter */
    public final int getNumRooms() {
        return this.numRooms;
    }

    /* renamed from: g, reason: from getter */
    public final int getNumTravelers() {
        return this.numTravelers;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m156024h() {
        return this.sourceRegionId;
    }

    public int hashCode() {
        return (((((((((((((((((this.destinationRegionId.hashCode() * 31) + this.flightInsights.hashCode()) * 31) + this.foodInsight.hashCode()) * 31) + Boolean.hashCode(this.isNewDestinationIdentified)) * 31) + this.month.hashCode()) * 31) + Integer.hashCode(this.numDays)) * 31) + Integer.hashCode(this.numRooms)) * 31) + Integer.hashCode(this.numTravelers)) * 31) + this.sourceRegionId.hashCode()) * 31) + this.stayInsights.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<List<CostInsightCollectionInput>> m156025i() {
        return this.stayInsights;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsNewDestinationIdentified() {
        return this.isNewDestinationIdentified;
    }

    @NotNull
    public String toString() {
        return "CostEstimatorInput(destinationRegionId=" + this.destinationRegionId + ", flightInsights=" + this.flightInsights + ", foodInsight=" + this.foodInsight + ", isNewDestinationIdentified=" + this.isNewDestinationIdentified + ", month=" + this.month + ", numDays=" + this.numDays + ", numRooms=" + this.numRooms + ", numTravelers=" + this.numTravelers + ", sourceRegionId=" + this.sourceRegionId + ", stayInsights=" + this.stayInsights + ")";
    }

    public /* synthetic */ CostEstimatorInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, boolean z14, AbstractC46506w0 abstractC46506w04, int i14, int i15, int i16, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i17 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i17 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, z14, (i17 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, i14, i15, i16, (i17 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i17 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
