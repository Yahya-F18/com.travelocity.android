package jl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsightCardContent.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\u0010R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, m122960d2 = {"Ljl2/q;", "", "Ljl2/c;", "lastSeenPriceLabel", "Ljl2/d;", "livePriceLabel", "Ljl2/g;", "livePriceUnavailableLabel", "Ljl2/e;", "seenAction", "", "subscriptionId", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljl2/c;Ljl2/d;Ljl2/g;Ljl2/e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljl2/c;", "b", "()Ljl2/c;", "Ljl2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljl2/d;", "Ljl2/g;", "d", "()Ljl2/g;", "Ljl2/e;", "getSeenAction", "()Ljl2/e;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.q, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceInsightLivePriceContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final LastSeenPriceLabel lastSeenPriceLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LivePriceLabel livePriceLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final LivePriceUnavailableLabel livePriceUnavailableLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LivePriceSeenAction seenAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    public PriceInsightLivePriceContent(@NotNull LastSeenPriceLabel lastSeenPriceLabel, LivePriceLabel livePriceLabel, LivePriceUnavailableLabel livePriceUnavailableLabel, LivePriceSeenAction livePriceSeenAction, @NotNull String subscriptionId, @NotNull String accessibility) {
        Intrinsics.checkNotNullParameter(lastSeenPriceLabel, "lastSeenPriceLabel");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.lastSeenPriceLabel = lastSeenPriceLabel;
        this.livePriceLabel = livePriceLabel;
        this.livePriceUnavailableLabel = livePriceUnavailableLabel;
        this.seenAction = livePriceSeenAction;
        this.subscriptionId = subscriptionId;
        this.accessibility = accessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LastSeenPriceLabel getLastSeenPriceLabel() {
        return this.lastSeenPriceLabel;
    }

    /* renamed from: c, reason: from getter */
    public final LivePriceLabel getLivePriceLabel() {
        return this.livePriceLabel;
    }

    /* renamed from: d, reason: from getter */
    public final LivePriceUnavailableLabel getLivePriceUnavailableLabel() {
        return this.livePriceUnavailableLabel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightLivePriceContent)) {
            return false;
        }
        PriceInsightLivePriceContent priceInsightLivePriceContent = (PriceInsightLivePriceContent) other;
        return Intrinsics.m123810e(this.lastSeenPriceLabel, priceInsightLivePriceContent.lastSeenPriceLabel) && Intrinsics.m123810e(this.livePriceLabel, priceInsightLivePriceContent.livePriceLabel) && Intrinsics.m123810e(this.livePriceUnavailableLabel, priceInsightLivePriceContent.livePriceUnavailableLabel) && Intrinsics.m123810e(this.seenAction, priceInsightLivePriceContent.seenAction) && Intrinsics.m123810e(this.subscriptionId, priceInsightLivePriceContent.subscriptionId) && Intrinsics.m123810e(this.accessibility, priceInsightLivePriceContent.accessibility);
    }

    public int hashCode() {
        int iHashCode = this.lastSeenPriceLabel.hashCode() * 31;
        LivePriceLabel livePriceLabel = this.livePriceLabel;
        int iHashCode2 = (iHashCode + (livePriceLabel == null ? 0 : livePriceLabel.hashCode())) * 31;
        LivePriceUnavailableLabel livePriceUnavailableLabel = this.livePriceUnavailableLabel;
        int iHashCode3 = (iHashCode2 + (livePriceUnavailableLabel == null ? 0 : livePriceUnavailableLabel.hashCode())) * 31;
        LivePriceSeenAction livePriceSeenAction = this.seenAction;
        return ((((iHashCode3 + (livePriceSeenAction != null ? livePriceSeenAction.hashCode() : 0)) * 31) + this.subscriptionId.hashCode()) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceInsightLivePriceContent(lastSeenPriceLabel=" + this.lastSeenPriceLabel + ", livePriceLabel=" + this.livePriceLabel + ", livePriceUnavailableLabel=" + this.livePriceUnavailableLabel + ", seenAction=" + this.seenAction + ", subscriptionId=" + this.subscriptionId + ", accessibility=" + this.accessibility + ")";
    }
}
