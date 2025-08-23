package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import cn3.C8419a;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import dp3.C22895h;
import en3.InterfaceC25292a;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* renamed from: a */
    public static /* synthetic */ C8419a m53285a(InterfaceC32503d interfaceC32503d) {
        return new C8419a((Context) interfaceC32503d.mo96197a(Context.class), interfaceC32503d.mo96200e(InterfaceC25292a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C32502c<?>> getComponents() {
        return Arrays.asList(C32502c.m96209e(C8419a.class).m96230h(LIBRARY_NAME).m96224b(C32516q.m96277l(Context.class)).m96224b(C32516q.m96275j(InterfaceC25292a.class)).m96228f(new InterfaceC32506g() { // from class: cn3.b
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return AbtRegistrar.m53285a(interfaceC32503d);
            }
        }).m96226d(), C22895h.m67060b(LIBRARY_NAME, "21.1.1"));
    }
}
