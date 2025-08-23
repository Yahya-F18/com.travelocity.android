package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import dp3.C22895h;
import eo3.C25364h;
import eo3.InterfaceC25365i;
import gn3.InterfaceC30411a;
import gn3.InterfaceC30412b;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import ho3.InterfaceC32558g;
import in3.C35060y;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

@Keep
/* loaded from: classes10.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* renamed from: a */
    public static /* synthetic */ InterfaceC32558g m53315a(InterfaceC32503d interfaceC32503d) {
        return new C19323a((FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class), interfaceC32503d.mo96200e(InterfaceC25365i.class), (ExecutorService) interfaceC32503d.mo96203h(C32499a0.m96195a(InterfaceC30411a.class, ExecutorService.class)), C35060y.m104728b((Executor) interfaceC32503d.mo96203h(C32499a0.m96195a(InterfaceC30412b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C32502c<?>> getComponents() {
        return Arrays.asList(C32502c.m96209e(InterfaceC32558g.class).m96230h(LIBRARY_NAME).m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96275j(InterfaceC25365i.class)).m96224b(C32516q.m96276k(C32499a0.m96195a(InterfaceC30411a.class, ExecutorService.class))).m96224b(C32516q.m96276k(C32499a0.m96195a(InterfaceC30412b.class, Executor.class))).m96228f(new InterfaceC32506g() { // from class: ho3.h
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseInstallationsRegistrar.m53315a(interfaceC32503d);
            }
        }).m96226d(), C25364h.m75243a(), C22895h.m67060b(LIBRARY_NAME, "18.0.0"));
    }
}
