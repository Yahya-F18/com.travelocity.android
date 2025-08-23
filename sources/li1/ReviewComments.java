package li1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityReviewCommentsDialog;

/* compiled from: LXOverviewDataModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0015\u0010!¨\u0006\""}, m122960d2 = {"Lli1/n;", "", "", "activityId", "Lwk/u6$b;", "dialog", "Lwk/u6$d;", "trigger", "Lke/l;", "analytics", "<init>", "(Ljava/lang/String;Lwk/u6$b;Lwk/u6$d;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getActivityId", "b", "Lwk/u6$b;", "()Lwk/u6$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/u6$d;", "getTrigger", "()Lwk/u6$d;", "d", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.n, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ReviewComments {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityReviewCommentsDialog.Dialog dialog;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityReviewCommentsDialog.Trigger trigger;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    public ReviewComments(String str, ActivityReviewCommentsDialog.Dialog dialog, ActivityReviewCommentsDialog.Trigger trigger, ClientSideAnalytics clientSideAnalytics) {
        this.activityId = str;
        this.dialog = dialog;
        this.trigger = trigger;
        this.analytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityReviewCommentsDialog.Dialog getDialog() {
        return this.dialog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewComments)) {
            return false;
        }
        ReviewComments reviewComments = (ReviewComments) other;
        return Intrinsics.m123810e(this.activityId, reviewComments.activityId) && Intrinsics.m123810e(this.dialog, reviewComments.dialog) && Intrinsics.m123810e(this.trigger, reviewComments.trigger) && Intrinsics.m123810e(this.analytics, reviewComments.analytics);
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ActivityReviewCommentsDialog.Dialog dialog = this.dialog;
        int iHashCode2 = (iHashCode + (dialog == null ? 0 : dialog.hashCode())) * 31;
        ActivityReviewCommentsDialog.Trigger trigger = this.trigger;
        int iHashCode3 = (iHashCode2 + (trigger == null ? 0 : trigger.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode3 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewComments(activityId=" + this.activityId + ", dialog=" + this.dialog + ", trigger=" + this.trigger + ", analytics=" + this.analytics + ")";
    }
}
