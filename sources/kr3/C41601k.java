package kr3;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import lr3.InterfaceC45131a;

/* compiled from: ButtonUserActivityImpl.java */
/* renamed from: kr3.k */
/* loaded from: classes11.dex */
public class C41601k implements InterfaceC45131a {

    /* renamed from: c */
    public static InterfaceC45131a f165371c;

    /* renamed from: a */
    public InterfaceC41599i f165372a;

    /* renamed from: b */
    public List<a> f165373b = new CopyOnWriteArrayList();

    /* compiled from: ButtonUserActivityImpl.java */
    /* renamed from: kr3.k$a */
    public static class a {

        /* renamed from: a */
        public final String f165374a;

        /* renamed from: b */
        public final List<InterfaceC41598h> f165375b;
    }

    /* renamed from: b */
    public static InterfaceC45131a m131133b() {
        if (f165371c == null) {
            f165371c = new C41601k();
        }
        return f165371c;
    }

    /* renamed from: a */
    public void m131134a(InterfaceC41599i interfaceC41599i) {
        this.f165372a = interfaceC41599i;
        for (a aVar : this.f165373b) {
            interfaceC41599i.mo131125g(aVar.f165374a, aVar.f165375b);
        }
        this.f165373b.clear();
    }
}
