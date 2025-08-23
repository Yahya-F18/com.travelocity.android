package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import us.HomePrepareCheckoutAction;

/* compiled from: PrepareCheckoutAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/PrepareCheckoutAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "Lus/f0;", "prepareCheckout", "<init>", "(Lus/f0;)V", "component1", "()Lus/f0;", "copy", "(Lus/f0;)Lcom/expedia/bookings/androidcommon/action/PrepareCheckoutAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lus/f0;", "getPrepareCheckout", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PrepareCheckoutAction implements StorefrontAction {
    public static final int $stable = 8;
    private final HomePrepareCheckoutAction prepareCheckout;

    public PrepareCheckoutAction(HomePrepareCheckoutAction homePrepareCheckoutAction) {
        this.prepareCheckout = homePrepareCheckoutAction;
    }

    public static /* synthetic */ PrepareCheckoutAction copy$default(PrepareCheckoutAction prepareCheckoutAction, HomePrepareCheckoutAction homePrepareCheckoutAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            homePrepareCheckoutAction = prepareCheckoutAction.prepareCheckout;
        }
        return prepareCheckoutAction.copy(homePrepareCheckoutAction);
    }

    /* renamed from: component1, reason: from getter */
    public final HomePrepareCheckoutAction getPrepareCheckout() {
        return this.prepareCheckout;
    }

    @NotNull
    public final PrepareCheckoutAction copy(HomePrepareCheckoutAction prepareCheckout) {
        return new PrepareCheckoutAction(prepareCheckout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PrepareCheckoutAction) && Intrinsics.m123810e(this.prepareCheckout, ((PrepareCheckoutAction) other).prepareCheckout);
    }

    public final HomePrepareCheckoutAction getPrepareCheckout() {
        return this.prepareCheckout;
    }

    public int hashCode() {
        HomePrepareCheckoutAction homePrepareCheckoutAction = this.prepareCheckout;
        if (homePrepareCheckoutAction == null) {
            return 0;
        }
        return homePrepareCheckoutAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrepareCheckoutAction(prepareCheckout=" + this.prepareCheckout + ")";
    }
}
