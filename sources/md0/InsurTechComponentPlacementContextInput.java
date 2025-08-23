package md0;

import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurTechComponentPlacementContextInput.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001c¨\u0006!"}, m122960d2 = {"Lmd0/xp1;", "", "Lmd0/xx1;", "lob", "Lma/w0;", "Lmd0/ak2;", "packageType", "Lmd0/zl2;", "path", "Lmd0/dq1;", AdRevenueScheme.PLACEMENT, "<init>", "(Lmd0/xx1;Lma/w0;Lmd0/zl2;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xx1;", "()Lmd0/xx1;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/zl2;", "()Lmd0/zl2;", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.xp1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InsurTechComponentPlacementContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lob;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ak2> packageType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 path;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<dq1> placement;

    /* JADX WARN: Multi-variable type inference failed */
    public InsurTechComponentPlacementContextInput(@NotNull xx1 lob, @NotNull AbstractC46506w0<? extends ak2> packageType, @NotNull zl2 path, @NotNull AbstractC46506w0<? extends dq1> placement) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.lob = lob;
        this.packageType = packageType;
        this.path = path;
        this.placement = placement;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final xx1 getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ak2> m162417b() {
        return this.packageType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final zl2 getPath() {
        return this.path;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<dq1> m162419d() {
        return this.placement;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurTechComponentPlacementContextInput)) {
            return false;
        }
        InsurTechComponentPlacementContextInput insurTechComponentPlacementContextInput = (InsurTechComponentPlacementContextInput) other;
        return this.lob == insurTechComponentPlacementContextInput.lob && Intrinsics.m123810e(this.packageType, insurTechComponentPlacementContextInput.packageType) && this.path == insurTechComponentPlacementContextInput.path && Intrinsics.m123810e(this.placement, insurTechComponentPlacementContextInput.placement);
    }

    public int hashCode() {
        return (((((this.lob.hashCode() * 31) + this.packageType.hashCode()) * 31) + this.path.hashCode()) * 31) + this.placement.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurTechComponentPlacementContextInput(lob=" + this.lob + ", packageType=" + this.packageType + ", path=" + this.path + ", placement=" + this.placement + ")";
    }

    public /* synthetic */ InsurTechComponentPlacementContextInput(xx1 xx1Var, AbstractC46506w0 abstractC46506w0, zl2 zl2Var, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(xx1Var, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, zl2Var, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
