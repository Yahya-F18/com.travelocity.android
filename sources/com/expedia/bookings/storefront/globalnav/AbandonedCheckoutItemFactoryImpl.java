package com.expedia.bookings.storefront.globalnav;

import com.expedia.bookings.androidcommon.uilistitem.AbandonedCheckoutItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ss.AbandonedCheckoutPriceDetailsQuery;
import u62.EnumC74869a;
import u62.PrepareCheckoutState;
import us.HomeCard;

/* compiled from: AbandonedCheckoutItemFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jk\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactoryImpl;", "Lcom/expedia/bookings/storefront/globalnav/AbandonedCheckoutItemFactory;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "isErrorState", "Lu62/j0;", "prepareCheckoutState", "Lss/a$a;", "abandonedCheckoutPriceDetails", "", "heading", "Lus/f;", "homeCard", "abandonedCheckoutId", "isFinishedBookingV1", "isFinishedBookingV2", "isFnFVersion", "shouldAddBottomPadding", "Lcom/expedia/bookings/androidcommon/uilistitem/AbandonedCheckoutItem;", "createAbandonedCheckoutItem", "(ZLu62/j0;Lss/a$a;Ljava/lang/String;Lus/f;Ljava/lang/String;ZZZZ)Lcom/expedia/bookings/androidcommon/uilistitem/AbandonedCheckoutItem;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AbandonedCheckoutItemFactoryImpl implements AbandonedCheckoutItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public AbandonedCheckoutItemFactoryImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.bookings.storefront.globalnav.AbandonedCheckoutItemFactory
    public AbandonedCheckoutItem createAbandonedCheckoutItem(boolean isErrorState, PrepareCheckoutState prepareCheckoutState, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails, String heading, HomeCard homeCard, String abandonedCheckoutId, boolean isFinishedBookingV1, boolean isFinishedBookingV2, boolean isFnFVersion, boolean shouldAddBottomPadding) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FINISH_YOUR_BOOKING_V2, false, 2, null) || isFinishedBookingV2) {
            return new AbandonedCheckoutItem(heading, homeCard, abandonedCheckoutPriceDetails, prepareCheckoutState, abandonedCheckoutId, isErrorState, EnumC74869a.f302688d, null, false, false, 896, null);
        }
        if (!TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FINISH_YOUR_BOOKING, false, 2, null) && !isFinishedBookingV1) {
            return null;
        }
        return new AbandonedCheckoutItem(heading, homeCard, abandonedCheckoutPriceDetails, null, abandonedCheckoutId, isErrorState, null, null, isFnFVersion, shouldAddBottomPadding, 128, null);
    }
}
