package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import sy.LodgingPlainDialog;
import sy.LodgingPolicyDialog;

/* compiled from: RatePlanMessages.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Loy/qd;", "Lma/m0;", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "Lsy/k7;", "lodgingPlainDialog", "Loy/t8;", "lodgingPlainMessage", "Lsy/s7;", "lodgingPolicyDialog", "<init>", "(Ljava/lang/String;Loy/n7;Lsy/k7;Loy/t8;Lsy/s7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Loy/n7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Loy/n7;", PhoneLaunchActivity.TAG, "Lsy/k7;", "b", "()Lsy/k7;", "g", "Loy/t8;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/t8;", "h", "Lsy/s7;", "()Lsy/s7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.qd, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class RatePlanMessages implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LodgingEnrichedMessage lodgingEnrichedMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LodgingPlainDialog lodgingPlainDialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LodgingPlainMessage lodgingPlainMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final LodgingPolicyDialog lodgingPolicyDialog;

    public RatePlanMessages(@NotNull String __typename, LodgingEnrichedMessage lodgingEnrichedMessage, LodgingPlainDialog lodgingPlainDialog, LodgingPlainMessage lodgingPlainMessage, LodgingPolicyDialog lodgingPolicyDialog) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        this.lodgingPlainDialog = lodgingPlainDialog;
        this.lodgingPlainMessage = lodgingPlainMessage;
        this.lodgingPolicyDialog = lodgingPolicyDialog;
    }

    /* renamed from: a, reason: from getter */
    public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
        return this.lodgingEnrichedMessage;
    }

    /* renamed from: b, reason: from getter */
    public final LodgingPlainDialog getLodgingPlainDialog() {
        return this.lodgingPlainDialog;
    }

    /* renamed from: c, reason: from getter */
    public final LodgingPlainMessage getLodgingPlainMessage() {
        return this.lodgingPlainMessage;
    }

    /* renamed from: d, reason: from getter */
    public final LodgingPolicyDialog getLodgingPolicyDialog() {
        return this.lodgingPolicyDialog;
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
        if (!(other instanceof RatePlanMessages)) {
            return false;
        }
        RatePlanMessages ratePlanMessages = (RatePlanMessages) other;
        return Intrinsics.m123810e(this.__typename, ratePlanMessages.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, ratePlanMessages.lodgingEnrichedMessage) && Intrinsics.m123810e(this.lodgingPlainDialog, ratePlanMessages.lodgingPlainDialog) && Intrinsics.m123810e(this.lodgingPlainMessage, ratePlanMessages.lodgingPlainMessage) && Intrinsics.m123810e(this.lodgingPolicyDialog, ratePlanMessages.lodgingPolicyDialog);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        LodgingEnrichedMessage lodgingEnrichedMessage = this.lodgingEnrichedMessage;
        int iHashCode2 = (iHashCode + (lodgingEnrichedMessage == null ? 0 : lodgingEnrichedMessage.hashCode())) * 31;
        LodgingPlainDialog lodgingPlainDialog = this.lodgingPlainDialog;
        int iHashCode3 = (iHashCode2 + (lodgingPlainDialog == null ? 0 : lodgingPlainDialog.hashCode())) * 31;
        LodgingPlainMessage lodgingPlainMessage = this.lodgingPlainMessage;
        int iHashCode4 = (iHashCode3 + (lodgingPlainMessage == null ? 0 : lodgingPlainMessage.hashCode())) * 31;
        LodgingPolicyDialog lodgingPolicyDialog = this.lodgingPolicyDialog;
        return iHashCode4 + (lodgingPolicyDialog != null ? lodgingPolicyDialog.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RatePlanMessages(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ", lodgingPlainDialog=" + this.lodgingPlainDialog + ", lodgingPlainMessage=" + this.lodgingPlainMessage + ", lodgingPolicyDialog=" + this.lodgingPolicyDialog + ")";
    }
}
