package com.expedia.bookings.itin.confirmation.common;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModelImpl;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConfirmationTitleViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u0004\u0018\u00010\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ConfirmationTitleViewModelFactory;", "", "bundleTitleViewModel", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "confirmationTitleProvider", "Lcom/expedia/bookings/itin/confirmation/common/ConfirmationTitleProvider;", "itinConfirmationType", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;Lcom/expedia/bookings/itin/confirmation/common/ConfirmationTitleProvider;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "getConfirmationTitleViewModelIfApplicable", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ConfirmationTitleViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final ProductTitleViewModel bundleTitleViewModel;

    @NotNull
    private final ConfirmationTitleProvider confirmationTitleProvider;

    @NotNull
    private final IFetchResources fetchResources;
    private final ItinConfirmationType itinConfirmationType;

    public ConfirmationTitleViewModelFactory(@NotNull ProductTitleViewModel bundleTitleViewModel, @NotNull ConfirmationTitleProvider confirmationTitleProvider, ItinConfirmationType itinConfirmationType, @NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(bundleTitleViewModel, "bundleTitleViewModel");
        Intrinsics.checkNotNullParameter(confirmationTitleProvider, "confirmationTitleProvider");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.bundleTitleViewModel = bundleTitleViewModel;
        this.confirmationTitleProvider = confirmationTitleProvider;
        this.itinConfirmationType = itinConfirmationType;
        this.fetchResources = fetchResources;
    }

    public final ProductTitleViewModel getConfirmationTitleViewModelIfApplicable() {
        if (this.itinConfirmationType == ItinConfirmationType.BUNDLE) {
            return this.bundleTitleViewModel;
        }
        String titleIfApplicable = this.confirmationTitleProvider.getTitleIfApplicable();
        if (titleIfApplicable != null) {
            return new ProductTitleViewModelImpl(titleIfApplicable, this.fetchResources.dimenPixelSize(C9867R.dimen.confirmation_title_text_size));
        }
        return null;
    }
}
