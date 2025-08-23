package xk0;

import com.expedia.bookings.androidcommon.checkout.CheckoutUpsellOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import sy.LodgingPrepareCheckoutAction;

/* compiled from: CheckoutWebViewFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;", "data", "", "Lsy/b8$d;", "b", "(Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;)Ljava/util/List;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk0.d */
/* loaded from: classes17.dex */
public final class C83130d {
    /* renamed from: b */
    public static final List<LodgingPrepareCheckoutAction.CheckoutOption> m262344b(CheckoutUpsellOptions checkoutUpsellOptions) {
        Long propertyUpsellAmount;
        Long rateUpsellAmount;
        Boolean roomUpgradeEligible;
        Boolean roomUpsell;
        Boolean rateUpgradeEligible;
        Boolean rateUpsell;
        List listM123516c = C41062e.m123516c();
        if (checkoutUpsellOptions != null && (rateUpsell = checkoutUpsellOptions.getRateUpsell()) != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("RATE_UPSELL", String.valueOf(rateUpsell.booleanValue())));
        }
        if (checkoutUpsellOptions != null && (rateUpgradeEligible = checkoutUpsellOptions.getRateUpgradeEligible()) != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("RATE_UPGRADE_ELIGIBLE", String.valueOf(rateUpgradeEligible.booleanValue())));
        }
        if (checkoutUpsellOptions != null && (roomUpsell = checkoutUpsellOptions.getRoomUpsell()) != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("ROOM_UPSELL", String.valueOf(roomUpsell.booleanValue())));
        }
        if (checkoutUpsellOptions != null && (roomUpgradeEligible = checkoutUpsellOptions.getRoomUpgradeEligible()) != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("ROOM_UPGRADE_ELIGIBLE", String.valueOf(roomUpgradeEligible.booleanValue())));
        }
        if (checkoutUpsellOptions != null && (rateUpsellAmount = checkoutUpsellOptions.getRateUpsellAmount()) != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("RATE_UPSELL_AMOUNT", String.valueOf(rateUpsellAmount.longValue())));
        }
        if (checkoutUpsellOptions != null && (propertyUpsellAmount = checkoutUpsellOptions.getPropertyUpsellAmount()) != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("PROPERTY_UPSELL_AMOUNT", String.valueOf(propertyUpsellAmount.longValue())));
        }
        return C41062e.m123514a(listM123516c);
    }
}
