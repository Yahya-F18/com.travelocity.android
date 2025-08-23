package com.expedia.bookings.itin.confirmation.productdescription;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductVendorViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ProductVendorViewModel;", "", "vendorName", "", "<init>", "(Ljava/lang/String;)V", "getVendorName", "()Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProductVendorViewModel {
    public static final int $stable = 0;

    @NotNull
    private final String vendorName;

    public ProductVendorViewModel(@NotNull String vendorName) {
        Intrinsics.checkNotNullParameter(vendorName, "vendorName");
        this.vendorName = vendorName;
    }

    @NotNull
    public final String getVendorName() {
        return this.vendorName;
    }
}
