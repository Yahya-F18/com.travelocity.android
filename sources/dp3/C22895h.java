package dp3;

import android.content.Context;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;

/* compiled from: LibraryVersionComponent.java */
/* renamed from: dp3.h */
/* loaded from: classes10.dex */
public class C22895h {

    /* compiled from: LibraryVersionComponent.java */
    /* renamed from: dp3.h$a */
    public interface a<T> {
        /* renamed from: a */
        String mo53313a(T t14);
    }

    /* renamed from: b */
    public static C32502c<?> m67060b(String str, String str2) {
        return C32502c.m96211l(AbstractC22893f.m67058a(str, str2), AbstractC22893f.class);
    }

    /* renamed from: c */
    public static C32502c<?> m67061c(final String str, final a<Context> aVar) {
        return C32502c.m96212m(AbstractC22893f.class).m96224b(C32516q.m96277l(Context.class)).m96228f(new InterfaceC32506g() { // from class: dp3.g
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return AbstractC22893f.m67058a(str, aVar.mo53313a((Context) interfaceC32503d.mo96197a(Context.class)));
            }
        }).m96226d();
    }
}
