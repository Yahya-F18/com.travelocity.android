package zm1;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import jm1.C37236i;
import k11.GiftCardApplySelected;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import l11.GiftCardModuleFailed;
import m11.Checkout;
import m11.Experience;
import m11.GiftCardModulePresented;
import md0.xx1;
import n11.GiftCardModuleSelected;
import o11.GiftCardSuccessPresented;
import org.jetbrains.annotations.NotNull;

/* compiled from: GiftCardModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lzm1/a;", "eventName", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzm1/a;Ljava/lang/String;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zm1.b */
/* loaded from: classes18.dex */
public final class C88005b {

    /* compiled from: GiftCardModuleTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zm1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364180a;

        static {
            int[] iArr = new int[EnumC88004a.values().length];
            try {
                iArr[EnumC88004a.f364173d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC88004a.f364175f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC88004a.f364174e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC88004a.f364176g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC88004a.f364177h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f364180a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Event m276768a(@NotNull EnumC88004a eventName, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        int i14 = a.f364180a[eventName.ordinal()];
        if (i14 == 1) {
            return new GiftCardModulePresented(new m11.Event(null, "checkout", null, null, null, null, null, null, 253, null), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new Checkout(checkoutSessionId));
        }
        if (i14 == 2) {
            return new GiftCardModuleSelected(new n11.Event(null, "checkout", null, null, null, null, null, null, 253, null), new n11.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new n11.Checkout(checkoutSessionId));
        }
        if (i14 == 3) {
            return new GiftCardModuleFailed(new l11.Event(null, "checkout", null, null, null, null, null, null, 253, null), new l11.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new l11.Checkout(checkoutSessionId));
        }
        if (i14 == 4) {
            return new GiftCardApplySelected(new k11.Event(null, "checkout", null, null, null, null, null, null, 253, null), new k11.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new k11.Checkout(checkoutSessionId));
        }
        if (i14 == 5) {
            return new GiftCardSuccessPresented(new o11.Event(null, "checkout", null, null, null, null, null, null, 253, null), new o11.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new o11.Checkout(checkoutSessionId));
        }
        throw new NoWhenBranchMatchedException();
    }
}
