package com.expedia.cars.data.details;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/data/details/Action;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd0/bv;", "actionType", "Ltl/j;", "analytics", "<init>", "(Ljava/lang/String;Lmd0/bv;Ltl/j;)V", "component1", "()Ljava/lang/String;", "component2", "()Lmd0/bv;", "component3", "()Ltl/j;", "copy", "(Ljava/lang/String;Lmd0/bv;Ltl/j;)Lcom/expedia/cars/data/details/Action;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Lmd0/bv;", "getActionType", "Ltl/j;", "getAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Action {
    public static final int $stable = CarAnalytics.f294720g;
    private final String accessibility;

    @NotNull
    private final EnumC47048bv actionType;
    private final CarAnalytics analytics;

    public Action(String str, @NotNull EnumC47048bv actionType, CarAnalytics carAnalytics) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.accessibility = str;
        this.actionType = actionType;
        this.analytics = carAnalytics;
    }

    public static /* synthetic */ Action copy$default(Action action, String str, EnumC47048bv enumC47048bv, CarAnalytics carAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = action.accessibility;
        }
        if ((i14 & 2) != 0) {
            enumC47048bv = action.actionType;
        }
        if ((i14 & 4) != 0) {
            carAnalytics = action.analytics;
        }
        return action.copy(str, enumC47048bv, carAnalytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EnumC47048bv getActionType() {
        return this.actionType;
    }

    /* renamed from: component3, reason: from getter */
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final Action copy(String accessibility, @NotNull EnumC47048bv actionType, CarAnalytics analytics) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new Action(accessibility, actionType, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return Intrinsics.m123810e(this.accessibility, action.accessibility) && this.actionType == action.actionType && Intrinsics.m123810e(this.analytics, action.analytics);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final EnumC47048bv getActionType() {
        return this.actionType;
    }

    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.actionType.hashCode()) * 31;
        CarAnalytics carAnalytics = this.analytics;
        return iHashCode + (carAnalytics != null ? carAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Action(accessibility=" + this.accessibility + ", actionType=" + this.actionType + ", analytics=" + this.analytics + ")";
    }
}
