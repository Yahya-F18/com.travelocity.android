package mp3;

import com.google.firebase.components.ComponentRegistrar;
import hn3.C32502c;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import hn3.InterfaceC32508i;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ComponentMonitor.java */
/* renamed from: mp3.b */
/* loaded from: classes10.dex */
public class C52913b implements InterfaceC32508i {
    /* renamed from: b */
    public static /* synthetic */ Object m166397b(String str, C32502c c32502c, InterfaceC32503d interfaceC32503d) {
        try {
            C52914c.m166399b(str);
            return c32502c.m96215h().mo34350a(interfaceC32503d);
        } finally {
            C52914c.m166398a();
        }
    }

    @Override // hn3.InterfaceC32508i
    /* renamed from: a */
    public List<C32502c<?>> mo96241a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C32502c<?> c32502cM96222r : componentRegistrar.getComponents()) {
            final String strM96216i = c32502cM96222r.m96216i();
            if (strM96216i != null) {
                c32502cM96222r = c32502cM96222r.m96222r(new InterfaceC32506g() { // from class: mp3.a
                    @Override // hn3.InterfaceC32506g
                    /* renamed from: a */
                    public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                        return C52913b.m166397b(strM96216i, c32502cM96222r, interfaceC32503d);
                    }
                });
            }
            arrayList.add(c32502cM96222r);
        }
        return arrayList;
    }
}
