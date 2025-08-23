package com.expedia.bookings.androidcommon.action;

import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import ss.HomePrepareCheckoutMutation;

/* compiled from: HomePrepareCheckoutNavigationAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/HomePrepareCheckoutNavigationAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "Lss/c$d;", "homePrepareCheckout", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Lss/c$d;Lmd0/xx1;)V", "component1", "()Lss/c$d;", "component2", "()Lmd0/xx1;", "copy", "(Lss/c$d;Lmd0/xx1;)Lcom/expedia/bookings/androidcommon/action/HomePrepareCheckoutNavigationAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lss/c$d;", "getHomePrepareCheckout", "Lmd0/xx1;", "getLineOfBusiness", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class HomePrepareCheckoutNavigationAction implements StorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final HomePrepareCheckoutMutation.PrepareCheckout homePrepareCheckout;

    @NotNull
    private final xx1 lineOfBusiness;

    public HomePrepareCheckoutNavigationAction(@NotNull HomePrepareCheckoutMutation.PrepareCheckout homePrepareCheckout, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(homePrepareCheckout, "homePrepareCheckout");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.homePrepareCheckout = homePrepareCheckout;
        this.lineOfBusiness = lineOfBusiness;
    }

    public static /* synthetic */ HomePrepareCheckoutNavigationAction copy$default(HomePrepareCheckoutNavigationAction homePrepareCheckoutNavigationAction, HomePrepareCheckoutMutation.PrepareCheckout prepareCheckout, xx1 xx1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            prepareCheckout = homePrepareCheckoutNavigationAction.homePrepareCheckout;
        }
        if ((i14 & 2) != 0) {
            xx1Var = homePrepareCheckoutNavigationAction.lineOfBusiness;
        }
        return homePrepareCheckoutNavigationAction.copy(prepareCheckout, xx1Var);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HomePrepareCheckoutMutation.PrepareCheckout getHomePrepareCheckout() {
        return this.homePrepareCheckout;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    public final HomePrepareCheckoutNavigationAction copy(@NotNull HomePrepareCheckoutMutation.PrepareCheckout homePrepareCheckout, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(homePrepareCheckout, "homePrepareCheckout");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new HomePrepareCheckoutNavigationAction(homePrepareCheckout, lineOfBusiness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomePrepareCheckoutNavigationAction)) {
            return false;
        }
        HomePrepareCheckoutNavigationAction homePrepareCheckoutNavigationAction = (HomePrepareCheckoutNavigationAction) other;
        return Intrinsics.m123810e(this.homePrepareCheckout, homePrepareCheckoutNavigationAction.homePrepareCheckout) && this.lineOfBusiness == homePrepareCheckoutNavigationAction.lineOfBusiness;
    }

    @NotNull
    public final HomePrepareCheckoutMutation.PrepareCheckout getHomePrepareCheckout() {
        return this.homePrepareCheckout;
    }

    @NotNull
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    public int hashCode() {
        return (this.homePrepareCheckout.hashCode() * 31) + this.lineOfBusiness.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomePrepareCheckoutNavigationAction(homePrepareCheckout=" + this.homePrepareCheckout + ", lineOfBusiness=" + this.lineOfBusiness + ")";
    }
}
