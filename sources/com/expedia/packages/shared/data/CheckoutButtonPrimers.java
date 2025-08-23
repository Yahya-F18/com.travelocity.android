package com.expedia.packages.shared.data;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.packages.data.ClickAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JM\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006."}, m122960d2 = {"Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;", "", "checkoutText", "", "products", "Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;", "checkoutClickAnalytics", "Lcom/expedia/packages/data/ClickAnalytics;", "errorAnalytics", "totalPrice", "Lcom/expedia/bookings/platformfeatures/Money;", "checkoutOptions", "", "Lcom/expedia/packages/shared/data/CheckoutOption;", "<init>", "(Ljava/lang/String;Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;Lcom/expedia/packages/data/ClickAnalytics;Lcom/expedia/packages/data/ClickAnalytics;Lcom/expedia/bookings/platformfeatures/Money;Ljava/util/List;)V", "getCheckoutText", "()Ljava/lang/String;", "getProducts", "()Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;", "setProducts", "(Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;)V", "getCheckoutClickAnalytics", "()Lcom/expedia/packages/data/ClickAnalytics;", "getErrorAnalytics", "getTotalPrice", "()Lcom/expedia/bookings/platformfeatures/Money;", "setTotalPrice", "(Lcom/expedia/bookings/platformfeatures/Money;)V", "getCheckoutOptions", "()Ljava/util/List;", "setCheckoutOptions", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class CheckoutButtonPrimers {
    public static final int $stable = 8;

    @NotNull
    private final ClickAnalytics checkoutClickAnalytics;

    @NotNull
    private List<CheckoutOption> checkoutOptions;

    @NotNull
    private final String checkoutText;

    @NotNull
    private final ClickAnalytics errorAnalytics;

    @NotNull
    private CheckoutPrimerProducts products;
    private Money totalPrice;

    public CheckoutButtonPrimers(@NotNull String checkoutText, @NotNull CheckoutPrimerProducts products, @NotNull ClickAnalytics checkoutClickAnalytics, @NotNull ClickAnalytics errorAnalytics, Money money, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(checkoutText, "checkoutText");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(checkoutClickAnalytics, "checkoutClickAnalytics");
        Intrinsics.checkNotNullParameter(errorAnalytics, "errorAnalytics");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        this.checkoutText = checkoutText;
        this.products = products;
        this.checkoutClickAnalytics = checkoutClickAnalytics;
        this.errorAnalytics = errorAnalytics;
        this.totalPrice = money;
        this.checkoutOptions = checkoutOptions;
    }

    public static /* synthetic */ CheckoutButtonPrimers copy$default(CheckoutButtonPrimers checkoutButtonPrimers, String str, CheckoutPrimerProducts checkoutPrimerProducts, ClickAnalytics clickAnalytics, ClickAnalytics clickAnalytics2, Money money, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = checkoutButtonPrimers.checkoutText;
        }
        if ((i14 & 2) != 0) {
            checkoutPrimerProducts = checkoutButtonPrimers.products;
        }
        if ((i14 & 4) != 0) {
            clickAnalytics = checkoutButtonPrimers.checkoutClickAnalytics;
        }
        if ((i14 & 8) != 0) {
            clickAnalytics2 = checkoutButtonPrimers.errorAnalytics;
        }
        if ((i14 & 16) != 0) {
            money = checkoutButtonPrimers.totalPrice;
        }
        if ((i14 & 32) != 0) {
            list = checkoutButtonPrimers.checkoutOptions;
        }
        Money money2 = money;
        List list2 = list;
        return checkoutButtonPrimers.copy(str, checkoutPrimerProducts, clickAnalytics, clickAnalytics2, money2, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCheckoutText() {
        return this.checkoutText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CheckoutPrimerProducts getProducts() {
        return this.products;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ClickAnalytics getCheckoutClickAnalytics() {
        return this.checkoutClickAnalytics;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final ClickAnalytics getErrorAnalytics() {
        return this.errorAnalytics;
    }

    /* renamed from: component5, reason: from getter */
    public final Money getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    public final List<CheckoutOption> component6() {
        return this.checkoutOptions;
    }

    @NotNull
    public final CheckoutButtonPrimers copy(@NotNull String checkoutText, @NotNull CheckoutPrimerProducts products, @NotNull ClickAnalytics checkoutClickAnalytics, @NotNull ClickAnalytics errorAnalytics, Money totalPrice, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(checkoutText, "checkoutText");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(checkoutClickAnalytics, "checkoutClickAnalytics");
        Intrinsics.checkNotNullParameter(errorAnalytics, "errorAnalytics");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        return new CheckoutButtonPrimers(checkoutText, products, checkoutClickAnalytics, errorAnalytics, totalPrice, checkoutOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutButtonPrimers)) {
            return false;
        }
        CheckoutButtonPrimers checkoutButtonPrimers = (CheckoutButtonPrimers) other;
        return Intrinsics.m123810e(this.checkoutText, checkoutButtonPrimers.checkoutText) && Intrinsics.m123810e(this.products, checkoutButtonPrimers.products) && Intrinsics.m123810e(this.checkoutClickAnalytics, checkoutButtonPrimers.checkoutClickAnalytics) && Intrinsics.m123810e(this.errorAnalytics, checkoutButtonPrimers.errorAnalytics) && Intrinsics.m123810e(this.totalPrice, checkoutButtonPrimers.totalPrice) && Intrinsics.m123810e(this.checkoutOptions, checkoutButtonPrimers.checkoutOptions);
    }

    @NotNull
    public final ClickAnalytics getCheckoutClickAnalytics() {
        return this.checkoutClickAnalytics;
    }

    @NotNull
    public final List<CheckoutOption> getCheckoutOptions() {
        return this.checkoutOptions;
    }

    @NotNull
    public final String getCheckoutText() {
        return this.checkoutText;
    }

    @NotNull
    public final ClickAnalytics getErrorAnalytics() {
        return this.errorAnalytics;
    }

    @NotNull
    public final CheckoutPrimerProducts getProducts() {
        return this.products;
    }

    public final Money getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((this.checkoutText.hashCode() * 31) + this.products.hashCode()) * 31) + this.checkoutClickAnalytics.hashCode()) * 31) + this.errorAnalytics.hashCode()) * 31;
        Money money = this.totalPrice;
        return ((iHashCode + (money == null ? 0 : money.hashCode())) * 31) + this.checkoutOptions.hashCode();
    }

    public final void setCheckoutOptions(@NotNull List<CheckoutOption> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.checkoutOptions = list;
    }

    public final void setProducts(@NotNull CheckoutPrimerProducts checkoutPrimerProducts) {
        Intrinsics.checkNotNullParameter(checkoutPrimerProducts, "<set-?>");
        this.products = checkoutPrimerProducts;
    }

    public final void setTotalPrice(Money money) {
        this.totalPrice = money;
    }

    @NotNull
    public String toString() {
        return "CheckoutButtonPrimers(checkoutText=" + this.checkoutText + ", products=" + this.products + ", checkoutClickAnalytics=" + this.checkoutClickAnalytics + ", errorAnalytics=" + this.errorAnalytics + ", totalPrice=" + this.totalPrice + ", checkoutOptions=" + this.checkoutOptions + ")";
    }
}
