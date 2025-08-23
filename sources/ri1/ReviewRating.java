package ri1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDisclaimerDialogObject;

/* compiled from: LXReviewsDataModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lri1/f;", "", "Lge/c9;", "rating", "superlative", "", "total", "Lwk/v0;", "disclaimer", "<init>", "(Lge/c9;Lge/c9;Ljava/lang/String;Lwk/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/c9;", "b", "()Lge/c9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getTotal", "d", "Lwk/v0;", "()Lwk/v0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ri1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ReviewRating {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText rating;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText superlative;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String total;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityDisclaimerDialogObject disclaimer;

    public ReviewRating(EgdsStylizedText egdsStylizedText, EgdsStylizedText egdsStylizedText2, String str, ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
        this.rating = egdsStylizedText;
        this.superlative = egdsStylizedText2;
        this.total = str;
        this.disclaimer = activityDisclaimerDialogObject;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityDisclaimerDialogObject getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStylizedText getRating() {
        return this.rating;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsStylizedText getSuperlative() {
        return this.superlative;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewRating)) {
            return false;
        }
        ReviewRating reviewRating = (ReviewRating) other;
        return Intrinsics.m123810e(this.rating, reviewRating.rating) && Intrinsics.m123810e(this.superlative, reviewRating.superlative) && Intrinsics.m123810e(this.total, reviewRating.total) && Intrinsics.m123810e(this.disclaimer, reviewRating.disclaimer);
    }

    public int hashCode() {
        EgdsStylizedText egdsStylizedText = this.rating;
        int iHashCode = (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode()) * 31;
        EgdsStylizedText egdsStylizedText2 = this.superlative;
        int iHashCode2 = (iHashCode + (egdsStylizedText2 == null ? 0 : egdsStylizedText2.hashCode())) * 31;
        String str = this.total;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject = this.disclaimer;
        return iHashCode3 + (activityDisclaimerDialogObject != null ? activityDisclaimerDialogObject.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewRating(rating=" + this.rating + ", superlative=" + this.superlative + ", total=" + this.total + ", disclaimer=" + this.disclaimer + ")";
    }
}
