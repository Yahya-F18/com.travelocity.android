package p479oj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyRewardsActivityExpandoPeekFragment.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\r¨\u0006!"}, m122960d2 = {"Loj/t0;", "Lma/m0;", "", "__typename", "expandedLabel", "collapsedLabel", "", "expanded", "expandedAccessibilityText", "collapsedAccessibilityText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "b", "g", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.t0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyRewardsActivityExpandoPeekFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expandedLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean expanded;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String expandedAccessibilityText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String collapsedAccessibilityText;

    public LoyaltyRewardsActivityExpandoPeekFragment(@NotNull String __typename, @NotNull String expandedLabel, @NotNull String collapsedLabel, boolean z14, String str, String str2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(expandedLabel, "expandedLabel");
        Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
        this.__typename = __typename;
        this.expandedLabel = expandedLabel;
        this.collapsedLabel = collapsedLabel;
        this.expanded = z14;
        this.expandedAccessibilityText = str;
        this.collapsedAccessibilityText = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getCollapsedAccessibilityText() {
        return this.collapsedAccessibilityText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    /* renamed from: d, reason: from getter */
    public final String getExpandedAccessibilityText() {
        return this.expandedAccessibilityText;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getExpandedLabel() {
        return this.expandedLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyRewardsActivityExpandoPeekFragment)) {
            return false;
        }
        LoyaltyRewardsActivityExpandoPeekFragment loyaltyRewardsActivityExpandoPeekFragment = (LoyaltyRewardsActivityExpandoPeekFragment) other;
        return Intrinsics.m123810e(this.__typename, loyaltyRewardsActivityExpandoPeekFragment.__typename) && Intrinsics.m123810e(this.expandedLabel, loyaltyRewardsActivityExpandoPeekFragment.expandedLabel) && Intrinsics.m123810e(this.collapsedLabel, loyaltyRewardsActivityExpandoPeekFragment.collapsedLabel) && this.expanded == loyaltyRewardsActivityExpandoPeekFragment.expanded && Intrinsics.m123810e(this.expandedAccessibilityText, loyaltyRewardsActivityExpandoPeekFragment.expandedAccessibilityText) && Intrinsics.m123810e(this.collapsedAccessibilityText, loyaltyRewardsActivityExpandoPeekFragment.collapsedAccessibilityText);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((((this.__typename.hashCode() * 31) + this.expandedLabel.hashCode()) * 31) + this.collapsedLabel.hashCode()) * 31) + Boolean.hashCode(this.expanded)) * 31;
        String str = this.expandedAccessibilityText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.collapsedAccessibilityText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltyRewardsActivityExpandoPeekFragment(__typename=" + this.__typename + ", expandedLabel=" + this.expandedLabel + ", collapsedLabel=" + this.collapsedLabel + ", expanded=" + this.expanded + ", expandedAccessibilityText=" + this.expandedAccessibilityText + ", collapsedAccessibilityText=" + this.collapsedAccessibilityText + ")";
    }
}
