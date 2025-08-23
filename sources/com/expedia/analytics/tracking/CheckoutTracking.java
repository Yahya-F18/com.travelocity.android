package com.expedia.analytics.tracking;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEvent;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.clickstream.schema_v5.Event;
import h61.Booking;
import h61.EnumC31454g;
import h61.OrderConfirmationSucceeded;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import mv0.BookingFormPresented;
import org.jetbrains.annotations.NotNull;
import v91.Checkout;
import v91.Experience;
import v91.PurchaseSubmitted;

/* compiled from: CheckoutTracking.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/analytics/tracking/CheckoutTracking;", "", "<init>", "()V", "", "checkoutSessionID", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutTrackingEvent;", "trackingEvents", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lh61/g;", "transactionStatus", "Lcom/eg/clickstream/schema_v5/Event;", "getTrackingEvent", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/checkout/CheckoutTrackingEvent;Lmd0/xx1;Lh61/g;)Lcom/eg/clickstream/schema_v5/Event;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CheckoutTracking {

    @NotNull
    public static final CheckoutTracking INSTANCE = new CheckoutTracking();

    /* compiled from: CheckoutTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckoutTrackingEvent.values().length];
            try {
                iArr[CheckoutTrackingEvent.PURCHASE_SUBMITTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckoutTrackingEvent.BOOKING_FORM_PRESENTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckoutTrackingEvent.ORDER_CONFIRMATION_SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CheckoutTracking() {
    }

    @NotNull
    public final Event getTrackingEvent(@NotNull String checkoutSessionID, @NotNull CheckoutTrackingEvent trackingEvents, @NotNull xx1 lineOfBusiness, @NotNull EnumC31454g transactionStatus) {
        Intrinsics.checkNotNullParameter(checkoutSessionID, "checkoutSessionID");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(transactionStatus, "transactionStatus");
        int i14 = WhenMappings.$EnumSwitchMapping$0[trackingEvents.ordinal()];
        if (i14 == 1) {
            return new PurchaseSubmitted(new v91.Event(null, "checkout", null, null, null, null, null, null, 253, null), new Experience("Booking Form", CheckoutTrackingKt.getPageNameDetailedWithLoB(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new Checkout(checkoutSessionID));
        }
        if (i14 == 2) {
            return new BookingFormPresented(new mv0.Event(null, "checkout", null, null, null, null, null, null, 253, null), new mv0.Experience("Booking Form", CheckoutTrackingKt.getPageNameDetailedWithLoB(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new mv0.Checkout(checkoutSessionID));
        }
        if (i14 == 3) {
            return new OrderConfirmationSucceeded(new h61.Event(null, "checkout", null, null, null, null, null, null, 253, null), new h61.Experience("Booking Form", CheckoutTrackingKt.getPageNameDetailedWithLoB(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new h61.Checkout(checkoutSessionID), new Booking(null, transactionStatus, 1, null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
