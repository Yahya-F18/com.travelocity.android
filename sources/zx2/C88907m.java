package zx2;

import android.util.Log;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ix2.C35733p;
import ix2.InterfaceC35731n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UIPrimaryFloatingActionButtonFragment;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nx2.C56392a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.VacLiteQuery;
import re.VacAnalyticsFragment;
import re.VirtualAgentControlTriggerFragment;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;

/* compiled from: VacChatTrigger.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001aC\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/m1$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "g", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lre/ch0$b;", "buttonData", "", "Lre/ch0$a;", "analytics", "j", "(Lre/ch0$b;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zx2.m */
/* loaded from: classes2.dex */
public final class C88907m {

    /* compiled from: VacChatTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zx2.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VirtualAgentControlTriggerFragment.Button f367630d;

        /* renamed from: e */
        public final /* synthetic */ List<VirtualAgentControlTriggerFragment.Analytic> f367631e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f367632f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f367633g;

        public a(VirtualAgentControlTriggerFragment.Button button, List<VirtualAgentControlTriggerFragment.Analytic> list, Modifier modifier, Function0<Unit> function0) {
            this.f367630d = button;
            this.f367631e = list;
            this.f367632f = modifier;
            this.f367633g = function0;
        }

        /* renamed from: a */
        public final void m279414a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1182796922, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.launch.VacChatTrigger.<anonymous> (VacChatTrigger.kt:48)");
            }
            C88907m.m279409j(this.f367630d, this.f367631e, this.f367632f, this.f367633g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279414a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m279406g(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<VacLiteQuery.Data>> state, Modifier modifier, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        VacLiteQuery.VirtualAgentControl virtualAgentControl;
        VacLiteQuery.Trigger trigger;
        VirtualAgentControlTriggerFragment virtualAgentControlTriggerFragment;
        VacLiteQuery.VirtualAgentControl virtualAgentControl2;
        VacLiteQuery.Trigger trigger2;
        VirtualAgentControlTriggerFragment virtualAgentControlTriggerFragment2;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1583907322);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(662850610);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: zx2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C88907m.m279407h();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1583907322, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.launch.VacChatTrigger (VacChatTrigger.kt:38)");
            }
            AbstractC76863d<VacLiteQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                Log.d("ChatBotIcon", "Loading");
            } else if (value instanceof AbstractC76863d.Error) {
                Log.d("ChatBotIcon", "Error");
            } else {
                if (!(value instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                VacLiteQuery.Data dataMo240752a = state.getValue().mo240752a();
                List<VirtualAgentControlTriggerFragment.Analytic> listM199743a = null;
                VirtualAgentControlTriggerFragment.Button button = (dataMo240752a == null || (virtualAgentControl2 = dataMo240752a.getVirtualAgentControl()) == null || (trigger2 = virtualAgentControl2.getTrigger()) == null || (virtualAgentControlTriggerFragment2 = trigger2.getVirtualAgentControlTriggerFragment()) == null) ? null : virtualAgentControlTriggerFragment2.getButton();
                if (dataMo240752a != null && (virtualAgentControl = dataMo240752a.getVirtualAgentControl()) != null && (trigger = virtualAgentControl.getTrigger()) != null && (virtualAgentControlTriggerFragment = trigger.getVirtualAgentControlTriggerFragment()) != null) {
                    listM199743a = virtualAgentControlTriggerFragment.m199743a();
                }
                C53482q.m167585a(C35733p.m106914c().m167645d(new C56392a(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())))), C76975c.m241308e(1182796922, true, new a(button, listM199743a, modifier, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final Function0<Unit> function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zx2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88907m.m279408i(state, modifier2, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m279407h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m279408i(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279406g(interfaceC53426d3, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279409j(final re.VirtualAgentControlTriggerFragment.Button r26, final java.util.List<re.VirtualAgentControlTriggerFragment.Analytic> r27, androidx.compose.p019ui.Modifier r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx2.C88907m.m279409j(re.ch0$b, java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m279410k(UIPrimaryFloatingActionButtonFragment uIPrimaryFloatingActionButtonFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = uIPrimaryFloatingActionButtonFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m279411l(List list, Function0 function0, InterfaceC35731n interfaceC35731n) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VacAnalyticsFragment vacAnalyticsFragment = ((VirtualAgentControlTriggerFragment.Analytic) it.next()).getVacAnalyticsFragment();
                if (vacAnalyticsFragment.getOnVirtualAgentControlInteractionAnalyticEvent() == null) {
                    vacAnalyticsFragment = null;
                }
                if (vacAnalyticsFragment != null) {
                    arrayList.add(vacAnalyticsFragment);
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                InterfaceC35731n.a.m106908c(interfaceC35731n, (VacAnalyticsFragment) it4.next(), null, null, null, null, 30, null);
            }
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m279412m(VirtualAgentControlTriggerFragment.Button button, List list, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279409j(button, list, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m279413n() {
        return Unit.f159932a;
    }
}
