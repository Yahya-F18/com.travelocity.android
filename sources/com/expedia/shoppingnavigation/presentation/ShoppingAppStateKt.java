package com.expedia.shoppingnavigation.presentation;

import androidx.compose.material.C2749h3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingAppState.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/presentation/ShoppingAppState;", "rememberShoppingAppState", "(Landroidx/compose/runtime/a;I)Lcom/expedia/shoppingnavigation/presentation/ShoppingAppState;", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ShoppingAppStateKt {
    @NotNull
    public static final ShoppingAppState rememberShoppingAppState(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1546290052);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1546290052, i14, -1, "com.expedia.shoppingnavigation.presentation.rememberShoppingAppState (ShoppingAppState.kt:43)");
        }
        interfaceC3048a.mo12271u(1668063502);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C2749h3();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C2749h3 c2749h3 = (C2749h3) objMo12199O;
        interfaceC3048a.mo12262r();
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O2 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
        interfaceC3048a.mo12271u(1668066595);
        boolean zMo12268t = interfaceC3048a.mo12268t(coroutineScope);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new ShoppingAppState(c2749h3, coroutineScope, C42759h.m134762p(0), null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        ShoppingAppState shoppingAppState = (ShoppingAppState) objMo12199O3;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return shoppingAppState;
    }
}
