package p72;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.Navigation;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterVirtualAgentQuery;
import uz2.AbstractC76863d;

/* compiled from: HelpCenterTripVirtualAgent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aU\u0010\r\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/m$b;", "state", "Lkotlin/Function1;", "", "", "onNavigate", Navigation.CAR_SEARCH_PARAMS, "Lkotlin/Function0;", "Ln0/i1;", "", "isVAEnabled", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p72.e */
/* loaded from: classes19.dex */
public final class C59681e {
    /* renamed from: b */
    public static final void m186608b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<HelpCenterVirtualAgentQuery.Data>> state, @NotNull final Function1<? super String, Unit> onNavigate, final String str, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        HelpCenterVirtualAgentQuery.HelpCenterPersonalization helpCenterPersonalization;
        HelpCenterVirtualAgentQuery.VirtualAgent virtualAgent;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2023466881);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavigate) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2023466881, i15, -1, "com.eg.shareduicomponents.helpcenter.virtualagent.HelpCenterTripVirtualAgent (HelpCenterTripVirtualAgent.kt:16)");
            }
            if (state.getValue() instanceof AbstractC76863d.Success) {
                isVAEnabled.invoke().setValue(Boolean.TRUE);
                HelpCenterVirtualAgentQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a != null && (helpCenterPersonalization = dataMo240752a.getHelpCenterPersonalization()) != null && (virtualAgent = helpCenterPersonalization.getVirtualAgent()) != null) {
                    onNavigate.invoke(virtualAgent.getNativeWebVirtualAgent().getVaWebUrl() + "?intentMessage=" + str);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: p72.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59681e.m186609c(state, onNavigate, str, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m186609c(InterfaceC53426d3 interfaceC53426d3, Function1 function1, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m186608b(interfaceC53426d3, function1, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
