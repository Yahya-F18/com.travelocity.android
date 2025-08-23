package com.google.firebase.crashlytics;

import android.content.res.Resources;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import dp3.C22895h;
import en3.InterfaceC25292a;
import gn3.InterfaceC30411a;
import gn3.InterfaceC30412b;
import gn3.InterfaceC30413c;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import ho3.InterfaceC32558g;
import hp3.InterfaceC32710a;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import jn3.C37337h;
import kn3.C40948g;
import kn3.InterfaceC40942a;
import kp3.C41542a;
import kp3.InterfaceC41543b;
import on3.C57977f;

/* loaded from: classes10.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: a */
    public final C32499a0<ExecutorService> f63834a = C32499a0.m96195a(InterfaceC30411a.class, ExecutorService.class);

    /* renamed from: b */
    public final C32499a0<ExecutorService> f63835b = C32499a0.m96195a(InterfaceC30412b.class, ExecutorService.class);

    /* renamed from: c */
    public final C32499a0<ExecutorService> f63836c = C32499a0.m96195a(InterfaceC30413c.class, ExecutorService.class);

    static {
        C41542a.m130903a(InterfaceC41543b.a.CRASHLYTICS);
    }

    /* renamed from: b */
    public final C37337h m53309b(InterfaceC32503d interfaceC32503d) throws Resources.NotFoundException {
        C57977f.m181332f(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C37337h c37337hM111591c = C37337h.m111591c((FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class), (InterfaceC32558g) interfaceC32503d.mo96197a(InterfaceC32558g.class), interfaceC32503d.mo96204i(InterfaceC40942a.class), interfaceC32503d.mo96204i(InterfaceC25292a.class), interfaceC32503d.mo96204i(InterfaceC32710a.class), (ExecutorService) interfaceC32503d.mo96203h(this.f63834a), (ExecutorService) interfaceC32503d.mo96203h(this.f63835b), (ExecutorService) interfaceC32503d.mo96203h(this.f63836c));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            C40948g.m122788f().m122790b("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return c37337hM111591c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C32502c<?>> getComponents() {
        return Arrays.asList(C32502c.m96209e(C37337h.class).m96230h("fire-cls").m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96277l(InterfaceC32558g.class)).m96224b(C32516q.m96276k(this.f63834a)).m96224b(C32516q.m96276k(this.f63835b)).m96224b(C32516q.m96276k(this.f63836c)).m96224b(C32516q.m96271a(InterfaceC40942a.class)).m96224b(C32516q.m96271a(InterfaceC25292a.class)).m96224b(C32516q.m96271a(InterfaceC32710a.class)).m96228f(new InterfaceC32506g() { // from class: jn3.f
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return this.f143370a.m53309b(interfaceC32503d);
            }
        }).m96227e().m96226d(), C22895h.m67060b("fire-cls", "19.4.0"));
    }
}
