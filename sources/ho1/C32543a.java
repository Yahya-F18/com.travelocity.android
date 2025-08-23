package ho1;

import kotlin.Metadata;
import ni.SelectPaymentMethodMutation;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import uz2.AbstractC76863d;

/* compiled from: PaymentUpdateFopDataMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lho1/a;", "Lr72/b;", "Lni/c$c;", "Lni/c$e;", "<init>", "()V", "remote", "b", "(Lni/c$c;)Lni/c$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ho1.a */
/* loaded from: classes18.dex */
public final class C32543a implements InterfaceC63813b<SelectPaymentMethodMutation.Data, SelectPaymentMethodMutation.SelectPaymentMethod> {
    @Override // r72.InterfaceC63813b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SelectPaymentMethodMutation.SelectPaymentMethod mo28671a(SelectPaymentMethodMutation.Data remote) {
        if (remote != null) {
            return remote.getSelectPaymentMethod();
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod> m96377c(@NotNull AbstractC76863d<SelectPaymentMethodMutation.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
