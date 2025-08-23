package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import do3.InterfaceC22840d;
import dp3.C22895h;
import dp3.InterfaceC22896i;
import eo3.InterfaceC25366j;
import fo3.InterfaceC27701a;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import ho3.InterfaceC32558g;
import java.util.Arrays;
import java.util.List;
import mk3.InterfaceC52417j;
import xn3.InterfaceC83540b;

@Keep
@KeepForSdk
/* loaded from: classes10.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* renamed from: a */
    public static /* synthetic */ FirebaseMessaging m53393a(C32499a0 c32499a0, InterfaceC32503d interfaceC32503d) {
        return new FirebaseMessaging((FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class), (InterfaceC27701a) interfaceC32503d.mo96197a(InterfaceC27701a.class), interfaceC32503d.mo96200e(InterfaceC22896i.class), interfaceC32503d.mo96200e(InterfaceC25366j.class), (InterfaceC32558g) interfaceC32503d.mo96197a(InterfaceC32558g.class), interfaceC32503d.mo96202g(c32499a0), (InterfaceC22840d) interfaceC32503d.mo96197a(InterfaceC22840d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C32502c<?>> getComponents() {
        final C32499a0 c32499a0M96195a = C32499a0.m96195a(InterfaceC83540b.class, InterfaceC52417j.class);
        return Arrays.asList(C32502c.m96209e(FirebaseMessaging.class).m96230h(LIBRARY_NAME).m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96273h(InterfaceC27701a.class)).m96224b(C32516q.m96275j(InterfaceC22896i.class)).m96224b(C32516q.m96275j(InterfaceC25366j.class)).m96224b(C32516q.m96277l(InterfaceC32558g.class)).m96224b(C32516q.m96274i(c32499a0M96195a)).m96224b(C32516q.m96277l(InterfaceC22840d.class)).m96228f(new InterfaceC32506g() { // from class: com.google.firebase.messaging.c0
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseMessagingRegistrar.m53393a(c32499a0M96195a, interfaceC32503d);
            }
        }).m96225c().m96226d(), C22895h.m67060b(LIBRARY_NAME, "24.1.0"));
    }
}
