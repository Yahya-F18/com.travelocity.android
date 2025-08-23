package tr3;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import or3.InterfaceC58285a;
import or3.InterfaceC58289e;
import rr3.C65913b;
import wr3.InterfaceC80814b;

/* compiled from: RetainedLifecycleImpl.java */
/* renamed from: tr3.f */
/* loaded from: classes11.dex */
public final class C74086f implements InterfaceC58285a, InterfaceC58289e {

    /* renamed from: a */
    public final Set<InterfaceC80814b> f299374a = new HashSet();

    /* renamed from: b */
    public boolean f299375b = false;

    /* renamed from: a */
    public void m233599a() {
        C65913b.m206906a();
        this.f299375b = true;
        Iterator<InterfaceC80814b> it = this.f299374a.iterator();
        while (it.hasNext()) {
            it.next().m255720a();
        }
    }
}
