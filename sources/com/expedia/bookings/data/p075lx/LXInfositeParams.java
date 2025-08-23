package com.expedia.bookings.data.p075lx;

import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXInfositeParams.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXInfositeParams;", "", "", "activityId", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "Lmd0/e1;", "activityDestinationInput", "Lmd0/d1;", "activityDateRangeInput", "<init>", "(Ljava/lang/String;ZLmd0/e1;Lmd0/d1;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Lmd0/e1;", "component4", "()Lmd0/d1;", "copy", "(Ljava/lang/String;ZLmd0/e1;Lmd0/d1;)Lcom/expedia/bookings/data/lx/LXInfositeParams;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActivityId", "Z", "getShopWithPoints", "setShopWithPoints", "(Z)V", "Lmd0/e1;", "getActivityDestinationInput", "Lmd0/d1;", "getActivityDateRangeInput", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXInfositeParams {
    private final ActivityDateRangeInput activityDateRangeInput;
    private final ActivityDestinationInput activityDestinationInput;

    @NotNull
    private final String activityId;
    private boolean shopWithPoints;

    public LXInfositeParams(@NotNull String activityId, boolean z14, ActivityDestinationInput activityDestinationInput, ActivityDateRangeInput activityDateRangeInput) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.activityId = activityId;
        this.shopWithPoints = z14;
        this.activityDestinationInput = activityDestinationInput;
        this.activityDateRangeInput = activityDateRangeInput;
    }

    public static /* synthetic */ LXInfositeParams copy$default(LXInfositeParams lXInfositeParams, String str, boolean z14, ActivityDestinationInput activityDestinationInput, ActivityDateRangeInput activityDateRangeInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXInfositeParams.activityId;
        }
        if ((i14 & 2) != 0) {
            z14 = lXInfositeParams.shopWithPoints;
        }
        if ((i14 & 4) != 0) {
            activityDestinationInput = lXInfositeParams.activityDestinationInput;
        }
        if ((i14 & 8) != 0) {
            activityDateRangeInput = lXInfositeParams.activityDateRangeInput;
        }
        return lXInfositeParams.copy(str, z14, activityDestinationInput, activityDateRangeInput);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    /* renamed from: component3, reason: from getter */
    public final ActivityDestinationInput getActivityDestinationInput() {
        return this.activityDestinationInput;
    }

    /* renamed from: component4, reason: from getter */
    public final ActivityDateRangeInput getActivityDateRangeInput() {
        return this.activityDateRangeInput;
    }

    @NotNull
    public final LXInfositeParams copy(@NotNull String activityId, boolean shopWithPoints, ActivityDestinationInput activityDestinationInput, ActivityDateRangeInput activityDateRangeInput) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        return new LXInfositeParams(activityId, shopWithPoints, activityDestinationInput, activityDateRangeInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXInfositeParams)) {
            return false;
        }
        LXInfositeParams lXInfositeParams = (LXInfositeParams) other;
        return Intrinsics.m123810e(this.activityId, lXInfositeParams.activityId) && this.shopWithPoints == lXInfositeParams.shopWithPoints && Intrinsics.m123810e(this.activityDestinationInput, lXInfositeParams.activityDestinationInput) && Intrinsics.m123810e(this.activityDateRangeInput, lXInfositeParams.activityDateRangeInput);
    }

    public final ActivityDateRangeInput getActivityDateRangeInput() {
        return this.activityDateRangeInput;
    }

    public final ActivityDestinationInput getActivityDestinationInput() {
        return this.activityDestinationInput;
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    public int hashCode() {
        int iHashCode = ((this.activityId.hashCode() * 31) + Boolean.hashCode(this.shopWithPoints)) * 31;
        ActivityDestinationInput activityDestinationInput = this.activityDestinationInput;
        int iHashCode2 = (iHashCode + (activityDestinationInput == null ? 0 : activityDestinationInput.hashCode())) * 31;
        ActivityDateRangeInput activityDateRangeInput = this.activityDateRangeInput;
        return iHashCode2 + (activityDateRangeInput != null ? activityDateRangeInput.hashCode() : 0);
    }

    public final void setShopWithPoints(boolean z14) {
        this.shopWithPoints = z14;
    }

    @NotNull
    public String toString() {
        return "LXInfositeParams(activityId=" + this.activityId + ", shopWithPoints=" + this.shopWithPoints + ", activityDestinationInput=" + this.activityDestinationInput + ", activityDateRangeInput=" + this.activityDateRangeInput + ")";
    }

    public /* synthetic */ LXInfositeParams(String str, boolean z14, ActivityDestinationInput activityDestinationInput, ActivityDateRangeInput activityDateRangeInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, activityDestinationInput, activityDateRangeInput);
    }
}
