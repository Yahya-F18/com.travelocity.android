package p479oj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.pt0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSExpandoCardFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#¨\u0006$"}, m122960d2 = {"Loj/c;", "Lma/m0;", "", "__typename", "collapsedLabel", "", "expanded", "expandedLabel", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lmd0/pt0;", "triggerPosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lmd0/pt0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "i", "Lmd0/pt0;", "()Lmd0/pt0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EGDSExpandoCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean expanded;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expandedLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final pt0 triggerPosition;

    public EGDSExpandoCardFragment(@NotNull String __typename, @NotNull String collapsedLabel, boolean z14, @NotNull String expandedLabel, String str, pt0 pt0Var) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
        Intrinsics.checkNotNullParameter(expandedLabel, "expandedLabel");
        this.__typename = __typename;
        this.collapsedLabel = collapsedLabel;
        this.expanded = z14;
        this.expandedLabel = expandedLabel;
        this.subtitle = str;
        this.triggerPosition = pt0Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getExpandedLabel() {
        return this.expandedLabel;
    }

    /* renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: e, reason: from getter */
    public final pt0 getTriggerPosition() {
        return this.triggerPosition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSExpandoCardFragment)) {
            return false;
        }
        EGDSExpandoCardFragment eGDSExpandoCardFragment = (EGDSExpandoCardFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSExpandoCardFragment.__typename) && Intrinsics.m123810e(this.collapsedLabel, eGDSExpandoCardFragment.collapsedLabel) && this.expanded == eGDSExpandoCardFragment.expanded && Intrinsics.m123810e(this.expandedLabel, eGDSExpandoCardFragment.expandedLabel) && Intrinsics.m123810e(this.subtitle, eGDSExpandoCardFragment.subtitle) && this.triggerPosition == eGDSExpandoCardFragment.triggerPosition;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((((this.__typename.hashCode() * 31) + this.collapsedLabel.hashCode()) * 31) + Boolean.hashCode(this.expanded)) * 31) + this.expandedLabel.hashCode()) * 31;
        String str = this.subtitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        pt0 pt0Var = this.triggerPosition;
        return iHashCode2 + (pt0Var != null ? pt0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSExpandoCardFragment(__typename=" + this.__typename + ", collapsedLabel=" + this.collapsedLabel + ", expanded=" + this.expanded + ", expandedLabel=" + this.expandedLabel + ", subtitle=" + this.subtitle + ", triggerPosition=" + this.triggerPosition + ")";
    }
}
