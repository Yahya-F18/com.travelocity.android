package dj0;

import bj0.InterfaceC6620b;
import fs3.InterfaceC27986a;
import fs3.InterfaceC27987b;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import yi0.InterfaceC85491a;

/* compiled from: ContextualScopeManager.java */
/* renamed from: dj0.a */
/* loaded from: classes17.dex */
public class C22113a implements InterfaceC27986a {

    /* renamed from: e */
    public static final ThreadLocal<InterfaceC22114b> f76381e = new ThreadLocal<>();

    /* renamed from: a */
    public final Deque<InterfaceC22115c> f76382a = new LinkedList();

    /* renamed from: b */
    public final List<InterfaceC85491a> f76383b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final int f76384c;

    /* renamed from: d */
    public final InterfaceC6620b f76385d;

    public C22113a(int i14, InterfaceC6620b interfaceC6620b) {
        this.f76384c = i14;
        this.f76385d = interfaceC6620b;
    }

    @Override // fs3.InterfaceC27986a
    /* renamed from: a */
    public InterfaceC27987b mo64777a() {
        synchronized (this.f76382a) {
            try {
                for (InterfaceC22115c interfaceC22115c : this.f76382a) {
                    if (interfaceC22115c.m64780b()) {
                        return interfaceC22115c.mo64777a();
                    }
                }
                InterfaceC22114b interfaceC22114b = f76381e.get();
                if (interfaceC22114b == null) {
                    return null;
                }
                return interfaceC22114b.m64779S0();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public void m64778c(InterfaceC85491a interfaceC85491a) {
        this.f76383b.add(interfaceC85491a);
    }
}
