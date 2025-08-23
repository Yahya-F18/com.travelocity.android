package li1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityReviewsSummary;

/* compiled from: LXOverviewDataModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, m122960d2 = {"Lli1/l;", "", "Lwk/h7$a;", "averageScore", "Lwk/h7$b;", "disclaimer", "", "sectionRef", "<init>", "(Lwk/h7$a;Lwk/h7$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwk/h7$a;", "getAverageScore", "()Lwk/h7$a;", "b", "Lwk/h7$b;", "getDisclaimer", "()Lwk/h7$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getSectionRef", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.l, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXReviewSummary {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityReviewsSummary.AverageScore averageScore;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityReviewsSummary.Disclaimer disclaimer;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String sectionRef;

    public LXReviewSummary(@NotNull ActivityReviewsSummary.AverageScore averageScore, ActivityReviewsSummary.Disclaimer disclaimer, String str) {
        Intrinsics.checkNotNullParameter(averageScore, "averageScore");
        this.averageScore = averageScore;
        this.disclaimer = disclaimer;
        this.sectionRef = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewSummary)) {
            return false;
        }
        LXReviewSummary lXReviewSummary = (LXReviewSummary) other;
        return Intrinsics.m123810e(this.averageScore, lXReviewSummary.averageScore) && Intrinsics.m123810e(this.disclaimer, lXReviewSummary.disclaimer) && Intrinsics.m123810e(this.sectionRef, lXReviewSummary.sectionRef);
    }

    public int hashCode() {
        int iHashCode = this.averageScore.hashCode() * 31;
        ActivityReviewsSummary.Disclaimer disclaimer = this.disclaimer;
        int iHashCode2 = (iHashCode + (disclaimer == null ? 0 : disclaimer.hashCode())) * 31;
        String str = this.sectionRef;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXReviewSummary(averageScore=" + this.averageScore + ", disclaimer=" + this.disclaimer + ", sectionRef=" + this.sectionRef + ")";
    }
}
