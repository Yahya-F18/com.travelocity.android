package com.expedia.packages.udp.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ProductShoppingCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: GTCarouselInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/packages/udp/data/GTCarouselInput;", "", "Lmd0/ty2;", "productShoppingCriteriaInput", "<init>", "(Lmd0/ty2;)V", "component1", "()Lmd0/ty2;", "copy", "(Lmd0/ty2;)Lcom/expedia/packages/udp/data/GTCarouselInput;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/ty2;", "getProductShoppingCriteriaInput", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class GTCarouselInput {
    public static final int $stable = 8;
    private final ProductShoppingCriteriaInput productShoppingCriteriaInput;

    /* JADX WARN: Multi-variable type inference failed */
    public GTCarouselInput() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GTCarouselInput copy$default(GTCarouselInput gTCarouselInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            productShoppingCriteriaInput = gTCarouselInput.productShoppingCriteriaInput;
        }
        return gTCarouselInput.copy(productShoppingCriteriaInput);
    }

    /* renamed from: component1, reason: from getter */
    public final ProductShoppingCriteriaInput getProductShoppingCriteriaInput() {
        return this.productShoppingCriteriaInput;
    }

    @NotNull
    public final GTCarouselInput copy(ProductShoppingCriteriaInput productShoppingCriteriaInput) {
        return new GTCarouselInput(productShoppingCriteriaInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GTCarouselInput) && Intrinsics.m123810e(this.productShoppingCriteriaInput, ((GTCarouselInput) other).productShoppingCriteriaInput);
    }

    public final ProductShoppingCriteriaInput getProductShoppingCriteriaInput() {
        return this.productShoppingCriteriaInput;
    }

    public int hashCode() {
        ProductShoppingCriteriaInput productShoppingCriteriaInput = this.productShoppingCriteriaInput;
        if (productShoppingCriteriaInput == null) {
            return 0;
        }
        return productShoppingCriteriaInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "GTCarouselInput(productShoppingCriteriaInput=" + this.productShoppingCriteriaInput + ")";
    }

    public GTCarouselInput(ProductShoppingCriteriaInput productShoppingCriteriaInput) {
        this.productShoppingCriteriaInput = productShoppingCriteriaInput;
    }

    public /* synthetic */ GTCarouselInput(ProductShoppingCriteriaInput productShoppingCriteriaInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : productShoppingCriteriaInput);
    }
}
