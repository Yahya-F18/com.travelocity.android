package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import cn3.C8419a;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import dp3.C22895h;
import en3.InterfaceC25292a;
import ep3.C25413o;
import gn3.InterfaceC30412b;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import ho3.InterfaceC32558g;
import hp3.InterfaceC32710a;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

@Keep
/* loaded from: classes10.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* renamed from: a */
    public static /* synthetic */ C25413o m53726a(C32499a0 c32499a0, InterfaceC32503d interfaceC32503d) {
        return new C25413o((Context) interfaceC32503d.mo96197a(Context.class), (ScheduledExecutorService) interfaceC32503d.mo96203h(c32499a0), (FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class), (InterfaceC32558g) interfaceC32503d.mo96197a(InterfaceC32558g.class), ((C8419a) interfaceC32503d.mo96197a(C8419a.class)).m34349b("frc"), interfaceC32503d.mo96200e(InterfaceC25292a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C32502c<?>> getComponents() {
        final C32499a0 c32499a0M96195a = C32499a0.m96195a(InterfaceC30412b.class, ScheduledExecutorService.class);
        return Arrays.asList(C32502c.m96210f(C25413o.class, InterfaceC32710a.class).m96230h(LIBRARY_NAME).m96224b(C32516q.m96277l(Context.class)).m96224b(C32516q.m96276k(c32499a0M96195a)).m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96277l(InterfaceC32558g.class)).m96224b(C32516q.m96277l(C8419a.class)).m96224b(C32516q.m96275j(InterfaceC25292a.class)).m96228f(new InterfaceC32506g() { // from class: ep3.p
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return RemoteConfigRegistrar.m53726a(c32499a0M96195a, interfaceC32503d);
            }
        }).m96227e().m96226d(), C22895h.m67060b(LIBRARY_NAME, "22.1.0"));
    }
}
