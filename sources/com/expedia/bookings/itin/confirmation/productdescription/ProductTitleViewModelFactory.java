package com.expedia.bookings.itin.confirmation.productdescription;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.itin.tripstore.data.ItinProduct;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTitleViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModelFactory;", "", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "productTitleProvider", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleProvider;)V", "getProductTitleViewModelIfApplicable", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "product", "Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProductTitleViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final ProductTitleProvider productTitleProvider;

    public ProductTitleViewModelFactory(@NotNull IFetchResources fetchResources, @NotNull ProductTitleProvider productTitleProvider) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(productTitleProvider, "productTitleProvider");
        this.fetchResources = fetchResources;
        this.productTitleProvider = productTitleProvider;
    }

    public final ProductTitleViewModel getProductTitleViewModelIfApplicable(@NotNull ItinProduct product) {
        Intrinsics.checkNotNullParameter(product, "product");
        String titleIfApplicable = this.productTitleProvider.getTitleIfApplicable(product);
        if (titleIfApplicable != null) {
            return new ProductTitleViewModelImpl(titleIfApplicable, this.fetchResources.dimenPixelSize(C9867R.dimen.product_title_text_size));
        }
        return null;
    }
}
