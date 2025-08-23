package da1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendationsItem.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m122960d2 = {"Lda1/d;", "", "", "recommendationId", "recommendationPosition", "presentationDetailsRecommendationName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getRecommendationId", "setRecommendationId", "(Ljava/lang/String;)V", "b", "getRecommendationPosition", "setRecommendationPosition", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPresentationDetailsRecommendationName", "setPresentationDetailsRecommendationName", "d", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: da1.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class RecommendationsItem {

    /* renamed from: e */
    public static final int f74021e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("recommendation_id")
    @NotNull
    public String recommendationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("recommendation_position")
    @NotNull
    public String recommendationPosition;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("presentation_details_recommendation_name")
    public String presentationDetailsRecommendationName;

    public RecommendationsItem(@NotNull String recommendationId, @NotNull String recommendationPosition, String str) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(recommendationPosition, "recommendationPosition");
        this.recommendationId = recommendationId;
        this.recommendationPosition = recommendationPosition;
        this.presentationDetailsRecommendationName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationsItem)) {
            return false;
        }
        RecommendationsItem recommendationsItem = (RecommendationsItem) other;
        return Intrinsics.m123810e(this.recommendationId, recommendationsItem.recommendationId) && Intrinsics.m123810e(this.recommendationPosition, recommendationsItem.recommendationPosition) && Intrinsics.m123810e(this.presentationDetailsRecommendationName, recommendationsItem.presentationDetailsRecommendationName);
    }

    public int hashCode() {
        int iHashCode = ((this.recommendationId.hashCode() * 31) + this.recommendationPosition.hashCode()) * 31;
        String str = this.presentationDetailsRecommendationName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "RecommendationsItem(recommendationId=" + this.recommendationId + ", recommendationPosition=" + this.recommendationPosition + ", presentationDetailsRecommendationName=" + this.presentationDetailsRecommendationName + ")";
    }
}
