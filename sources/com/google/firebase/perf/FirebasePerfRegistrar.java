package com.google.firebase.perf;

import androidx.annotation.Keep;
import com.google.firebase.AbstractC19333m;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import dp3.C22895h;
import ep3.C25413o;
import gn3.InterfaceC30414d;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import ho3.InterfaceC32558g;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import mk3.InterfaceC52417j;
import po3.C60763b;
import po3.C60766e;
import so3.C69510a;
import to3.C73827a;

@Keep
/* loaded from: classes10.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    /* renamed from: b */
    public static /* synthetic */ C60763b m53638b(C32499a0 c32499a0, InterfaceC32503d interfaceC32503d) {
        return new C60763b((FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class), (AbstractC19333m) interfaceC32503d.mo96200e(AbstractC19333m.class).get(), (Executor) interfaceC32503d.mo96203h(c32499a0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C60766e providesFirebasePerformance(InterfaceC32503d interfaceC32503d) {
        interfaceC32503d.mo96197a(C60763b.class);
        return C69510a.m217125a().m217127b(new C73827a((FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class), (InterfaceC32558g) interfaceC32503d.mo96197a(InterfaceC32558g.class), interfaceC32503d.mo96200e(C25413o.class), interfaceC32503d.mo96200e(InterfaceC52417j.class))).m217126a().mo217128a();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C32502c<?>> getComponents() {
        final C32499a0 c32499a0M96195a = C32499a0.m96195a(InterfaceC30414d.class, Executor.class);
        return Arrays.asList(C32502c.m96209e(C60766e.class).m96230h(LIBRARY_NAME).m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96279n(C25413o.class)).m96224b(C32516q.m96277l(InterfaceC32558g.class)).m96224b(C32516q.m96279n(InterfaceC52417j.class)).m96224b(C32516q.m96277l(C60763b.class)).m96228f(new InterfaceC32506g() { // from class: po3.c
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebasePerfRegistrar.providesFirebasePerformance(interfaceC32503d);
            }
        }).m96226d(), C32502c.m96209e(C60763b.class).m96230h(EARLY_LIBRARY_NAME).m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96275j(AbstractC19333m.class)).m96224b(C32516q.m96276k(c32499a0M96195a)).m96227e().m96228f(new InterfaceC32506g() { // from class: po3.d
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebasePerfRegistrar.m53638b(c32499a0M96195a, interfaceC32503d);
            }
        }).m96226d(), C22895h.m67060b(LIBRARY_NAME, "21.0.4"));
    }
}
