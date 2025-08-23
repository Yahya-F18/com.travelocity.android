package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppedProductInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/ba3;", "", "Lmd0/jd2;", "products", "Lmd0/jc3;", "shoppingPath", "<init>", "(Lmd0/jd2;Lmd0/jc3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/jd2;", "()Lmd0/jd2;", "b", "Lmd0/jc3;", "()Lmd0/jc3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ba3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ShoppedProductInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final MultiItemProductsInput products;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final jc3 shoppingPath;

    public ShoppedProductInput(@NotNull MultiItemProductsInput products, @NotNull jc3 shoppingPath) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        this.products = products;
        this.shoppingPath = shoppingPath;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final MultiItemProductsInput getProducts() {
        return this.products;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final jc3 getShoppingPath() {
        return this.shoppingPath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppedProductInput)) {
            return false;
        }
        ShoppedProductInput shoppedProductInput = (ShoppedProductInput) other;
        return Intrinsics.m123810e(this.products, shoppedProductInput.products) && this.shoppingPath == shoppedProductInput.shoppingPath;
    }

    public int hashCode() {
        return (this.products.hashCode() * 31) + this.shoppingPath.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppedProductInput(products=" + this.products + ", shoppingPath=" + this.shoppingPath + ")";
    }
}
