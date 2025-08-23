package com.expedia.p125lx.common;

import com.expedia.bookings.data.p075lx.LXDistanceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;

/* compiled from: LXSearchResultCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/lx/common/LXSearchResultCard;", "", "Lmf/d$c;", "card", "Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "distanceInfo", "<init>", "(Lmf/d$c;Lcom/expedia/bookings/data/lx/LXDistanceInfo;)V", "component1", "()Lmf/d$c;", "component2", "()Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "copy", "(Lmf/d$c;Lcom/expedia/bookings/data/lx/LXDistanceInfo;)Lcom/expedia/lx/common/LXSearchResultCard;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmf/d$c;", "getCard", "Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "getDistanceInfo", "setDistanceInfo", "(Lcom/expedia/bookings/data/lx/LXDistanceInfo;)V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LXSearchResultCard {
    public static final int $stable = 8;

    @NotNull
    private final AndroidActivityResultsActivitySearchQuery.ActivityGroup card;
    private LXDistanceInfo distanceInfo;

    public LXSearchResultCard(@NotNull AndroidActivityResultsActivitySearchQuery.ActivityGroup card, LXDistanceInfo lXDistanceInfo) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        this.distanceInfo = lXDistanceInfo;
    }

    public static /* synthetic */ LXSearchResultCard copy$default(LXSearchResultCard lXSearchResultCard, AndroidActivityResultsActivitySearchQuery.ActivityGroup activityGroup, LXDistanceInfo lXDistanceInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            activityGroup = lXSearchResultCard.card;
        }
        if ((i14 & 2) != 0) {
            lXDistanceInfo = lXSearchResultCard.distanceInfo;
        }
        return lXSearchResultCard.copy(activityGroup, lXDistanceInfo);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AndroidActivityResultsActivitySearchQuery.ActivityGroup getCard() {
        return this.card;
    }

    /* renamed from: component2, reason: from getter */
    public final LXDistanceInfo getDistanceInfo() {
        return this.distanceInfo;
    }

    @NotNull
    public final LXSearchResultCard copy(@NotNull AndroidActivityResultsActivitySearchQuery.ActivityGroup card, LXDistanceInfo distanceInfo) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new LXSearchResultCard(card, distanceInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXSearchResultCard)) {
            return false;
        }
        LXSearchResultCard lXSearchResultCard = (LXSearchResultCard) other;
        return Intrinsics.m123810e(this.card, lXSearchResultCard.card) && Intrinsics.m123810e(this.distanceInfo, lXSearchResultCard.distanceInfo);
    }

    @NotNull
    public final AndroidActivityResultsActivitySearchQuery.ActivityGroup getCard() {
        return this.card;
    }

    public final LXDistanceInfo getDistanceInfo() {
        return this.distanceInfo;
    }

    public int hashCode() {
        int iHashCode = this.card.hashCode() * 31;
        LXDistanceInfo lXDistanceInfo = this.distanceInfo;
        return iHashCode + (lXDistanceInfo == null ? 0 : lXDistanceInfo.hashCode());
    }

    public final void setDistanceInfo(LXDistanceInfo lXDistanceInfo) {
        this.distanceInfo = lXDistanceInfo;
    }

    @NotNull
    public String toString() {
        return "LXSearchResultCard(card=" + this.card + ", distanceInfo=" + this.distanceInfo + ")";
    }

    public /* synthetic */ LXSearchResultCard(AndroidActivityResultsActivitySearchQuery.ActivityGroup activityGroup, LXDistanceInfo lXDistanceInfo, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(activityGroup, (i14 & 2) != 0 ? null : lXDistanceInfo);
    }
}
