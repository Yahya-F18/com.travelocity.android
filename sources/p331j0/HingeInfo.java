package p331j0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;

/* compiled from: Posture.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0005\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0006\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0007\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\b\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lj0/c;", "", "Ld1/i;", "bounds", "", "isFlat", "isVertical", "isSeparating", "isOccluding", "<init>", "(Ld1/i;ZZZZ)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld1/i;", "getBounds", "()Ld1/i;", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "adaptive_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j0.c, reason: from toString */
/* loaded from: classes.dex */
public final class HingeInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C21063i bounds;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isFlat;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isVertical;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isSeparating;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isOccluding;

    public HingeInfo(@NotNull C21063i c21063i, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.bounds = c21063i;
        this.isFlat = z14;
        this.isVertical = z15;
        this.isSeparating = z16;
        this.isOccluding = z17;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HingeInfo)) {
            return false;
        }
        HingeInfo hingeInfo = (HingeInfo) other;
        return Intrinsics.m123810e(this.bounds, hingeInfo.bounds) && this.isFlat == hingeInfo.isFlat && this.isVertical == hingeInfo.isVertical && this.isSeparating == hingeInfo.isSeparating && this.isOccluding == hingeInfo.isOccluding;
    }

    public int hashCode() {
        return (((((((this.bounds.hashCode() * 31) + Boolean.hashCode(this.isFlat)) * 31) + Boolean.hashCode(this.isVertical)) * 31) + Boolean.hashCode(this.isSeparating)) * 31) + Boolean.hashCode(this.isOccluding);
    }

    @NotNull
    public String toString() {
        return "HingeInfo(bounds=" + this.bounds + ", isFlat=" + this.isFlat + ", isVertical=" + this.isVertical + ", isSeparating=" + this.isSeparating + ", isOccluding=" + this.isOccluding + ')';
    }
}
