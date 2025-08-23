package p214em;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ef3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingActionTrigger.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, m122960d2 = {"Lem/g0;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionId", "Lmd0/ef3;", "triggerType", "analyticsPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/ef3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", "Lmd0/ef3;", "()Lmd0/ef3;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.g0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ShoppingActionTrigger implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ef3 triggerType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String analyticsPayload;

    public ShoppingActionTrigger(@NotNull String __typename, String str, @NotNull String actionId, ef3 ef3Var, String str2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        this.__typename = __typename;
        this.accessibility = str;
        this.actionId = actionId;
        this.triggerType = ef3Var;
        this.analyticsPayload = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    /* renamed from: c, reason: from getter */
    public final String getAnalyticsPayload() {
        return this.analyticsPayload;
    }

    /* renamed from: d, reason: from getter */
    public final ef3 getTriggerType() {
        return this.triggerType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingActionTrigger)) {
            return false;
        }
        ShoppingActionTrigger shoppingActionTrigger = (ShoppingActionTrigger) other;
        return Intrinsics.m123810e(this.__typename, shoppingActionTrigger.__typename) && Intrinsics.m123810e(this.accessibility, shoppingActionTrigger.accessibility) && Intrinsics.m123810e(this.actionId, shoppingActionTrigger.actionId) && this.triggerType == shoppingActionTrigger.triggerType && Intrinsics.m123810e(this.analyticsPayload, shoppingActionTrigger.analyticsPayload);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.actionId.hashCode()) * 31;
        ef3 ef3Var = this.triggerType;
        int iHashCode3 = (iHashCode2 + (ef3Var == null ? 0 : ef3Var.hashCode())) * 31;
        String str2 = this.analyticsPayload;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingActionTrigger(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", actionId=" + this.actionId + ", triggerType=" + this.triggerType + ", analyticsPayload=" + this.analyticsPayload + ")";
    }
}
