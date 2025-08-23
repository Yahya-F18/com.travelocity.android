package bn1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.ApplyPaymentMethodRequestInput;
import md0.RemovePaymentMethodRequestInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import ve.ApplyPaymentMethodMutation;
import ve.RemovePaymentMethodMutation;

/* compiled from: GiftCardModuleRepository.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00050\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lbn1/a;", "", "Lmd0/yl;", "applyPaymentMethodRequestInput", "Law3/i;", "Luz2/d;", "Lve/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/yl;)Law3/i;", "Lmd0/d53;", "removePaymentMethodRequestInput", "Lve/c$c;", "b", "(Lmd0/d53;)Law3/i;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bn1.a */
/* loaded from: classes18.dex */
public interface InterfaceC6751a {
    @NotNull
    /* renamed from: a */
    InterfaceC5604i<AbstractC76863d<ApplyPaymentMethodMutation.Data>> mo4440a(@NotNull ApplyPaymentMethodRequestInput applyPaymentMethodRequestInput);

    @NotNull
    /* renamed from: b */
    InterfaceC5604i<AbstractC76863d<RemovePaymentMethodMutation.Data>> mo4441b(@NotNull RemovePaymentMethodRequestInput removePaymentMethodRequestInput);
}
