package qv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RideShareSummaryModels.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lqv2/e;", "", "Lqv2/d;", "pickUpSelector", "dropOffSelector", "", "showShareLocationSection", "Lqv2/b;", "fullScreenComponentState", "<init>", "(Lqv2/d;Lqv2/d;ZLqv2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqv2/d;Lqv2/d;ZLqv2/b;)Lqv2/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lqv2/d;", "e", "()Lqv2/d;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getShowShareLocationSection", "()Z", "d", "Lqv2/b;", "()Lqv2/b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qv2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class RideShareSummaryState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final RideShareLocationSelector pickUpSelector;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final RideShareLocationSelector dropOffSelector;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showShareLocationSection;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC63245b fullScreenComponentState;

    public RideShareSummaryState(@NotNull RideShareLocationSelector pickUpSelector, @NotNull RideShareLocationSelector dropOffSelector, boolean z14, @NotNull EnumC63245b fullScreenComponentState) {
        Intrinsics.checkNotNullParameter(pickUpSelector, "pickUpSelector");
        Intrinsics.checkNotNullParameter(dropOffSelector, "dropOffSelector");
        Intrinsics.checkNotNullParameter(fullScreenComponentState, "fullScreenComponentState");
        this.pickUpSelector = pickUpSelector;
        this.dropOffSelector = dropOffSelector;
        this.showShareLocationSection = z14;
        this.fullScreenComponentState = fullScreenComponentState;
    }

    /* renamed from: b */
    public static /* synthetic */ RideShareSummaryState m196671b(RideShareSummaryState rideShareSummaryState, RideShareLocationSelector rideShareLocationSelector, RideShareLocationSelector rideShareLocationSelector2, boolean z14, EnumC63245b enumC63245b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            rideShareLocationSelector = rideShareSummaryState.pickUpSelector;
        }
        if ((i14 & 2) != 0) {
            rideShareLocationSelector2 = rideShareSummaryState.dropOffSelector;
        }
        if ((i14 & 4) != 0) {
            z14 = rideShareSummaryState.showShareLocationSection;
        }
        if ((i14 & 8) != 0) {
            enumC63245b = rideShareSummaryState.fullScreenComponentState;
        }
        return rideShareSummaryState.m196672a(rideShareLocationSelector, rideShareLocationSelector2, z14, enumC63245b);
    }

    @NotNull
    /* renamed from: a */
    public final RideShareSummaryState m196672a(@NotNull RideShareLocationSelector pickUpSelector, @NotNull RideShareLocationSelector dropOffSelector, boolean showShareLocationSection, @NotNull EnumC63245b fullScreenComponentState) {
        Intrinsics.checkNotNullParameter(pickUpSelector, "pickUpSelector");
        Intrinsics.checkNotNullParameter(dropOffSelector, "dropOffSelector");
        Intrinsics.checkNotNullParameter(fullScreenComponentState, "fullScreenComponentState");
        return new RideShareSummaryState(pickUpSelector, dropOffSelector, showShareLocationSection, fullScreenComponentState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final RideShareLocationSelector getDropOffSelector() {
        return this.dropOffSelector;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC63245b getFullScreenComponentState() {
        return this.fullScreenComponentState;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final RideShareLocationSelector getPickUpSelector() {
        return this.pickUpSelector;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RideShareSummaryState)) {
            return false;
        }
        RideShareSummaryState rideShareSummaryState = (RideShareSummaryState) other;
        return Intrinsics.m123810e(this.pickUpSelector, rideShareSummaryState.pickUpSelector) && Intrinsics.m123810e(this.dropOffSelector, rideShareSummaryState.dropOffSelector) && this.showShareLocationSection == rideShareSummaryState.showShareLocationSection && this.fullScreenComponentState == rideShareSummaryState.fullScreenComponentState;
    }

    public int hashCode() {
        return (((((this.pickUpSelector.hashCode() * 31) + this.dropOffSelector.hashCode()) * 31) + Boolean.hashCode(this.showShareLocationSection)) * 31) + this.fullScreenComponentState.hashCode();
    }

    @NotNull
    public String toString() {
        return "RideShareSummaryState(pickUpSelector=" + this.pickUpSelector + ", dropOffSelector=" + this.dropOffSelector + ", showShareLocationSection=" + this.showShareLocationSection + ", fullScreenComponentState=" + this.fullScreenComponentState + ")";
    }

    public /* synthetic */ RideShareSummaryState(RideShareLocationSelector rideShareLocationSelector, RideShareLocationSelector rideShareLocationSelector2, boolean z14, EnumC63245b enumC63245b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(rideShareLocationSelector, rideShareLocationSelector2, z14, (i14 & 8) != 0 ? EnumC63245b.f252233g : enumC63245b);
    }
}
