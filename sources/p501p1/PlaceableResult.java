package p501p1;

import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.node.AbstractC3382h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LookaheadDelegate.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lp1/b1;", "Lp1/x0;", "Landroidx/compose/ui/layout/l0;", "result", "Landroidx/compose/ui/node/h;", "placeable", "<init>", "(Landroidx/compose/ui/layout/l0;Landroidx/compose/ui/node/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Landroidx/compose/ui/layout/l0;", "b", "()Landroidx/compose/ui/layout/l0;", "e", "Landroidx/compose/ui/node/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/node/h;", "d0", "()Z", "isValidOwnerScope", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.b1, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class PlaceableResult implements InterfaceC59309x0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3324l0 result;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3382h placeable;

    public PlaceableResult(@NotNull InterfaceC3324l0 interfaceC3324l0, @NotNull AbstractC3382h abstractC3382h) {
        this.result = interfaceC3324l0;
        this.placeable = abstractC3382h;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC3382h getPlaceable() {
        return this.placeable;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC3324l0 getResult() {
        return this.result;
    }

    @Override // p501p1.InterfaceC59309x0
    /* renamed from: d0 */
    public boolean mo14271d0() {
        return this.placeable.mo14535L1().isAttached();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceableResult)) {
            return false;
        }
        PlaceableResult placeableResult = (PlaceableResult) other;
        return Intrinsics.m123810e(this.result, placeableResult.result) && Intrinsics.m123810e(this.placeable, placeableResult.placeable);
    }

    public int hashCode() {
        return (this.result.hashCode() * 31) + this.placeable.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlaceableResult(result=" + this.result + ", placeable=" + this.placeable + ')';
    }
}
