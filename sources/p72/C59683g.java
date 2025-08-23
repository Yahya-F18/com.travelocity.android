package p72;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l72.AbstractC43223l;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterVirtualAgentQuery;
import q72.C62087d;
import uz2.AbstractC76863d;

/* compiled from: HelpCenterVirtualAgent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aI\u0010\f\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/m$b;", "state", "Lkotlin/Function1;", "", "", "onNavigate", "Ll72/l;", "initialChatInput", "", "addButton", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Ll72/l;ZLandroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p72.g */
/* loaded from: classes19.dex */
public final class C59683g {
    /* renamed from: b */
    public static final void m186611b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<HelpCenterVirtualAgentQuery.Data>> state, @NotNull final Function1<? super String, Unit> onNavigate, final AbstractC43223l abstractC43223l, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        HelpCenterVirtualAgentQuery.HelpCenterPersonalization helpCenterPersonalization;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(264157526);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavigate) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC43223l) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(264157526, i15, -1, "com.eg.shareduicomponents.helpcenter.virtualagent.HelpCenterVirtualAgent (HelpCenterVirtualAgent.kt:26)");
            }
            if (state.getValue() instanceof AbstractC76863d.Success) {
                HelpCenterVirtualAgentQuery.Data dataMo240752a = state.getValue().mo240752a();
                HelpCenterVirtualAgentQuery.VirtualAgent virtualAgent = (dataMo240752a == null || (helpCenterPersonalization = dataMo240752a.getHelpCenterPersonalization()) == null) ? null : helpCenterPersonalization.getVirtualAgent();
                if (virtualAgent != null) {
                    if (abstractC43223l instanceof AbstractC43223l.QuickLinkId) {
                        onNavigate.invoke(virtualAgent.getNativeWebVirtualAgent().getVaWebUrl() + "?id=" + ((AbstractC43223l.QuickLinkId) abstractC43223l).getId());
                    } else if (abstractC43223l instanceof AbstractC43223l.IntentMessages) {
                        onNavigate.invoke(virtualAgent.getNativeWebVirtualAgent().getVaWebUrl() + "?intent=" + ((AbstractC43223l.IntentMessages) abstractC43223l).getIntent());
                    } else if (abstractC43223l != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(699212324);
                    if (z14) {
                        C62087d.m193482c(virtualAgent, onNavigate, interfaceC3048aMo12172C, i15 & 112);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: p72.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59683g.m186612c(state, onNavigate, abstractC43223l, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m186612c(InterfaceC53426d3 interfaceC53426d3, Function1 function1, AbstractC43223l abstractC43223l, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m186611b(interfaceC53426d3, function1, abstractC43223l, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
