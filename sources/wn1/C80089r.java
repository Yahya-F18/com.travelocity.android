package wn1;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.schema_v5.Event;
import ea1.AdditionalContext;
import ea1.RedirectNoticePresented;
import ea1.UserInterface;
import fa1.RedirectNoticeSelected;
import fz0.Checkout;
import fz0.ErrorListItem;
import fz0.ErrorMessagePresented;
import fz0.Experience;
import jm1.C37236i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewMessageModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lwn1/p;", "data", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "checkoutSessionId", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwn1/p;Lmd0/xx1;Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wn1.r */
/* loaded from: classes18.dex */
public final class C80089r {

    /* compiled from: NewMessageModuleTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wn1.r$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f330884a;

        static {
            int[] iArr = new int[EnumC80088q.values().length];
            try {
                iArr[EnumC80088q.f330879d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC80088q.f330880e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC80088q.f330881f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f330884a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Event m252949a(@NotNull NewMessageModuleTrackingData data, @NotNull xx1 lineOfBusiness, @NotNull String checkoutSessionId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        int i14 = a.f330884a[data.getEventName().ordinal()];
        if (i14 == 1) {
            return new ErrorMessagePresented(new fz0.Event(null, null, null, null, data.getActionLocation(), null, null, null, 239, null), new Experience("Booking Form", C37236i.m111387a(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new ErrorListItem[0], new Checkout(checkoutSessionId));
        }
        if (i14 == 2) {
            return new RedirectNoticePresented(new ea1.Event(null, null, null, null, data.getActionLocation(), data.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, null), new ea1.Experience("Error", C37236i.m111388b(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new ea1.ErrorListItem[]{new ea1.ErrorListItem(data.getErrorName(), data.getErrorDescription(), data.getErrorCode())}, new AdditionalContext(new UserInterface(data.getComponentElementName())));
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return new RedirectNoticeSelected(new fa1.Event(null, null, null, null, data.getActionLocation(), data.getActionReason(), null, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, null), new fa1.Experience("Error", C37236i.m111388b(lineOfBusiness), null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new fa1.ErrorListItem[]{new fa1.ErrorListItem(data.getErrorName(), data.getErrorDescription(), data.getErrorCode())}, new fa1.AdditionalContext(new fa1.UserInterface(null, null, data.getComponentElementName(), 3, null)));
    }
}
