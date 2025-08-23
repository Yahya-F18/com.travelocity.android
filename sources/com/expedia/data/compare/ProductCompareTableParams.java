package com.expedia.data.compare;

import com.google.gson.C19427e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.TripItemsToCompareInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCompareTableParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/data/compare/ProductCompareTableParams;", "", "Lcom/expedia/data/compare/SheetToolbar;", "toolbar", "Lmd0/kr3;", "tripItemsToCompareInput", "<init>", "(Lcom/expedia/data/compare/SheetToolbar;Lmd0/kr3;)V", "component1", "()Lcom/expedia/data/compare/SheetToolbar;", "component2", "()Lmd0/kr3;", "copy", "(Lcom/expedia/data/compare/SheetToolbar;Lmd0/kr3;)Lcom/expedia/data/compare/ProductCompareTableParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/data/compare/SheetToolbar;", "getToolbar", "Lmd0/kr3;", "getTripItemsToCompareInput", "Builder", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ProductCompareTableParams {
    public static final int $stable = 8;
    private final SheetToolbar toolbar;
    private final TripItemsToCompareInput tripItemsToCompareInput;

    /* compiled from: ProductCompareTableParams.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u000bJ\u001d\u0010\u0006\u001a\u00020\n2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\fJ\u0017\u0010\b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0002\b\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/data/compare/ProductCompareTableParams$Builder;", "", "<init>", "()V", "tripId", "", "tripItems", "", "toolbar", "Lcom/expedia/data/compare/SheetToolbar;", "", "tripId$shopping_store_release", "tripItems$shopping_store_release", "toolbar$shopping_store_release", "build", "Lcom/expedia/data/compare/ProductCompareTableParams;", "build$shopping_store_release", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private SheetToolbar toolbar;
        private String tripId;
        private List<String> tripItems;

        public final ProductCompareTableParams build$shopping_store_release() {
            String str = this.tripId;
            if (str == null) {
                return null;
            }
            return new ProductCompareTableParams(this.toolbar, new TripItemsToCompareInput(str, AbstractC46506w0.INSTANCE.m146518b(this.tripItems)));
        }

        public final void toolbar$shopping_store_release(String toolbar) {
            this.toolbar = (SheetToolbar) new C19427e().m53906l(toolbar, SheetToolbar.class);
        }

        public final void tripId$shopping_store_release(String tripId) {
            this.tripId = tripId;
        }

        public final void tripItems$shopping_store_release(List<String> tripItems) {
            this.tripItems = tripItems;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductCompareTableParams() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ProductCompareTableParams copy$default(ProductCompareTableParams productCompareTableParams, SheetToolbar sheetToolbar, TripItemsToCompareInput kr3Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sheetToolbar = productCompareTableParams.toolbar;
        }
        if ((i14 & 2) != 0) {
            kr3Var = productCompareTableParams.tripItemsToCompareInput;
        }
        return productCompareTableParams.copy(sheetToolbar, kr3Var);
    }

    /* renamed from: component1, reason: from getter */
    public final SheetToolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: component2, reason: from getter */
    public final TripItemsToCompareInput getTripItemsToCompareInput() {
        return this.tripItemsToCompareInput;
    }

    @NotNull
    public final ProductCompareTableParams copy(SheetToolbar toolbar, TripItemsToCompareInput tripItemsToCompareInput) {
        return new ProductCompareTableParams(toolbar, tripItemsToCompareInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductCompareTableParams)) {
            return false;
        }
        ProductCompareTableParams productCompareTableParams = (ProductCompareTableParams) other;
        return Intrinsics.m123810e(this.toolbar, productCompareTableParams.toolbar) && Intrinsics.m123810e(this.tripItemsToCompareInput, productCompareTableParams.tripItemsToCompareInput);
    }

    public final SheetToolbar getToolbar() {
        return this.toolbar;
    }

    public final TripItemsToCompareInput getTripItemsToCompareInput() {
        return this.tripItemsToCompareInput;
    }

    public int hashCode() {
        SheetToolbar sheetToolbar = this.toolbar;
        int iHashCode = (sheetToolbar == null ? 0 : sheetToolbar.hashCode()) * 31;
        TripItemsToCompareInput kr3Var = this.tripItemsToCompareInput;
        return iHashCode + (kr3Var != null ? kr3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductCompareTableParams(toolbar=" + this.toolbar + ", tripItemsToCompareInput=" + this.tripItemsToCompareInput + ")";
    }

    public ProductCompareTableParams(SheetToolbar sheetToolbar, TripItemsToCompareInput kr3Var) {
        this.toolbar = sheetToolbar;
        this.tripItemsToCompareInput = kr3Var;
    }

    public /* synthetic */ ProductCompareTableParams(SheetToolbar sheetToolbar, TripItemsToCompareInput kr3Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : sheetToolbar, (i14 & 2) != 0 ? null : kr3Var);
    }
}
