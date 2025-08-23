package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceDetailPriming.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/data/details/InsuranceDetailPriming;", "", "__typename", "", "footer", "header", "Lcom/expedia/cars/data/details/Header;", "products", "", "Lcom/expedia/cars/data/details/Product;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/cars/data/details/Header;Ljava/util/List;)V", "get__typename", "()Ljava/lang/String;", "getFooter", "getHeader", "()Lcom/expedia/cars/data/details/Header;", "getProducts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class InsuranceDetailPriming {
    public static final int $stable = 8;

    @NotNull
    private final String __typename;

    @NotNull
    private final String footer;

    @NotNull
    private final Header header;

    @NotNull
    private final List<Product> products;

    public InsuranceDetailPriming(@NotNull String __typename, @NotNull String footer, @NotNull Header header, @NotNull List<Product> products) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(products, "products");
        this.__typename = __typename;
        this.footer = footer;
        this.header = header;
        this.products = products;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InsuranceDetailPriming copy$default(InsuranceDetailPriming insuranceDetailPriming, String str, String str2, Header header, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = insuranceDetailPriming.__typename;
        }
        if ((i14 & 2) != 0) {
            str2 = insuranceDetailPriming.footer;
        }
        if ((i14 & 4) != 0) {
            header = insuranceDetailPriming.header;
        }
        if ((i14 & 8) != 0) {
            list = insuranceDetailPriming.products;
        }
        return insuranceDetailPriming.copy(str, str2, header, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    public final List<Product> component4() {
        return this.products;
    }

    @NotNull
    public final InsuranceDetailPriming copy(@NotNull String __typename, @NotNull String footer, @NotNull Header header, @NotNull List<Product> products) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(products, "products");
        return new InsuranceDetailPriming(__typename, footer, header, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceDetailPriming)) {
            return false;
        }
        InsuranceDetailPriming insuranceDetailPriming = (InsuranceDetailPriming) other;
        return Intrinsics.m123810e(this.__typename, insuranceDetailPriming.__typename) && Intrinsics.m123810e(this.footer, insuranceDetailPriming.footer) && Intrinsics.m123810e(this.header, insuranceDetailPriming.header) && Intrinsics.m123810e(this.products, insuranceDetailPriming.products);
    }

    @NotNull
    public final String getFooter() {
        return this.footer;
    }

    @NotNull
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    public final List<Product> getProducts() {
        return this.products;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        return (((((this.__typename.hashCode() * 31) + this.footer.hashCode()) * 31) + this.header.hashCode()) * 31) + this.products.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsuranceDetailPriming(__typename=" + this.__typename + ", footer=" + this.footer + ", header=" + this.header + ", products=" + this.products + ")";
    }
}
