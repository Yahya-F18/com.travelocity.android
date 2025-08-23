package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationRouterActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRouterActivityViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRouterActivityViewModel;", "itinCheckoutUtil", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "<init>", "(Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;)V", "routeToCheckout", "", "context", "Landroid/content/Context;", "tripId", "", "errorId", "lob", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationRouterActivityViewModelImpl implements ItinConfirmationRouterActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinCheckoutUtil itinCheckoutUtil;

    public ItinConfirmationRouterActivityViewModelImpl(@NotNull ItinCheckoutUtil itinCheckoutUtil) {
        Intrinsics.checkNotNullParameter(itinCheckoutUtil, "itinCheckoutUtil");
        this.itinCheckoutUtil = itinCheckoutUtil;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationRouterActivityViewModel
    public void routeToCheckout(@NotNull Context context, @NotNull String tripId, String errorId, @NotNull ItinConfirmationType lob) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        ItinCheckoutUtil.DefaultImpls.launchConfirmationWithTripId$default(this.itinCheckoutUtil, context, tripId, errorId, lob, null, false, null, null, 240, null);
    }
}
