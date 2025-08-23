package s00;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationResultsAnalyticsFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, m122960d2 = {"Ls00/u0;", "Lma/m0;", "", "recommendationId", "resultId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.u0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchLocationResultsAnalyticsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String recommendationId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String resultId;

    public SearchLocationResultsAnalyticsFragment(String str, String str2) {
        this.recommendationId = str;
        this.resultId = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    /* renamed from: b, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationResultsAnalyticsFragment)) {
            return false;
        }
        SearchLocationResultsAnalyticsFragment searchLocationResultsAnalyticsFragment = (SearchLocationResultsAnalyticsFragment) other;
        return Intrinsics.m123810e(this.recommendationId, searchLocationResultsAnalyticsFragment.recommendationId) && Intrinsics.m123810e(this.resultId, searchLocationResultsAnalyticsFragment.resultId);
    }

    public int hashCode() {
        String str = this.recommendationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resultId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationResultsAnalyticsFragment(recommendationId=" + this.recommendationId + ", resultId=" + this.resultId + ")";
    }
}
