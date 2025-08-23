package ly;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.p32;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceInsightTrackingView.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0016\u0010#¨\u0006$"}, m122960d2 = {"Lly/g;", "Lma/m0;", "", "Lly/g$a;", "actions", "", "showBottomSheet", "", "subscriptionId", "Lmd0/p32;", "subscriptionStatus", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Lmd0/p32;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/p32;", "()Lmd0/p32;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly.g, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingPriceInsightTrackingView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Action> actions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean showBottomSheet;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String subscriptionId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final p32 subscriptionStatus;

    /* compiled from: LodgingPriceInsightTrackingView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lly/g$a;", "", "", "__typename", "Lly/a;", "lodgingPriceInsightTrackingAction", "<init>", "(Ljava/lang/String;Lly/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lly/a;", "()Lly/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ly.g$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingPriceInsightTrackingAction lodgingPriceInsightTrackingAction;

        public Action(@NotNull String __typename, @NotNull LodgingPriceInsightTrackingAction lodgingPriceInsightTrackingAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPriceInsightTrackingAction, "lodgingPriceInsightTrackingAction");
            this.__typename = __typename;
            this.lodgingPriceInsightTrackingAction = lodgingPriceInsightTrackingAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingPriceInsightTrackingAction getLodgingPriceInsightTrackingAction() {
            return this.lodgingPriceInsightTrackingAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.lodgingPriceInsightTrackingAction, action.lodgingPriceInsightTrackingAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingPriceInsightTrackingAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", lodgingPriceInsightTrackingAction=" + this.lodgingPriceInsightTrackingAction + ")";
        }
    }

    public LodgingPriceInsightTrackingView(List<Action> list, Boolean bool, String str, @NotNull p32 subscriptionStatus) {
        Intrinsics.checkNotNullParameter(subscriptionStatus, "subscriptionStatus");
        this.actions = list;
        this.showBottomSheet = bool;
        this.subscriptionId = str;
        this.subscriptionStatus = subscriptionStatus;
    }

    /* renamed from: a */
    public final List<Action> m143580a() {
        return this.actions;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getShowBottomSheet() {
        return this.showBottomSheet;
    }

    /* renamed from: c, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final p32 getSubscriptionStatus() {
        return this.subscriptionStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPriceInsightTrackingView)) {
            return false;
        }
        LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView = (LodgingPriceInsightTrackingView) other;
        return Intrinsics.m123810e(this.actions, lodgingPriceInsightTrackingView.actions) && Intrinsics.m123810e(this.showBottomSheet, lodgingPriceInsightTrackingView.showBottomSheet) && Intrinsics.m123810e(this.subscriptionId, lodgingPriceInsightTrackingView.subscriptionId) && this.subscriptionStatus == lodgingPriceInsightTrackingView.subscriptionStatus;
    }

    public int hashCode() {
        List<Action> list = this.actions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.showBottomSheet;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.subscriptionId;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.subscriptionStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingPriceInsightTrackingView(actions=" + this.actions + ", showBottomSheet=" + this.showBottomSheet + ", subscriptionId=" + this.subscriptionId + ", subscriptionStatus=" + this.subscriptionStatus + ")";
    }
}
