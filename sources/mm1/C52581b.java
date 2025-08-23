package mm1;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kv0.BookingConfirmationPresented;
import kv0.EnumC42191g;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import sc1.SummaryModuleFailed;
import tc1.Booking;
import tc1.Checkout;
import tc1.EnumC72094g;
import tc1.Experience;
import tc1.SummaryModulePresented;
import uc1.EnumC75445g;
import uc1.SummaryViewTripSelected;

/* compiled from: ConfirmationScreenTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "checkoutSessionId", "orderId", "Lmm1/c;", "confirmationTrackingEvent", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/clickstream/schema_v5/Event;", "b", "(Ljava/lang/String;Ljava/lang/String;Lmm1/c;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", "lineOfBusinessDomain", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/xx1;)Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mm1.b */
/* loaded from: classes18.dex */
public final class C52581b {

    /* compiled from: ConfirmationScreenTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mm1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f210544a;

        static {
            int[] iArr = new int[EnumC52582c.values().length];
            try {
                iArr[EnumC52582c.f210545d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC52582c.f210546e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC52582c.f210547f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC52582c.f210548g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f210544a = iArr;
        }
    }

    /* renamed from: a */
    public static final String m165185a(xx1 xx1Var) {
        String str = String.format("Booking Confirmation %s", Arrays.copyOf(new Object[]{xx1Var.name()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    /* renamed from: b */
    public static final Event m165186b(@NotNull String checkoutSessionId, @NotNull String orderId, @NotNull EnumC52582c confirmationTrackingEvent, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(confirmationTrackingEvent, "confirmationTrackingEvent");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        int i14 = a.f210544a[confirmationTrackingEvent.ordinal()];
        if (i14 == 1) {
            return new SummaryModulePresented(new tc1.Event(null, "checkout", null, null, EnumC52580a.f210539e.getValue(), null, null, null, 237, null), new Experience(ClickstreamConstants.BOOKING_CONFIRMATION_PAGE, m165185a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new Booking(orderId, EnumC72094g.f289036h), new Checkout(checkoutSessionId));
        }
        if (i14 == 2) {
            return new SummaryModuleFailed(new sc1.Event(null, "checkout", null, null, EnumC52580a.f210540f.getValue(), null, null, null, 237, null), new sc1.Experience(ClickstreamConstants.BOOKING_CONFIRMATION_PAGE, m165185a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new sc1.Booking(orderId));
        }
        if (i14 == 3) {
            return new BookingConfirmationPresented(new kv0.Event(null, "checkout", null, null, null, null, null, null, 253, null), new kv0.Experience(ClickstreamConstants.BOOKING_CONFIRMATION_PAGE, m165185a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new kv0.Checkout(checkoutSessionId), new kv0.Booking(EnumC42191g.f167360g));
        }
        if (i14 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return new SummaryViewTripSelected(new uc1.Event(null, "checkout", null, null, null, null, null, null, 253, null), new uc1.Experience(ClickstreamConstants.BOOKING_CONFIRMATION_PAGE, m165185a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new uc1.Booking(orderId, EnumC75445g.f305516g), new uc1.Checkout(checkoutSessionId));
    }
}
