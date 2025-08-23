package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import dp3.C22895h;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import java.util.Arrays;
import java.util.List;
import mk3.InterfaceC52417j;
import nk3.C55380a;
import pk3.C60517u;
import xn3.InterfaceC83539a;
import xn3.InterfaceC83540b;

@Keep
/* loaded from: classes10.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* renamed from: a */
    public static /* synthetic */ InterfaceC52417j m53310a(InterfaceC32503d interfaceC32503d) {
        C60517u.m189062f((Context) interfaceC32503d.mo96197a(Context.class));
        return C60517u.m189060c().m189066h(C55380a.f219262g);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC52417j m53311b(InterfaceC32503d interfaceC32503d) {
        C60517u.m189062f((Context) interfaceC32503d.mo96197a(Context.class));
        return C60517u.m189060c().m189066h(C55380a.f219263h);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC52417j m53312c(InterfaceC32503d interfaceC32503d) {
        C60517u.m189062f((Context) interfaceC32503d.mo96197a(Context.class));
        return C60517u.m189060c().m189066h(C55380a.f219263h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<C32502c<?>> getComponents() {
        return Arrays.asList(C32502c.m96209e(InterfaceC52417j.class).m96230h(LIBRARY_NAME).m96224b(C32516q.m96277l(Context.class)).m96228f(new InterfaceC32506g() { // from class: xn3.c
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return TransportRegistrar.m53312c(interfaceC32503d);
            }
        }).m96226d(), C32502c.m96207c(C32499a0.m96195a(InterfaceC83539a.class, InterfaceC52417j.class)).m96224b(C32516q.m96277l(Context.class)).m96228f(new InterfaceC32506g() { // from class: xn3.d
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return TransportRegistrar.m53311b(interfaceC32503d);
            }
        }).m96226d(), C32502c.m96207c(C32499a0.m96195a(InterfaceC83540b.class, InterfaceC52417j.class)).m96224b(C32516q.m96277l(Context.class)).m96228f(new InterfaceC32506g() { // from class: xn3.e
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return TransportRegistrar.m53310a(interfaceC32503d);
            }
        }).m96226d(), C22895h.m67060b(LIBRARY_NAME, "19.0.0"));
    }
}
