package xo1;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iz0.Event;
import iz0.ExitIntentOverlayPresented;
import iz0.Experience;
import iz0.Identifiers;
import jm1.C37236i;
import jz0.ExitIntentOverlaySelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExitSheetTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Liz0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/xx1;)Liz0/b;", "", "actionLocation", "Ljz0/b;", "b", "(Ljava/lang/String;Lmd0/xx1;)Ljz0/b;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xo1.i */
/* loaded from: classes18.dex */
public final class C83555i {
    @NotNull
    /* renamed from: a */
    public static final ExitIntentOverlayPresented m263285a(@NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new ExitIntentOverlayPresented(new Event(null, "checkout", null, null, null, null, null, null, 253, null), new Identifiers(null, null, 3, null), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null));
    }

    @NotNull
    /* renamed from: b */
    public static final ExitIntentOverlaySelected m263286b(@NotNull String actionLocation, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new ExitIntentOverlaySelected(new jz0.Event(null, "checkout", null, null, actionLocation, null, null, null, 237, null), new jz0.Identifiers(null, null, 3, null), new jz0.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null));
    }
}
