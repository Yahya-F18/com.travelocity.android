package jh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DateInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0018\u0010#R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Ljh1/p;", "", "", "activityId", "Lmd0/fc0;", "dateInput", "Ljh1/c;", "offerDialogData", "Lke/l;", "clientSideAnalytics", "", "Ljh1/o;", "travelers", "<init>", "(Ljava/lang/String;Lmd0/fc0;Ljh1/c;Lke/l;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getActivityId", "b", "Lmd0/fc0;", "()Lmd0/fc0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljh1/c;", "()Ljh1/c;", "d", "Lke/l;", "()Lke/l;", "e", "Ljava/util/List;", "getTravelers", "()Ljava/util/List;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TripAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DateInput dateInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DialogData offerDialogData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Travelers> travelers;

    public TripAction(@NotNull String activityId, DateInput dateInput, DialogData dialogData, ClientSideAnalytics clientSideAnalytics, @NotNull List<Travelers> travelers) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        this.activityId = activityId;
        this.dateInput = dateInput;
        this.offerDialogData = dialogData;
        this.clientSideAnalytics = clientSideAnalytics;
        this.travelers = travelers;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final DateInput getDateInput() {
        return this.dateInput;
    }

    /* renamed from: c, reason: from getter */
    public final DialogData getOfferDialogData() {
        return this.offerDialogData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripAction)) {
            return false;
        }
        TripAction tripAction = (TripAction) other;
        return Intrinsics.m123810e(this.activityId, tripAction.activityId) && Intrinsics.m123810e(this.dateInput, tripAction.dateInput) && Intrinsics.m123810e(this.offerDialogData, tripAction.offerDialogData) && Intrinsics.m123810e(this.clientSideAnalytics, tripAction.clientSideAnalytics) && Intrinsics.m123810e(this.travelers, tripAction.travelers);
    }

    public int hashCode() {
        int iHashCode = this.activityId.hashCode() * 31;
        DateInput dateInput = this.dateInput;
        int iHashCode2 = (iHashCode + (dateInput == null ? 0 : dateInput.hashCode())) * 31;
        DialogData dialogData = this.offerDialogData;
        int iHashCode3 = (iHashCode2 + (dialogData == null ? 0 : dialogData.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return ((iHashCode3 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0)) * 31) + this.travelers.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripAction(activityId=" + this.activityId + ", dateInput=" + this.dateInput + ", offerDialogData=" + this.offerDialogData + ", clientSideAnalytics=" + this.clientSideAnalytics + ", travelers=" + this.travelers + ")";
    }
}
