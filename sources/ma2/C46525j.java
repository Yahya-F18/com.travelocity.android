package ma2;

import a31.InsuranceResidencySelectionFailed;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lv0.BookingConfirmationViewed;
import org.jetbrains.annotations.NotNull;
import s21.InsuranceBookingFailed;
import u21.InsuranceModuleFailed;
import w21.InsuranceModulePresented;
import x21.InsuranceOptionSelected;
import z21.Experience;
import z21.InsuranceResidencySelected;

/* compiled from: PostPurchaseAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lma2/j;", "", "<init>", "()V", "", "eventName", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.j */
/* loaded from: classes19.dex */
public final class C46525j {

    /* renamed from: a */
    @NotNull
    public static final C46525j f186611a = new C46525j();

    /* renamed from: a */
    public final Event m146541a(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        switch (eventName.hashCode()) {
            case -2129275788:
                if (eventName.equals("insurance_residency.selected")) {
                    return new InsuranceResidencySelected(new z21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Experience("page.Insurance.PostPurchase", null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            case -1036057353:
                if (eventName.equals("booking_confirmation.viewed")) {
                    return new BookingConfirmationViewed(new lv0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new lv0.Experience("page.Insurance.PostPurchase", null, null, null, null, 30, null));
                }
                return null;
            case -805818275:
                if (eventName.equals("insurance_module.presented")) {
                    return new InsuranceModulePresented(new w21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new w21.Experience("page.Insurance.PostPurchase", null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            case -598621321:
                if (eventName.equals("insurance_booking.failed")) {
                    return new InsuranceBookingFailed(new s21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new s21.Experience("page.Insurance.PostPurchase", null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            case -279664151:
                if (eventName.equals("insurance_residency_selection.failed")) {
                    return new InsuranceResidencySelectionFailed(new a31.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new a31.Experience("page.Insurance.PostPurchase", null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            case 277354639:
                if (eventName.equals("insurance_option.selected")) {
                    return new InsuranceOptionSelected(new x21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new x21.Experience("page.Insurance.PostPurchase", null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            case 1816671578:
                if (eventName.equals("insurance_module.failed")) {
                    return new InsuranceModuleFailed(new u21.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new u21.Experience("page.Insurance.PageLevelError", null, null, null, null, 30, null), null, 4, null);
                }
                return null;
            default:
                return null;
        }
    }
}
