package p707wk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityReviewSummary.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018#\u001fB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\r¨\u0006&"}, m122960d2 = {"Lwk/c7;", "Lma/m0;", "Lwk/c7$a;", "averageScore", "Lwk/c7$c;", "reviewSuperlative", "Lwk/c7$b;", "disclaimer", "", "reviewCountMessage", "<init>", "(Lwk/c7$a;Lwk/c7$c;Lwk/c7$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwk/c7$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwk/c7$a;", "e", "Lwk/c7$c;", "()Lwk/c7$c;", PhoneLaunchActivity.TAG, "Lwk/c7$b;", "b", "()Lwk/c7$b;", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getReviewCountMessage$annotations", "()V", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.c7, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityReviewSummary implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AverageScore averageScore;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ReviewSuperlative reviewSuperlative;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Disclaimer disclaimer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String reviewCountMessage;

    /* compiled from: ActivityReviewSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/c7$a;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.c7$a, reason: from toString */
    public static final /* data */ class AverageScore {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        public AverageScore(@NotNull String __typename, EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof AverageScore)) {
                return false;
            }
            AverageScore averageScore = (AverageScore) other;
            return Intrinsics.m123810e(this.__typename, averageScore.__typename) && Intrinsics.m123810e(this.egdsStylizedText, averageScore.egdsStylizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            return iHashCode + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "AverageScore(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: ActivityReviewSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/c7$b;", "", "", "__typename", "Lwk/v0;", "activityDisclaimerDialogObject", "<init>", "(Ljava/lang/String;Lwk/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/v0;", "()Lwk/v0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.c7$b, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityDisclaimerDialogObject activityDisclaimerDialogObject;

        public Disclaimer(@NotNull String __typename, @NotNull ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityDisclaimerDialogObject, "activityDisclaimerDialogObject");
            this.__typename = __typename;
            this.activityDisclaimerDialogObject = activityDisclaimerDialogObject;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityDisclaimerDialogObject getActivityDisclaimerDialogObject() {
            return this.activityDisclaimerDialogObject;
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
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.__typename, disclaimer.__typename) && Intrinsics.m123810e(this.activityDisclaimerDialogObject, disclaimer.activityDisclaimerDialogObject);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityDisclaimerDialogObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(__typename=" + this.__typename + ", activityDisclaimerDialogObject=" + this.activityDisclaimerDialogObject + ")";
        }
    }

    /* compiled from: ActivityReviewSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/c7$c;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.c7$c, reason: from toString */
    public static final /* data */ class ReviewSuperlative {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public ReviewSuperlative(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof ReviewSuperlative)) {
                return false;
            }
            ReviewSuperlative reviewSuperlative = (ReviewSuperlative) other;
            return Intrinsics.m123810e(this.__typename, reviewSuperlative.__typename) && Intrinsics.m123810e(this.egdsStylizedText, reviewSuperlative.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewSuperlative(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    public ActivityReviewSummary(@NotNull AverageScore averageScore, ReviewSuperlative reviewSuperlative, Disclaimer disclaimer, String str) {
        Intrinsics.checkNotNullParameter(averageScore, "averageScore");
        this.averageScore = averageScore;
        this.reviewSuperlative = reviewSuperlative;
        this.disclaimer = disclaimer;
        this.reviewCountMessage = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AverageScore getAverageScore() {
        return this.averageScore;
    }

    /* renamed from: b, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: c, reason: from getter */
    public final String getReviewCountMessage() {
        return this.reviewCountMessage;
    }

    /* renamed from: d, reason: from getter */
    public final ReviewSuperlative getReviewSuperlative() {
        return this.reviewSuperlative;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityReviewSummary)) {
            return false;
        }
        ActivityReviewSummary activityReviewSummary = (ActivityReviewSummary) other;
        return Intrinsics.m123810e(this.averageScore, activityReviewSummary.averageScore) && Intrinsics.m123810e(this.reviewSuperlative, activityReviewSummary.reviewSuperlative) && Intrinsics.m123810e(this.disclaimer, activityReviewSummary.disclaimer) && Intrinsics.m123810e(this.reviewCountMessage, activityReviewSummary.reviewCountMessage);
    }

    public int hashCode() {
        int iHashCode = this.averageScore.hashCode() * 31;
        ReviewSuperlative reviewSuperlative = this.reviewSuperlative;
        int iHashCode2 = (iHashCode + (reviewSuperlative == null ? 0 : reviewSuperlative.hashCode())) * 31;
        Disclaimer disclaimer = this.disclaimer;
        int iHashCode3 = (iHashCode2 + (disclaimer == null ? 0 : disclaimer.hashCode())) * 31;
        String str = this.reviewCountMessage;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityReviewSummary(averageScore=" + this.averageScore + ", reviewSuperlative=" + this.reviewSuperlative + ", disclaimer=" + this.disclaimer + ", reviewCountMessage=" + this.reviewCountMessage + ")";
    }
}
