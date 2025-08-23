package hi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferTravelerStepInputData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lhi1/c;", "", "", "toolBarHeading", "Lhi1/f1;", "travelerStepInputData", "Lge/m1;", "doneButton", "Lke/l;", "closeAnalytics", "<init>", "(Ljava/lang/String;Lhi1/f1;Lge/m1;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lhi1/f1;", "d", "()Lhi1/f1;", "Lge/m1;", "()Lge/m1;", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hi1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityTravelerStepInputDialogData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String toolBarHeading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelerStepInputData travelerStepInputData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsButton doneButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeAnalytics;

    public ActivityTravelerStepInputDialogData(String str, @NotNull TravelerStepInputData travelerStepInputData, EgdsButton egdsButton, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(travelerStepInputData, "travelerStepInputData");
        this.toolBarHeading = str;
        this.travelerStepInputData = travelerStepInputData;
        this.doneButton = egdsButton;
        this.closeAnalytics = clientSideAnalytics;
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityTravelerStepInputDialogData)) {
            return false;
        }
        ActivityTravelerStepInputDialogData activityTravelerStepInputDialogData = (ActivityTravelerStepInputDialogData) other;
        return Intrinsics.m123810e(this.toolBarHeading, activityTravelerStepInputDialogData.toolBarHeading) && Intrinsics.m123810e(this.travelerStepInputData, activityTravelerStepInputDialogData.travelerStepInputData) && Intrinsics.m123810e(this.doneButton, activityTravelerStepInputDialogData.doneButton) && Intrinsics.m123810e(this.closeAnalytics, activityTravelerStepInputDialogData.closeAnalytics);
    }

    public int hashCode() {
        String str = this.toolBarHeading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.travelerStepInputData.hashCode()) * 31;
        EgdsButton egdsButton = this.doneButton;
        int iHashCode2 = (iHashCode + (egdsButton == null ? 0 : egdsButton.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.closeAnalytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityTravelerStepInputDialogData(toolBarHeading=" + this.toolBarHeading + ", travelerStepInputData=" + this.travelerStepInputData + ", doneButton=" + this.doneButton + ", closeAnalytics=" + this.closeAnalytics + ")";
    }
}
