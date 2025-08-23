package b92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ResidencyDetailsInput;
import md0.m53;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResidencyData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lb92/h;", "", "Lmd0/l53;", "residencyDetailsInput", "Lmd0/m53;", "residencyState", "", "hasResidencyError", "<init>", "(Lmd0/l53;Lmd0/m53;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/l53;Lmd0/m53;Z)Lb92/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/l53;", "d", "()Lmd0/l53;", "b", "Lmd0/m53;", "e", "()Lmd0/m53;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b92.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ResidencyData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ResidencyDetailsInput residencyDetailsInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final m53 residencyState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasResidencyError;

    public ResidencyData(ResidencyDetailsInput residencyDetailsInput, m53 m53Var, boolean z14) {
        this.residencyDetailsInput = residencyDetailsInput;
        this.residencyState = m53Var;
        this.hasResidencyError = z14;
    }

    /* renamed from: b */
    public static /* synthetic */ ResidencyData m27501b(ResidencyData residencyData, ResidencyDetailsInput residencyDetailsInput, m53 m53Var, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            residencyDetailsInput = residencyData.residencyDetailsInput;
        }
        if ((i14 & 2) != 0) {
            m53Var = residencyData.residencyState;
        }
        if ((i14 & 4) != 0) {
            z14 = residencyData.hasResidencyError;
        }
        return residencyData.m27502a(residencyDetailsInput, m53Var, z14);
    }

    @NotNull
    /* renamed from: a */
    public final ResidencyData m27502a(ResidencyDetailsInput residencyDetailsInput, m53 residencyState, boolean hasResidencyError) {
        return new ResidencyData(residencyDetailsInput, residencyState, hasResidencyError);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getHasResidencyError() {
        return this.hasResidencyError;
    }

    /* renamed from: d, reason: from getter */
    public final ResidencyDetailsInput getResidencyDetailsInput() {
        return this.residencyDetailsInput;
    }

    /* renamed from: e, reason: from getter */
    public final m53 getResidencyState() {
        return this.residencyState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResidencyData)) {
            return false;
        }
        ResidencyData residencyData = (ResidencyData) other;
        return Intrinsics.m123810e(this.residencyDetailsInput, residencyData.residencyDetailsInput) && this.residencyState == residencyData.residencyState && this.hasResidencyError == residencyData.hasResidencyError;
    }

    public int hashCode() {
        ResidencyDetailsInput residencyDetailsInput = this.residencyDetailsInput;
        int iHashCode = (residencyDetailsInput == null ? 0 : residencyDetailsInput.hashCode()) * 31;
        m53 m53Var = this.residencyState;
        return ((iHashCode + (m53Var != null ? m53Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasResidencyError);
    }

    @NotNull
    public String toString() {
        return "ResidencyData(residencyDetailsInput=" + this.residencyDetailsInput + ", residencyState=" + this.residencyState + ", hasResidencyError=" + this.hasResidencyError + ")";
    }

    public /* synthetic */ ResidencyData(ResidencyDetailsInput residencyDetailsInput, m53 m53Var, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(residencyDetailsInput, m53Var, (i14 & 4) != 0 ? false : z14);
    }
}
