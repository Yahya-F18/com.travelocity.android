package jh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, m122960d2 = {"Ljh1/a;", "", "", "activityId", "Lmd0/d1;", "dateRange", "Ljh1/c;", "dialogData", "Lke/l;", "analytics", "<init>", "(Ljava/lang/String;Lmd0/d1;Ljh1/c;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/d1;", "Ljh1/c;", "d", "()Ljh1/c;", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DetailClickAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityDateRangeInput dateRange;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DialogData dialogData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    public DetailClickAction(String str, ActivityDateRangeInput activityDateRangeInput, DialogData dialogData, ClientSideAnalytics clientSideAnalytics) {
        this.activityId = str;
        this.dateRange = activityDateRangeInput;
        this.dialogData = dialogData;
        this.analytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final ActivityDateRangeInput getDateRange() {
        return this.dateRange;
    }

    /* renamed from: d, reason: from getter */
    public final DialogData getDialogData() {
        return this.dialogData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailClickAction)) {
            return false;
        }
        DetailClickAction detailClickAction = (DetailClickAction) other;
        return Intrinsics.m123810e(this.activityId, detailClickAction.activityId) && Intrinsics.m123810e(this.dateRange, detailClickAction.dateRange) && Intrinsics.m123810e(this.dialogData, detailClickAction.dialogData) && Intrinsics.m123810e(this.analytics, detailClickAction.analytics);
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ActivityDateRangeInput activityDateRangeInput = this.dateRange;
        int iHashCode2 = (iHashCode + (activityDateRangeInput == null ? 0 : activityDateRangeInput.hashCode())) * 31;
        DialogData dialogData = this.dialogData;
        int iHashCode3 = (iHashCode2 + (dialogData == null ? 0 : dialogData.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode3 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetailClickAction(activityId=" + this.activityId + ", dateRange=" + this.dateRange + ", dialogData=" + this.dialogData + ", analytics=" + this.analytics + ")";
    }
}
