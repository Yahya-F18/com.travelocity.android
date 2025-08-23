package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/PriceInsightAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "data", "Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "actionType", "Lcom/expedia/bookings/androidcommon/action/PriceInsightActionType;", "<init>", "(Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;Lcom/expedia/bookings/androidcommon/action/PriceInsightActionType;)V", "getData", "()Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "getActionType", "()Lcom/expedia/bookings/androidcommon/action/PriceInsightActionType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PriceInsightAction implements StorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final PriceInsightActionType actionType;

    @NotNull
    private final InsightCardContentItem data;

    public PriceInsightAction(@NotNull InsightCardContentItem data, @NotNull PriceInsightActionType actionType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.data = data;
        this.actionType = actionType;
    }

    public static /* synthetic */ PriceInsightAction copy$default(PriceInsightAction priceInsightAction, InsightCardContentItem insightCardContentItem, PriceInsightActionType priceInsightActionType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            insightCardContentItem = priceInsightAction.data;
        }
        if ((i14 & 2) != 0) {
            priceInsightActionType = priceInsightAction.actionType;
        }
        return priceInsightAction.copy(insightCardContentItem, priceInsightActionType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final InsightCardContentItem getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PriceInsightActionType getActionType() {
        return this.actionType;
    }

    @NotNull
    public final PriceInsightAction copy(@NotNull InsightCardContentItem data, @NotNull PriceInsightActionType actionType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new PriceInsightAction(data, actionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightAction)) {
            return false;
        }
        PriceInsightAction priceInsightAction = (PriceInsightAction) other;
        return Intrinsics.m123810e(this.data, priceInsightAction.data) && this.actionType == priceInsightAction.actionType;
    }

    @NotNull
    public final PriceInsightActionType getActionType() {
        return this.actionType;
    }

    @NotNull
    public final InsightCardContentItem getData() {
        return this.data;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + this.actionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceInsightAction(data=" + this.data + ", actionType=" + this.actionType + ")";
    }
}
