package com.expedia.communications.activity;

import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EnumC68193r;

/* compiled from: CommunicationCenterMessageDetailsActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.communications.activity.ComposableSingletons$CommunicationCenterMessageDetailsActivityKt$lambda-1$1 */
/* loaded from: classes5.dex */
public final class C14095x5c9a924d implements Function3<C2749h3, InterfaceC3048a, Integer, Unit> {
    public static final C14095x5c9a924d INSTANCE = new C14095x5c9a924d();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(c2749h3, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(C2749h3 snackbarHostState, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        if ((i14 & 6) == 0) {
            i14 |= interfaceC3048a.mo12268t(snackbarHostState) ? 4 : 2;
        }
        if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1793909865, i14, -1, "com.expedia.communications.activity.ComposableSingletons$CommunicationCenterMessageDetailsActivityKt.lambda-1.<anonymous> (CommunicationCenterMessageDetailsActivity.kt:118)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(1677581630);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.communications.activity.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C14095x5c9a924d.invoke$lambda$1$lambda$0((InterfaceC77038w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C18467w0.m46480b(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), snackbarHostState, EnumC68193r.f272843e, interfaceC3048a, ((i14 << 3) & 112) | 384, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
