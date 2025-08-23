package xf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReshopAction.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lxf3/e;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xf3.e, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class ReshopAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final vr0 eventType;

    public ReshopAnalytics(@NotNull String linkName, @NotNull String referrerId, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        this.linkName = linkName;
        this.referrerId = referrerId;
        this.eventType = vr0Var;
    }

    /* renamed from: a, reason: from getter */
    public final vr0 getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReshopAnalytics)) {
            return false;
        }
        ReshopAnalytics reshopAnalytics = (ReshopAnalytics) other;
        return Intrinsics.m123810e(this.linkName, reshopAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, reshopAnalytics.referrerId) && this.eventType == reshopAnalytics.eventType;
    }

    public int hashCode() {
        int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
        vr0 vr0Var = this.eventType;
        return iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReshopAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ")";
    }
}
