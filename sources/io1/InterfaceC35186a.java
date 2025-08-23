package io1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.SelectPaymentMethodRequestInput;
import md0.UpdatePaymentMethodMutationRequestInput;
import ni.SelectPaymentMethodMutation;
import ni.UpdatePaymentMethodMutation;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: PaymentRepository.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lio1/a;", "", "Lmd0/i93;", "input", "Law3/i;", "Luz2/d;", "Lni/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/i93;)Law3/i;", "Lmd0/cz4;", "Lni/d$b;", "b", "(Lmd0/cz4;)Law3/i;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: io1.a */
/* loaded from: classes18.dex */
public interface InterfaceC35186a {
    @NotNull
    /* renamed from: a */
    InterfaceC5604i<AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>> mo91014a(@NotNull SelectPaymentMethodRequestInput input);

    @NotNull
    /* renamed from: b */
    InterfaceC5604i<AbstractC76863d<UpdatePaymentMethodMutation.Data>> mo91015b(@NotNull UpdatePaymentMethodMutationRequestInput input);
}
