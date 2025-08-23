package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import md0.hl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentalSpacing.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Loo/z3;", "Lma/m0;", "Lmd0/hl3;", "marginSpace", "paddingSpace", "<init>", "(Lmd0/hl3;Lmd0/hl3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/hl3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/hl3;", "e", "b", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.z3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ExperimentalSpacing implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final hl3 marginSpace;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final hl3 paddingSpace;

    public ExperimentalSpacing(hl3 hl3Var, hl3 hl3Var2) {
        this.marginSpace = hl3Var;
        this.paddingSpace = hl3Var2;
    }

    /* renamed from: a, reason: from getter */
    public final hl3 getMarginSpace() {
        return this.marginSpace;
    }

    /* renamed from: b, reason: from getter */
    public final hl3 getPaddingSpace() {
        return this.paddingSpace;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalSpacing)) {
            return false;
        }
        ExperimentalSpacing experimentalSpacing = (ExperimentalSpacing) other;
        return this.marginSpace == experimentalSpacing.marginSpace && this.paddingSpace == experimentalSpacing.paddingSpace;
    }

    public int hashCode() {
        hl3 hl3Var = this.marginSpace;
        int iHashCode = (hl3Var == null ? 0 : hl3Var.hashCode()) * 31;
        hl3 hl3Var2 = this.paddingSpace;
        return iHashCode + (hl3Var2 != null ? hl3Var2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperimentalSpacing(marginSpace=" + this.marginSpace + ", paddingSpace=" + this.paddingSpace + ")";
    }
}
