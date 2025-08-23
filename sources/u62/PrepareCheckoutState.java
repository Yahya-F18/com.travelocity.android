package u62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ss.HomePrepareCheckoutMutation;

/* compiled from: PrepareCheckoutState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lu62/j0;", "", "Lss/c$d;", "prepareCheckout", "", "hasPrepareCheckoutError", "<init>", "(Lss/c$d;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lss/c$d;", "()Lss/c$d;", "b", "Z", "getHasPrepareCheckoutError", "()Z", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u62.j0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PrepareCheckoutState {

    /* renamed from: c */
    public static final int f302777c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final HomePrepareCheckoutMutation.PrepareCheckout prepareCheckout;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean hasPrepareCheckoutError;

    public PrepareCheckoutState(HomePrepareCheckoutMutation.PrepareCheckout dVar, boolean z14) {
        this.prepareCheckout = dVar;
        this.hasPrepareCheckoutError = z14;
    }

    /* renamed from: a, reason: from getter */
    public final HomePrepareCheckoutMutation.PrepareCheckout getPrepareCheckout() {
        return this.prepareCheckout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareCheckoutState)) {
            return false;
        }
        PrepareCheckoutState prepareCheckoutState = (PrepareCheckoutState) other;
        return Intrinsics.m123810e(this.prepareCheckout, prepareCheckoutState.prepareCheckout) && this.hasPrepareCheckoutError == prepareCheckoutState.hasPrepareCheckoutError;
    }

    public int hashCode() {
        HomePrepareCheckoutMutation.PrepareCheckout dVar = this.prepareCheckout;
        return ((dVar == null ? 0 : dVar.hashCode()) * 31) + Boolean.hashCode(this.hasPrepareCheckoutError);
    }

    @NotNull
    public String toString() {
        return "PrepareCheckoutState(prepareCheckout=" + this.prepareCheckout + ", hasPrepareCheckoutError=" + this.hasPrepareCheckoutError + ")";
    }
}
