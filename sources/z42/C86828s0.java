package z42;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l62.C43148z;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPlacard;
import p452nq.FlightsSplitTicketBannerLoadedQuery;
import uz2.AbstractC76863d;
import y42.C84832c;

/* compiled from: FlightsSplitTicketBannerLoaded.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lnq/c$b;", "state", "Lkotlin/Function0;", "", "errorCallback", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z42.s0 */
/* loaded from: classes19.dex */
public final class C86828s0 {
    /* renamed from: b */
    public static final void m272561b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<FlightsSplitTicketBannerLoadedQuery.Data>> state, @NotNull final Function0<Unit> errorCallback, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2067336128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(errorCallback) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2067336128, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsSplitTicketBannerLoaded (FlightsSplitTicketBannerLoaded.kt:23)");
            }
            AbstractC76863d<FlightsSplitTicketBannerLoadedQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Error) {
                errorCallback.invoke();
            } else if (value instanceof AbstractC76863d.Success) {
                FlightsSplitTicketBannerLoadedQuery.Data dataMo240752a = state.getValue().mo240752a();
                FlightsPlacard flightsPlacardM136046i = dataMo240752a != null ? C43148z.m136046i(dataMo240752a) : null;
                if (flightsPlacardM136046i != null) {
                    C84832c.m266978g(flightsPlacardM136046i, C3519q2.m15206a(Modifier.INSTANCE, "SplitTicketsMessagingCard"), interfaceC3048aMo12172C, 48, 0);
                }
            } else if (!(value instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86828s0.m272562c(state, errorCallback, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m272562c(InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272561b(interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
