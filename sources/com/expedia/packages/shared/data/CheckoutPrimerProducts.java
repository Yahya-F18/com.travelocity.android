package com.expedia.packages.shared.data;

import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003Jc\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\""}, m122960d2 = {"Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;", "", Constants.PRODUCT_FLIGHT, "", "Lcom/expedia/packages/shared/data/FlightProduct;", "property", "Lcom/expedia/packages/shared/data/PropertyProduct;", "groundTransfers", "Lcom/expedia/packages/shared/data/GTProduct;", "activities", "Lcom/expedia/packages/shared/data/ActivityProduct;", Constants.SERVICE_PACKAGES, "Lcom/expedia/packages/shared/data/PackagesProduct;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getFlight", "()Ljava/util/List;", "getProperty", "getGroundTransfers", "getActivities", "getPackages", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class CheckoutPrimerProducts {
    public static final int $stable = 8;
    private final List<ActivityProduct> activities;
    private final List<FlightProduct> flight;
    private final List<GTProduct> groundTransfers;
    private final List<PackagesProduct> packages;
    private final List<PropertyProduct> property;

    public CheckoutPrimerProducts(List<FlightProduct> list, List<PropertyProduct> list2, List<GTProduct> list3, List<ActivityProduct> list4, List<PackagesProduct> list5) {
        this.flight = list;
        this.property = list2;
        this.groundTransfers = list3;
        this.activities = list4;
        this.packages = list5;
    }

    public static /* synthetic */ CheckoutPrimerProducts copy$default(CheckoutPrimerProducts checkoutPrimerProducts, List list, List list2, List list3, List list4, List list5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = checkoutPrimerProducts.flight;
        }
        if ((i14 & 2) != 0) {
            list2 = checkoutPrimerProducts.property;
        }
        if ((i14 & 4) != 0) {
            list3 = checkoutPrimerProducts.groundTransfers;
        }
        if ((i14 & 8) != 0) {
            list4 = checkoutPrimerProducts.activities;
        }
        if ((i14 & 16) != 0) {
            list5 = checkoutPrimerProducts.packages;
        }
        List list6 = list5;
        List list7 = list3;
        return checkoutPrimerProducts.copy(list, list2, list7, list4, list6);
    }

    public final List<FlightProduct> component1() {
        return this.flight;
    }

    public final List<PropertyProduct> component2() {
        return this.property;
    }

    public final List<GTProduct> component3() {
        return this.groundTransfers;
    }

    public final List<ActivityProduct> component4() {
        return this.activities;
    }

    public final List<PackagesProduct> component5() {
        return this.packages;
    }

    @NotNull
    public final CheckoutPrimerProducts copy(List<FlightProduct> flight, List<PropertyProduct> property, List<GTProduct> groundTransfers, List<ActivityProduct> activities, List<PackagesProduct> packages) {
        return new CheckoutPrimerProducts(flight, property, groundTransfers, activities, packages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutPrimerProducts)) {
            return false;
        }
        CheckoutPrimerProducts checkoutPrimerProducts = (CheckoutPrimerProducts) other;
        return Intrinsics.m123810e(this.flight, checkoutPrimerProducts.flight) && Intrinsics.m123810e(this.property, checkoutPrimerProducts.property) && Intrinsics.m123810e(this.groundTransfers, checkoutPrimerProducts.groundTransfers) && Intrinsics.m123810e(this.activities, checkoutPrimerProducts.activities) && Intrinsics.m123810e(this.packages, checkoutPrimerProducts.packages);
    }

    public final List<ActivityProduct> getActivities() {
        return this.activities;
    }

    public final List<FlightProduct> getFlight() {
        return this.flight;
    }

    public final List<GTProduct> getGroundTransfers() {
        return this.groundTransfers;
    }

    public final List<PackagesProduct> getPackages() {
        return this.packages;
    }

    public final List<PropertyProduct> getProperty() {
        return this.property;
    }

    public int hashCode() {
        List<FlightProduct> list = this.flight;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PropertyProduct> list2 = this.property;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<GTProduct> list3 = this.groundTransfers;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<ActivityProduct> list4 = this.activities;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<PackagesProduct> list5 = this.packages;
        return iHashCode4 + (list5 != null ? list5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutPrimerProducts(flight=" + this.flight + ", property=" + this.property + ", groundTransfers=" + this.groundTransfers + ", activities=" + this.activities + ", packages=" + this.packages + ")";
    }

    public /* synthetic */ CheckoutPrimerProducts(List list, List list2, List list3, List list4, List list5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, (i14 & 16) != 0 ? null : list5);
    }
}
