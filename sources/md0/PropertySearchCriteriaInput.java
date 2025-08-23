package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertySearchCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/w23;", "", "Lmd0/lw2;", "primary", "Lma/w0;", "Lmd0/ge3;", "secondary", "<init>", "(Lmd0/lw2;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/lw2;Lma/w0;)Lmd0/w23;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/lw2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/lw2;", "b", "Lma/w0;", "d", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.w23, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertySearchCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryPropertyCriteriaInput primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> secondary;

    public PropertySearchCriteriaInput(@NotNull PrimaryPropertyCriteriaInput primary, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        this.primary = primary;
        this.secondary = secondary;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ PropertySearchCriteriaInput m161534b(PropertySearchCriteriaInput propertySearchCriteriaInput, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            primaryPropertyCriteriaInput = propertySearchCriteriaInput.primary;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = propertySearchCriteriaInput.secondary;
        }
        return propertySearchCriteriaInput.m161535a(primaryPropertyCriteriaInput, abstractC46506w0);
    }

    @NotNull
    /* renamed from: a */
    public final PropertySearchCriteriaInput m161535a(@NotNull PrimaryPropertyCriteriaInput primary, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        return new PropertySearchCriteriaInput(primary, secondary);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PrimaryPropertyCriteriaInput getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m161537d() {
        return this.secondary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySearchCriteriaInput)) {
            return false;
        }
        PropertySearchCriteriaInput propertySearchCriteriaInput = (PropertySearchCriteriaInput) other;
        return Intrinsics.m123810e(this.primary, propertySearchCriteriaInput.primary) && Intrinsics.m123810e(this.secondary, propertySearchCriteriaInput.secondary);
    }

    public int hashCode() {
        return (this.primary.hashCode() * 31) + this.secondary.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertySearchCriteriaInput(primary=" + this.primary + ", secondary=" + this.secondary + ")";
    }

    public /* synthetic */ PropertySearchCriteriaInput(PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(primaryPropertyCriteriaInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
