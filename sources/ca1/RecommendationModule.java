package ca1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendationModule.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lca1/c;", "", "", "egRecommendationResponseId", "", "Lca1/d;", "recommendations", "<init>", "(Ljava/lang/String;[Lca1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEgRecommendationResponseId", "setEgRecommendationResponseId", "(Ljava/lang/String;)V", "b", "[Lca1/d;", "()[Lca1/d;", "setRecommendations", "([Lca1/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ca1.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class RecommendationModule {

    /* renamed from: d */
    public static final int f39972d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("eg_recommendation_response_id")
    @NotNull
    public String egRecommendationResponseId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("recommendations")
    @NotNull
    public RecommendationsItem[] recommendations;

    public RecommendationModule(@NotNull String egRecommendationResponseId, @NotNull RecommendationsItem[] recommendations) {
        Intrinsics.checkNotNullParameter(egRecommendationResponseId, "egRecommendationResponseId");
        Intrinsics.checkNotNullParameter(recommendations, "recommendations");
        this.egRecommendationResponseId = egRecommendationResponseId;
        this.recommendations = recommendations;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final RecommendationsItem[] getRecommendations() {
        return this.recommendations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationModule)) {
            return false;
        }
        RecommendationModule recommendationModule = (RecommendationModule) other;
        return Intrinsics.m123810e(this.egRecommendationResponseId, recommendationModule.egRecommendationResponseId) && Intrinsics.m123810e(this.recommendations, recommendationModule.recommendations);
    }

    public int hashCode() {
        return (this.egRecommendationResponseId.hashCode() * 31) + Arrays.hashCode(this.recommendations);
    }

    @NotNull
    public String toString() {
        return "RecommendationModule(egRecommendationResponseId=" + this.egRecommendationResponseId + ", recommendations=" + Arrays.toString(this.recommendations) + ")";
    }
}
