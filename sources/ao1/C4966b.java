package ao1;

import a51.OnekeyCreditCardNoFeesPresented;
import b51.AdditionalContext;
import b51.Checkout;
import b51.Experience;
import b51.OnekeyCreditCardNoFeesSelected;
import b51.UserInterface;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import jm1.C37236i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import z41.OnekeyCreditCardNoFeesDisclosureSelected;

/* compiled from: OKCCModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lao1/a;", "eventName", "", "checkoutSessionId", "componentName", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lao1/a;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ao1.b */
/* loaded from: classes18.dex */
public final class C4966b {

    /* compiled from: OKCCModuleTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27094a;

        static {
            int[] iArr = new int[EnumC4965a.values().length];
            try {
                iArr[EnumC4965a.f27090e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4965a.f27089d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4965a.f27091f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27094a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Event m23619a(@NotNull EnumC4965a eventName, @NotNull String checkoutSessionId, @NotNull String componentName, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        int i14 = a.f27094a[eventName.ordinal()];
        if (i14 == 1) {
            return new OnekeyCreditCardNoFeesSelected(new b51.Event(null, "onekey", null, null, null, null, null, null, 253, null), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new Checkout(checkoutSessionId), new AdditionalContext(new UserInterface(componentName)));
        }
        if (i14 == 2) {
            return new OnekeyCreditCardNoFeesPresented(new a51.Event(null, "onekey", null, null, null, null, null, null, 253, null), new a51.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new a51.Checkout(checkoutSessionId), new a51.AdditionalContext(new a51.UserInterface(componentName)));
        }
        if (i14 == 3) {
            return new OnekeyCreditCardNoFeesDisclosureSelected(new z41.Event(null, "onekey", null, null, null, null, null, null, 253, null), new z41.Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new z41.Checkout(checkoutSessionId), new z41.AdditionalContext(new z41.UserInterface(componentName)));
        }
        throw new NoWhenBranchMatchedException();
    }
}
