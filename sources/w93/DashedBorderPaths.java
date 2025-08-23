package w93;

import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DashedBorderCheckout.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lw93/e;", "", "Landroidx/compose/ui/graphics/l1;", "insetPath", "pathClip", "<init>", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/l1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/l1;", "()Landroidx/compose/ui/graphics/l1;", "b", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w93.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DashedBorderPaths {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final InterfaceC3195l1 insetPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC3195l1 pathClip;

    public DashedBorderPaths(InterfaceC3195l1 interfaceC3195l1, InterfaceC3195l1 interfaceC3195l12) {
        this.insetPath = interfaceC3195l1;
        this.pathClip = interfaceC3195l12;
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC3195l1 getInsetPath() {
        return this.insetPath;
    }

    /* renamed from: b, reason: from getter */
    public final InterfaceC3195l1 getPathClip() {
        return this.pathClip;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashedBorderPaths)) {
            return false;
        }
        DashedBorderPaths dashedBorderPaths = (DashedBorderPaths) other;
        return Intrinsics.m123810e(this.insetPath, dashedBorderPaths.insetPath) && Intrinsics.m123810e(this.pathClip, dashedBorderPaths.pathClip);
    }

    public int hashCode() {
        InterfaceC3195l1 interfaceC3195l1 = this.insetPath;
        int iHashCode = (interfaceC3195l1 == null ? 0 : interfaceC3195l1.hashCode()) * 31;
        InterfaceC3195l1 interfaceC3195l12 = this.pathClip;
        return iHashCode + (interfaceC3195l12 != null ? interfaceC3195l12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DashedBorderPaths(insetPath=" + this.insetPath + ", pathClip=" + this.pathClip + ")";
    }
}
