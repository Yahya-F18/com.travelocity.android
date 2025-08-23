package hn3;

import go3.InterfaceC30523b;

/* compiled from: Lazy.java */
/* renamed from: hn3.t */
/* loaded from: classes10.dex */
public class C32519t<T> implements InterfaceC30523b<T> {

    /* renamed from: c */
    public static final Object f122244c = new Object();

    /* renamed from: a */
    public volatile Object f122245a = f122244c;

    /* renamed from: b */
    public volatile InterfaceC30523b<T> f122246b;

    public C32519t(InterfaceC30523b<T> interfaceC30523b) {
        this.f122246b = interfaceC30523b;
    }

    @Override // go3.InterfaceC30523b
    public T get() {
        T t14;
        T t15 = (T) this.f122245a;
        Object obj = f122244c;
        if (t15 != obj) {
            return t15;
        }
        synchronized (this) {
            try {
                t14 = (T) this.f122245a;
                if (t14 == obj) {
                    t14 = this.f122246b.get();
                    this.f122245a = t14;
                    this.f122246b = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t14;
    }
}
