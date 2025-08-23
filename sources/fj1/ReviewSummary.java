package fj1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.List;
import jh1.LXBadgeRating;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDisclaimerDialogObject;

/* compiled from: ActivitySearchResult.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lfj1/m;", "", "", "reviewCount", "", "Lge/c9;", "averageScorePhrasePart", "Lwk/v0;", "disclaimer", "Ljh1/d;", "lxBadgeRating", "<init>", "(Ljava/lang/String;Ljava/util/List;Lwk/v0;Ljh1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/v0;", "()Lwk/v0;", "Ljh1/d;", "()Ljh1/d;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.m, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ReviewSummary {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String reviewCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EgdsStylizedText> averageScorePhrasePart;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityDisclaimerDialogObject disclaimer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LXBadgeRating lxBadgeRating;

    public ReviewSummary(String str, List<EgdsStylizedText> list, ActivityDisclaimerDialogObject activityDisclaimerDialogObject, LXBadgeRating c36637d) {
        this.reviewCount = str;
        this.averageScorePhrasePart = list;
        this.disclaimer = activityDisclaimerDialogObject;
        this.lxBadgeRating = c36637d;
    }

    /* renamed from: a */
    public final List<EgdsStylizedText> m81305a() {
        return this.averageScorePhrasePart;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityDisclaimerDialogObject getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: c, reason: from getter */
    public final LXBadgeRating getLxBadgeRating() {
        return this.lxBadgeRating;
    }

    /* renamed from: d, reason: from getter */
    public final String getReviewCount() {
        return this.reviewCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewSummary)) {
            return false;
        }
        ReviewSummary reviewSummary = (ReviewSummary) other;
        return Intrinsics.m123810e(this.reviewCount, reviewSummary.reviewCount) && Intrinsics.m123810e(this.averageScorePhrasePart, reviewSummary.averageScorePhrasePart) && Intrinsics.m123810e(this.disclaimer, reviewSummary.disclaimer) && Intrinsics.m123810e(this.lxBadgeRating, reviewSummary.lxBadgeRating);
    }

    public int hashCode() {
        String str = this.reviewCount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<EgdsStylizedText> list = this.averageScorePhrasePart;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject = this.disclaimer;
        int iHashCode3 = (iHashCode2 + (activityDisclaimerDialogObject == null ? 0 : activityDisclaimerDialogObject.hashCode())) * 31;
        LXBadgeRating c36637d = this.lxBadgeRating;
        return iHashCode3 + (c36637d != null ? c36637d.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewSummary(reviewCount=" + this.reviewCount + ", averageScorePhrasePart=" + this.averageScorePhrasePart + ", disclaimer=" + this.disclaimer + ", lxBadgeRating=" + this.lxBadgeRating + ")";
    }
}
