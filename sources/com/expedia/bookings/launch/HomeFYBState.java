package com.expedia.bookings.launch;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ss.AbandonedCheckoutPriceDetailsQuery;
import u62.PrepareCheckoutState;

/* compiled from: MergedStateFlowHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u0005\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/launch/HomeFYBState;", "", "Lss/a$c;", "fybPriceDetails", "", "isFybPriceDetailedErrorState", "Lu62/j0;", "prepareCheckoutState", "<init>", "(Lss/a$c;ZLu62/j0;)V", "component1", "()Lss/a$c;", "component2", "()Z", "component3", "()Lu62/j0;", "copy", "(Lss/a$c;ZLu62/j0;)Lcom/expedia/bookings/launch/HomeFYBState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lss/a$c;", "getFybPriceDetails", "Z", "Lu62/j0;", "getPrepareCheckoutState", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HomeFYBState {
    public static final int $stable = 8;
    private final AbandonedCheckoutPriceDetailsQuery.Data fybPriceDetails;
    private final boolean isFybPriceDetailedErrorState;
    private final PrepareCheckoutState prepareCheckoutState;

    public HomeFYBState(AbandonedCheckoutPriceDetailsQuery.Data data, boolean z14, PrepareCheckoutState prepareCheckoutState) {
        this.fybPriceDetails = data;
        this.isFybPriceDetailedErrorState = z14;
        this.prepareCheckoutState = prepareCheckoutState;
    }

    public static /* synthetic */ HomeFYBState copy$default(HomeFYBState homeFYBState, AbandonedCheckoutPriceDetailsQuery.Data data, boolean z14, PrepareCheckoutState prepareCheckoutState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            data = homeFYBState.fybPriceDetails;
        }
        if ((i14 & 2) != 0) {
            z14 = homeFYBState.isFybPriceDetailedErrorState;
        }
        if ((i14 & 4) != 0) {
            prepareCheckoutState = homeFYBState.prepareCheckoutState;
        }
        return homeFYBState.copy(data, z14, prepareCheckoutState);
    }

    /* renamed from: component1, reason: from getter */
    public final AbandonedCheckoutPriceDetailsQuery.Data getFybPriceDetails() {
        return this.fybPriceDetails;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsFybPriceDetailedErrorState() {
        return this.isFybPriceDetailedErrorState;
    }

    /* renamed from: component3, reason: from getter */
    public final PrepareCheckoutState getPrepareCheckoutState() {
        return this.prepareCheckoutState;
    }

    @NotNull
    public final HomeFYBState copy(AbandonedCheckoutPriceDetailsQuery.Data fybPriceDetails, boolean isFybPriceDetailedErrorState, PrepareCheckoutState prepareCheckoutState) {
        return new HomeFYBState(fybPriceDetails, isFybPriceDetailedErrorState, prepareCheckoutState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeFYBState)) {
            return false;
        }
        HomeFYBState homeFYBState = (HomeFYBState) other;
        return Intrinsics.m123810e(this.fybPriceDetails, homeFYBState.fybPriceDetails) && this.isFybPriceDetailedErrorState == homeFYBState.isFybPriceDetailedErrorState && Intrinsics.m123810e(this.prepareCheckoutState, homeFYBState.prepareCheckoutState);
    }

    public final AbandonedCheckoutPriceDetailsQuery.Data getFybPriceDetails() {
        return this.fybPriceDetails;
    }

    public final PrepareCheckoutState getPrepareCheckoutState() {
        return this.prepareCheckoutState;
    }

    public int hashCode() {
        AbandonedCheckoutPriceDetailsQuery.Data data = this.fybPriceDetails;
        int iHashCode = (((data == null ? 0 : data.hashCode()) * 31) + Boolean.hashCode(this.isFybPriceDetailedErrorState)) * 31;
        PrepareCheckoutState prepareCheckoutState = this.prepareCheckoutState;
        return iHashCode + (prepareCheckoutState != null ? prepareCheckoutState.hashCode() : 0);
    }

    public final boolean isFybPriceDetailedErrorState() {
        return this.isFybPriceDetailedErrorState;
    }

    @NotNull
    public String toString() {
        return "HomeFYBState(fybPriceDetails=" + this.fybPriceDetails + ", isFybPriceDetailedErrorState=" + this.isFybPriceDetailedErrorState + ", prepareCheckoutState=" + this.prepareCheckoutState + ")";
    }
}
