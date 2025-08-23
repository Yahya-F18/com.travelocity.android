package dp3;

import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import java.util.Iterator;
import java.util.Set;

/* compiled from: DefaultUserAgentPublisher.java */
/* renamed from: dp3.c */
/* loaded from: classes10.dex */
public class C22890c implements InterfaceC22896i {

    /* renamed from: a */
    public final String f79256a;

    /* renamed from: b */
    public final C22891d f79257b;

    public C22890c(Set<AbstractC22893f> set, C22891d c22891d) {
        this.f79256a = m67054c(set);
        this.f79257b = c22891d;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC22896i m67052a(InterfaceC32503d interfaceC32503d) {
        return new C22890c(interfaceC32503d.m96233c(AbstractC22893f.class), C22891d.m67055a());
    }

    /* renamed from: b */
    public static C32502c<InterfaceC22896i> m67053b() {
        return C32502c.m96209e(InterfaceC22896i.class).m96224b(C32516q.m96280o(AbstractC22893f.class)).m96228f(new InterfaceC32506g() { // from class: dp3.b
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return C22890c.m67052a(interfaceC32503d);
            }
        }).m96226d();
    }

    /* renamed from: c */
    public static String m67054c(Set<AbstractC22893f> set) {
        StringBuilder sb4 = new StringBuilder();
        Iterator<AbstractC22893f> it = set.iterator();
        while (it.hasNext()) {
            AbstractC22893f next = it.next();
            sb4.append(next.mo67050b());
            sb4.append('/');
            sb4.append(next.mo67051c());
            if (it.hasNext()) {
                sb4.append(' ');
            }
        }
        return sb4.toString();
    }

    @Override // dp3.InterfaceC22896i
    public String getUserAgent() {
        if (this.f79257b.m67056b().isEmpty()) {
            return this.f79256a;
        }
        return this.f79256a + ' ' + m67054c(this.f79257b.m67056b());
    }
}
