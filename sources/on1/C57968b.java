package on1;

import cb1.SaveYourWayBankCashSelected;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import gb1.SaveYourWayMessagePresented;
import hb1.SaveYourWayModulePresented;
import ib1.SaveYourWaySaveNowSelected;
import j51.OnekeyEarnMessageFailed;
import jm1.C37236i;
import k51.OnekeyEarnMessagePresented;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import l41.OnekeyBurnCashSelected;
import m41.OnekeyBurnModuleFailed;
import md0.xx1;
import n41.OnekeyBurnModulePresented;
import o41.OnekeyCashBreakdownPresented;
import org.jetbrains.annotations.NotNull;
import p41.OnekeyCashBreakdownSelected;
import v51.OnekeySaveCashSelected;
import w51.OnekeySignInFailed;
import x51.Checkout;
import x51.Experience;
import x51.OnekeySignInPresented;
import y51.OnekeySignInSelected;

/* compiled from: LoyaltyModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lon1/a;", "eventName", "", "actionReason", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lon1/a;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: on1.b */
/* loaded from: classes18.dex */
public final class C57968b {

    /* compiled from: LoyaltyModuleTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: on1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f230530a;

        static {
            int[] iArr = new int[EnumC57967a.values().length];
            try {
                iArr[EnumC57967a.f230513d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC57967a.f230514e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC57967a.f230515f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC57967a.f230517h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC57967a.f230516g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC57967a.f230518i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC57967a.f230519j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC57967a.f230520k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC57967a.f230521l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC57967a.f230522m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC57967a.f230523n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC57967a.f230524o.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC57967a.f230525p.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC57967a.f230526q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC57967a.f230527r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f230530a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Event m181276a(@NotNull EnumC57967a eventName, String str, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        switch (a.f230530a[eventName.ordinal()]) {
            case 1:
                return new OnekeySignInPresented(new x51.Event(null, "onekey", null, null, null, null, null, null, 253, null), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), null, new Checkout(checkoutSessionId), 4, null);
            case 2:
                return new OnekeySignInSelected(new y51.Event(null, "onekey", null, null, FlightsConstants.SIGN_IN_DEEPLINK_PATH, null, null, null, 237, null), new y51.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), null, new y51.Checkout(checkoutSessionId), 4, null);
            case 3:
                return new OnekeyEarnMessagePresented(new k51.Event(null, "onekey", null, null, null, null, null, null, 253, null), new k51.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new k51.Checkout(checkoutSessionId));
            case 4:
                return new OnekeyCashBreakdownPresented(new o41.Event(null, "onekey", null, null, "onekey_cash", null, null, null, 237, null), new o41.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new o41.Checkout(checkoutSessionId));
            case 5:
                return new OnekeyCashBreakdownSelected(new p41.Event(null, "onekey", null, null, "onekey_cash", null, null, null, 237, null), new p41.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new p41.Checkout(checkoutSessionId));
            case 6:
                return new OnekeyEarnMessageFailed(new j51.Event(null, "onekey", null, null, null, null, null, null, 253, null), new j51.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new j51.Checkout(checkoutSessionId));
            case 7:
                return new OnekeySignInFailed(new w51.Event(null, "onekey", null, null, null, null, null, null, 253, null), new w51.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), null, new w51.Checkout(checkoutSessionId), 4, null);
            case 8:
                return new OnekeyBurnModulePresented(new n41.Event(null, "onekey", null, null, null, str, null, null, 221, null), new n41.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new n41.Checkout(checkoutSessionId));
            case 9:
                return new OnekeyBurnModuleFailed(new m41.Event(null, "onekey", null, null, null, null, null, null, 253, null), new m41.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new m41.Checkout(checkoutSessionId));
            case 10:
                return new OnekeyBurnCashSelected(new l41.Event(null, "onekey", null, null, null, null, null, null, 253, null), new l41.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new l41.Checkout(checkoutSessionId));
            case 11:
                return new OnekeySaveCashSelected(new v51.Event(null, "onekey", null, null, null, null, null, null, 253, null), new v51.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new v51.Checkout(checkoutSessionId));
            case 12:
                return new SaveYourWayModulePresented(new hb1.Event(null, "onekey", null, null, null, null, null, null, 253, null), new hb1.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new hb1.Checkout(checkoutSessionId));
            case 13:
                return new SaveYourWayBankCashSelected(new cb1.Event(null, "onekey", null, null, null, null, null, null, 253, null), new cb1.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new cb1.Checkout(checkoutSessionId));
            case 14:
                return new SaveYourWaySaveNowSelected(new ib1.Event(null, "onekey", null, null, null, null, null, null, 253, null), new ib1.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new ib1.Checkout(checkoutSessionId));
            case 15:
                return new SaveYourWayMessagePresented(new gb1.Event(null, "onekey", null, null, null, null, null, null, 253, null), new gb1.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new gb1.Checkout(checkoutSessionId));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Event m181277b(EnumC57967a enumC57967a, String str, String str2, xx1 xx1Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return m181276a(enumC57967a, str, str2, xx1Var);
    }
}
