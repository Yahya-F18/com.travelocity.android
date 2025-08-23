package ci1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityFakeInputDialogTrigger;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0017\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Lci1/b;", "", "", "toolBarHeading", "Lci1/w;", "travelerStepInputData", "Lge/m1;", "doneButton", "Lke/l;", "closeAnalytics", "Lwk/k1;", "trigger", "<init>", "(Ljava/lang/String;Lci1/w;Lge/m1;Lke/l;Lwk/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lci1/w;", "d", "()Lci1/w;", "Lge/m1;", "()Lge/m1;", "Lke/l;", "()Lke/l;", "e", "Lwk/k1;", "()Lwk/k1;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityTravelerSelectorDialog {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String toolBarHeading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelerStepInputData travelerStepInputData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsButton doneButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActivityFakeInputDialogTrigger trigger;

    public ActivityTravelerSelectorDialog(String str, @NotNull TravelerStepInputData travelerStepInputData, EgdsButton egdsButton, ClientSideAnalytics clientSideAnalytics, ActivityFakeInputDialogTrigger activityFakeInputDialogTrigger) {
        Intrinsics.checkNotNullParameter(travelerStepInputData, "travelerStepInputData");
        this.toolBarHeading = str;
        this.travelerStepInputData = travelerStepInputData;
        this.doneButton = egdsButton;
        this.closeAnalytics = clientSideAnalytics;
        this.trigger = activityFakeInputDialogTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsButton getDoneButton() {
        return this.doneButton;
    }

    /* renamed from: c, reason: from getter */
    public final String getToolBarHeading() {
        return this.toolBarHeading;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TravelerStepInputData getTravelerStepInputData() {
        return this.travelerStepInputData;
    }

    /* renamed from: e, reason: from getter */
    public final ActivityFakeInputDialogTrigger getTrigger() {
        return this.trigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityTravelerSelectorDialog)) {
            return false;
        }
        ActivityTravelerSelectorDialog activityTravelerSelectorDialog = (ActivityTravelerSelectorDialog) other;
        return Intrinsics.m123810e(this.toolBarHeading, activityTravelerSelectorDialog.toolBarHeading) && Intrinsics.m123810e(this.travelerStepInputData, activityTravelerSelectorDialog.travelerStepInputData) && Intrinsics.m123810e(this.doneButton, activityTravelerSelectorDialog.doneButton) && Intrinsics.m123810e(this.closeAnalytics, activityTravelerSelectorDialog.closeAnalytics) && Intrinsics.m123810e(this.trigger, activityTravelerSelectorDialog.trigger);
    }

    public int hashCode() {
        String str = this.toolBarHeading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.travelerStepInputData.hashCode()) * 31;
        EgdsButton egdsButton = this.doneButton;
        int iHashCode2 = (iHashCode + (egdsButton == null ? 0 : egdsButton.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.closeAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ActivityFakeInputDialogTrigger activityFakeInputDialogTrigger = this.trigger;
        return iHashCode3 + (activityFakeInputDialogTrigger != null ? activityFakeInputDialogTrigger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityTravelerSelectorDialog(toolBarHeading=" + this.toolBarHeading + ", travelerStepInputData=" + this.travelerStepInputData + ", doneButton=" + this.doneButton + ", closeAnalytics=" + this.closeAnalytics + ", trigger=" + this.trigger + ")";
    }
}
