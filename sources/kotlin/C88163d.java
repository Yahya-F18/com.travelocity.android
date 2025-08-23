package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.AbstractC88164e;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s10.ProductSelectorQuery;
import uz2.AbstractC76863d;

/* compiled from: ProductSelectorQueryInternal.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ls10/a$b;", "state", "Lkotlin/Function1;", "Lzp2/e;", "", "content", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zp2.d */
/* loaded from: classes2.dex */
public final class C88163d {
    /* renamed from: b */
    public static final void m277433b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ProductSelectorQuery.Data>> state, @NotNull final Function3<? super AbstractC88164e, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-883532566);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-883532566, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lob.ProductSelectorQueryInternal (ProductSelectorQueryInternal.kt:28)");
            }
            AbstractC76863d<ProductSelectorQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-722842130);
                content.invoke(new AbstractC88164e.Success(((ProductSelectorQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSearchForm().getProductSelector()), interfaceC3048aMo12172C, Integer.valueOf(i15 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-722838650);
                content.invoke(AbstractC88164e.b.f364776c, interfaceC3048aMo12172C, Integer.valueOf((i15 & 112) | 6));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-722844003);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-722836476);
                content.invoke(AbstractC88164e.a.f364775c, interfaceC3048aMo12172C, Integer.valueOf((i15 & 112) | 6));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zp2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88163d.m277434c(state, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m277434c(InterfaceC53426d3 interfaceC53426d3, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277433b(interfaceC53426d3, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
