package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductShoppingCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/ty2;", "", "Lmd0/jw2;", "primarySearchCriteria", "Lma/w0;", "Lmd0/ge3;", "secondaryCriteria", "<init>", "(Lmd0/jw2;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/jw2;Lma/w0;)Lmd0/ty2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/jw2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/jw2;", "b", "Lma/w0;", "d", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ty2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ProductShoppingCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryProductShoppingCriteriaInput primarySearchCriteria;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria;

    public ProductShoppingCriteriaInput(@NotNull PrimaryProductShoppingCriteriaInput primarySearchCriteria, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria) {
        Intrinsics.checkNotNullParameter(primarySearchCriteria, "primarySearchCriteria");
        Intrinsics.checkNotNullParameter(secondaryCriteria, "secondaryCriteria");
        this.primarySearchCriteria = primarySearchCriteria;
        this.secondaryCriteria = secondaryCriteria;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ ProductShoppingCriteriaInput m158842b(ProductShoppingCriteriaInput productShoppingCriteriaInput, PrimaryProductShoppingCriteriaInput primaryProductShoppingCriteriaInput, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            primaryProductShoppingCriteriaInput = productShoppingCriteriaInput.primarySearchCriteria;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = productShoppingCriteriaInput.secondaryCriteria;
        }
        return productShoppingCriteriaInput.m158843a(primaryProductShoppingCriteriaInput, abstractC46506w0);
    }

    @NotNull
    /* renamed from: a */
    public final ProductShoppingCriteriaInput m158843a(@NotNull PrimaryProductShoppingCriteriaInput primarySearchCriteria, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria) {
        Intrinsics.checkNotNullParameter(primarySearchCriteria, "primarySearchCriteria");
        Intrinsics.checkNotNullParameter(secondaryCriteria, "secondaryCriteria");
        return new ProductShoppingCriteriaInput(primarySearchCriteria, secondaryCriteria);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PrimaryProductShoppingCriteriaInput getPrimarySearchCriteria() {
        return this.primarySearchCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m158845d() {
        return this.secondaryCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductShoppingCriteriaInput)) {
            return false;
        }
        ProductShoppingCriteriaInput productShoppingCriteriaInput = (ProductShoppingCriteriaInput) other;
        return Intrinsics.m123810e(this.primarySearchCriteria, productShoppingCriteriaInput.primarySearchCriteria) && Intrinsics.m123810e(this.secondaryCriteria, productShoppingCriteriaInput.secondaryCriteria);
    }

    public int hashCode() {
        return (this.primarySearchCriteria.hashCode() * 31) + this.secondaryCriteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductShoppingCriteriaInput(primarySearchCriteria=" + this.primarySearchCriteria + ", secondaryCriteria=" + this.secondaryCriteria + ")";
    }
}
