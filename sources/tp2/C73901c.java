package tp2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import f10.LodgingFocusedSearchEntryQuery;
import java.util.Iterator;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchFormButtonFragment;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import wo2.C80117i;

/* compiled from: LodgingFocusedSearchEntryInternal.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aT\u0010\r\u001a\u00020\u000b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042'\u0010\f\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lf10/a$b;", "state", "", "isLodgingSearchEntryFallbackSupported", "Lkotlin/Function2;", "Ll10/c0;", "Lkotlin/ParameterName;", "name", "isFallback", "", "onDataReceived", "b", "(Ln0/d3;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tp2.c */
/* loaded from: classes2.dex */
public final class C73901c {
    /* renamed from: b */
    public static final void m233084b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<LodgingFocusedSearchEntryQuery.Data>> state, final boolean z14, @NotNull final Function2<? super EGDSSearchFormButtonFragment, ? super Boolean, Unit> onDataReceived, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object next;
        LodgingFocusedSearchEntryQuery.FocusedSearchEntry focusedSearchEntry;
        EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDataReceived, "onDataReceived");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1363684353);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDataReceived) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1363684353, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.lodgingFocusedSearchEntry.LodgingFocusedSearchEntryQueryInternal (LodgingFocusedSearchEntryInternal.kt:17)");
            }
            EGDSSearchFormButtonFragment eGDSSearchFormButtonFragmentM253081a = C80117i.f330974a.m253081a(z14);
            AbstractC76863d<LodgingFocusedSearchEntryQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                Iterator<T> it = ((LodgingFocusedSearchEntryQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSearchForm().getProductSelector().m77915a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((LodgingFocusedSearchEntryQuery.Product) next).getType() == s73.f199654l) {
                            break;
                        }
                    }
                }
                LodgingFocusedSearchEntryQuery.Product product = (LodgingFocusedSearchEntryQuery.Product) next;
                if (product == null || (focusedSearchEntry = product.getFocusedSearchEntry()) == null || (eGDSSearchFormButtonFragment = focusedSearchEntry.getEGDSSearchFormButtonFragment()) == null) {
                    onDataReceived.invoke(eGDSSearchFormButtonFragmentM253081a, Boolean.TRUE);
                } else {
                    onDataReceived.invoke(eGDSSearchFormButtonFragment, Boolean.FALSE);
                }
            } else if (!(value instanceof AbstractC76863d.Loading)) {
                if (!(value instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                onDataReceived.invoke(eGDSSearchFormButtonFragmentM253081a, Boolean.TRUE);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73901c.m233085c(state, z14, onDataReceived, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m233085c(InterfaceC53426d3 interfaceC53426d3, boolean z14, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233084b(interfaceC53426d3, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
