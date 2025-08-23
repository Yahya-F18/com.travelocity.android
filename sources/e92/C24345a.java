package e92;

import a31.InsuranceResidencySelectionFailed;
import b31.InsuranceValidationFailed;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.schema_v5.Event;
import d92.C21382a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import s21.InsuranceBookingFailed;
import t21.InsuranceLinkSelected;
import u21.InsuranceModuleFailed;
import w21.Checkout;
import w21.Experience;
import w21.InsuranceModulePresented;
import x21.InsuranceOptionSelected;
import y21.InsuranceOptionSelectionFailed;
import z21.InsuranceResidencySelected;

/* compiled from: InsuranceTracking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Le92/a;", "", "<init>", "()V", "", "checkoutSessionId", "Le92/b;", "insuranceTrackingData", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Le92/b;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e92.a */
/* loaded from: classes19.dex */
public final class C24345a {

    /* renamed from: a */
    @NotNull
    public static final C24345a f86497a = new C24345a();

    /* renamed from: a */
    public final Event m71946a(@NotNull String checkoutSessionId, @NotNull InsuranceTrackingData insuranceTrackingData, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(insuranceTrackingData, "insuranceTrackingData");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        String eventName = insuranceTrackingData.getEventName();
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86501e.getValue())) {
            return new InsuranceModulePresented(new w21.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new Checkout(checkoutSessionId, null, 2, null));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86502f.getValue())) {
            return new InsuranceModuleFailed(new u21.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new u21.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new u21.Checkout(checkoutSessionId, null, 2, null));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86503g.getValue())) {
            return new InsuranceResidencySelected(new z21.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new z21.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new z21.Checkout(checkoutSessionId, null, 2, null));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86504h.getValue())) {
            return new InsuranceLinkSelected(new t21.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new t21.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new t21.Checkout(checkoutSessionId));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86505i.getValue())) {
            return new InsuranceOptionSelected(new x21.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new x21.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new x21.Checkout(checkoutSessionId, null, 2, null));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86506j.getValue())) {
            return new InsuranceOptionSelectionFailed(new y21.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new y21.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new y21.Checkout(checkoutSessionId, null, 2, null));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86507k.getValue())) {
            return new InsuranceResidencySelectionFailed(new a31.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new a31.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new a31.Checkout(checkoutSessionId, null, 2, null));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86508l.getValue())) {
            return new InsuranceValidationFailed(new b31.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new b31.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new b31.Checkout(checkoutSessionId));
        }
        if (Intrinsics.m123810e(eventName, EnumC24347c.f86509m.getValue())) {
            return new InsuranceBookingFailed(new s21.Event(null, ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, null, null, "insurance-module", insuranceTrackingData.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, null), new s21.Experience("Booking Form", C21382a.m62766a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new s21.Checkout(checkoutSessionId));
        }
        return null;
    }
}
