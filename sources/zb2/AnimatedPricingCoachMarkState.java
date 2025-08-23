package zb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PricingCoachMark.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, m122960d2 = {"Lzb2/a;", "", "", "showCoachMark", "shouldAutoDismiss", "", "coachMarkYPosition", "Lkotlin/Function1;", "", "updateYPosition", "Lkotlin/Function0;", "dismiss", "<init>", "(ZZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "I", "getCoachMarkYPosition", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zb2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AnimatedPricingCoachMarkState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showCoachMark;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean shouldAutoDismiss;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int coachMarkYPosition;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Integer, Unit> updateYPosition;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> dismiss;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedPricingCoachMarkState(boolean z14, boolean z15, int i14, @NotNull Function1<? super Integer, Unit> updateYPosition, @NotNull Function0<Unit> dismiss) {
        Intrinsics.checkNotNullParameter(updateYPosition, "updateYPosition");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        this.showCoachMark = z14;
        this.shouldAutoDismiss = z15;
        this.coachMarkYPosition = i14;
        this.updateYPosition = updateYPosition;
        this.dismiss = dismiss;
    }

    @NotNull
    /* renamed from: a */
    public final Function0<Unit> m273117a() {
        return this.dismiss;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getShouldAutoDismiss() {
        return this.shouldAutoDismiss;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowCoachMark() {
        return this.showCoachMark;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<Integer, Unit> m273120d() {
        return this.updateYPosition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimatedPricingCoachMarkState)) {
            return false;
        }
        AnimatedPricingCoachMarkState animatedPricingCoachMarkState = (AnimatedPricingCoachMarkState) other;
        return this.showCoachMark == animatedPricingCoachMarkState.showCoachMark && this.shouldAutoDismiss == animatedPricingCoachMarkState.shouldAutoDismiss && this.coachMarkYPosition == animatedPricingCoachMarkState.coachMarkYPosition && Intrinsics.m123810e(this.updateYPosition, animatedPricingCoachMarkState.updateYPosition) && Intrinsics.m123810e(this.dismiss, animatedPricingCoachMarkState.dismiss);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.showCoachMark) * 31) + Boolean.hashCode(this.shouldAutoDismiss)) * 31) + Integer.hashCode(this.coachMarkYPosition)) * 31) + this.updateYPosition.hashCode()) * 31) + this.dismiss.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnimatedPricingCoachMarkState(showCoachMark=" + this.showCoachMark + ", shouldAutoDismiss=" + this.shouldAutoDismiss + ", coachMarkYPosition=" + this.coachMarkYPosition + ", updateYPosition=" + this.updateYPosition + ", dismiss=" + this.dismiss + ")";
    }
}
