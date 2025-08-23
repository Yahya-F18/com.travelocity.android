package bp1;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jm1.C37236i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import o71.Checkout;
import o71.Event;
import o71.Experience;
import o71.Identifiers;
import o71.PriceDetailsFailed;
import org.jetbrains.annotations.NotNull;
import p71.PriceDetailsPresented;

/* compiled from: PriceDetailsTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lp71/f;", "b", "(Ljava/lang/String;Lmd0/xx1;)Lp71/f;", "Lo71/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd0/xx1;)Lo71/g;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bp1.t */
/* loaded from: classes18.dex */
public final class C6829t {
    @NotNull
    /* renamed from: a */
    public static final PriceDetailsFailed m29444a(String str, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new PriceDetailsFailed(new Event("Outcome", "checkout", null, null, null, null, null, null, 252, null), Identifiers.INSTANCE.m177852a().m177851a(), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), null, new Checkout(str), 8, null);
    }

    @NotNull
    /* renamed from: b */
    public static final PriceDetailsPresented m29445b(String str, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new PriceDetailsPresented(new p71.Event("Impression", "checkout", null, null, null, null, null, null, 252, null), p71.Identifiers.INSTANCE.m186598a().m186597a(), new p71.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), null, new p71.Checkout(str), 8, null);
    }
}
