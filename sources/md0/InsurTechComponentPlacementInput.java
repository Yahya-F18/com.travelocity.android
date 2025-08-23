package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurTechComponentPlacementInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lmd0/yp1;", "", "Lmd0/xp1;", "placementContext", "Lma/w0;", "", "position", "", "productType", "<init>", "(Lmd0/xp1;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xp1;", "()Lmd0/xp1;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.yp1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InsurTechComponentPlacementInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurTechComponentPlacementContextInput placementContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> position;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> productType;

    public InsurTechComponentPlacementInput(@NotNull InsurTechComponentPlacementContextInput placementContext, @NotNull AbstractC46506w0<Integer> position, @NotNull AbstractC46506w0<String> productType) {
        Intrinsics.checkNotNullParameter(placementContext, "placementContext");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(productType, "productType");
        this.placementContext = placementContext;
        this.position = position;
        this.productType = productType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InsurTechComponentPlacementContextInput getPlacementContext() {
        return this.placementContext;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Integer> m162943b() {
        return this.position;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m162944c() {
        return this.productType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurTechComponentPlacementInput)) {
            return false;
        }
        InsurTechComponentPlacementInput insurTechComponentPlacementInput = (InsurTechComponentPlacementInput) other;
        return Intrinsics.m123810e(this.placementContext, insurTechComponentPlacementInput.placementContext) && Intrinsics.m123810e(this.position, insurTechComponentPlacementInput.position) && Intrinsics.m123810e(this.productType, insurTechComponentPlacementInput.productType);
    }

    public int hashCode() {
        return (((this.placementContext.hashCode() * 31) + this.position.hashCode()) * 31) + this.productType.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurTechComponentPlacementInput(placementContext=" + this.placementContext + ", position=" + this.position + ", productType=" + this.productType + ")";
    }

    public /* synthetic */ InsurTechComponentPlacementInput(InsurTechComponentPlacementContextInput insurTechComponentPlacementContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(insurTechComponentPlacementContextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
