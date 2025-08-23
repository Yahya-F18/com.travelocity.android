package com.expedia.packages.common;

import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C4105k;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlowWithLifecycle.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"T", "Law3/i;", CancelUrlParams.flow, "Landroidx/lifecycle/q;", "lifecycle", "Landroidx/lifecycle/q$b;", "minActiveState", "rememberFlowWithLifecycle", "(Law3/i;Landroidx/lifecycle/q;Landroidx/lifecycle/q$b;Landroidx/compose/runtime/a;II)Law3/i;", "Law3/s0;", "stateFlow", "Ln0/d3;", "rememberStateWithLifecycle", "(Law3/s0;Landroidx/lifecycle/q;Landroidx/lifecycle/q$b;Landroidx/compose/runtime/a;II)Ln0/d3;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlowWithLifecycleKt {
    @NotNull
    public static final <T> InterfaceC5604i<T> rememberFlowWithLifecycle(@NotNull InterfaceC5604i<? extends T> flow, AbstractC4126q abstractC4126q, AbstractC4126q.b bVar, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        interfaceC3048a.mo12271u(1923177649);
        if ((i15 & 2) != 0) {
            abstractC4126q = ((InterfaceC4149x) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        }
        if ((i15 & 4) != 0) {
            bVar = AbstractC4126q.b.STARTED;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1923177649, i14, -1, "com.expedia.packages.common.rememberFlowWithLifecycle (FlowWithLifecycle.kt:18)");
        }
        interfaceC3048a.mo12271u(581751654);
        boolean zMo12268t = interfaceC3048a.mo12268t(flow) | interfaceC3048a.mo12268t(abstractC4126q);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C4105k.m18711a(flow, abstractC4126q, bVar);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC5604i<T> interfaceC5604i = (InterfaceC5604i) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC5604i;
    }

    @NotNull
    public static final <T> InterfaceC53426d3<T> rememberStateWithLifecycle(@NotNull InterfaceC5625s0<? extends T> stateFlow, AbstractC4126q abstractC4126q, AbstractC4126q.b bVar, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(stateFlow, "stateFlow");
        interfaceC3048a.mo12271u(1090516648);
        if ((i15 & 2) != 0) {
            abstractC4126q = ((InterfaceC4149x) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        }
        AbstractC4126q abstractC4126q2 = abstractC4126q;
        if ((i15 & 4) != 0) {
            bVar = AbstractC4126q.b.STARTED;
        }
        AbstractC4126q.b bVar2 = bVar;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1090516648, i14, -1, "com.expedia.packages.common.rememberStateWithLifecycle (FlowWithLifecycle.kt:48)");
        }
        interfaceC3048a.mo12271u(55636368);
        boolean zMo12268t = interfaceC3048a.mo12268t(stateFlow);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = stateFlow.getValue();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Object obj = objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(55642571);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(abstractC4126q2) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(bVar2)) || (i14 & 384) == 256) | interfaceC3048a.mo12203Q(stateFlow);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new FlowWithLifecycleKt$rememberStateWithLifecycle$1$1(abstractC4126q2, bVar2, stateFlow, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        InterfaceC53426d3<T> interfaceC53426d3M167626m = C53493s2.m167626m(obj, stateFlow, abstractC4126q2, bVar2, (Function2) objMo12199O2, interfaceC3048a, (i14 << 3) & 8176);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167626m;
    }
}
