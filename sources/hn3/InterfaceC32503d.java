package hn3;

import go3.InterfaceC30522a;
import go3.InterfaceC30523b;
import java.util.Set;

/* compiled from: ComponentContainer.java */
/* renamed from: hn3.d */
/* loaded from: classes10.dex */
public interface InterfaceC32503d {
    /* renamed from: a */
    default <T> T mo96197a(Class<T> cls) {
        return (T) mo96203h(C32499a0.m96196b(cls));
    }

    /* renamed from: b */
    <T> InterfaceC30522a<T> mo96198b(C32499a0<T> c32499a0);

    /* renamed from: c */
    default <T> Set<T> m96233c(Class<T> cls) {
        return mo96199d(C32499a0.m96196b(cls));
    }

    /* renamed from: d */
    default <T> Set<T> mo96199d(C32499a0<T> c32499a0) {
        return mo96201f(c32499a0).get();
    }

    /* renamed from: e */
    default <T> InterfaceC30523b<T> mo96200e(Class<T> cls) {
        return mo96202g(C32499a0.m96196b(cls));
    }

    /* renamed from: f */
    <T> InterfaceC30523b<Set<T>> mo96201f(C32499a0<T> c32499a0);

    /* renamed from: g */
    <T> InterfaceC30523b<T> mo96202g(C32499a0<T> c32499a0);

    /* renamed from: h */
    default <T> T mo96203h(C32499a0<T> c32499a0) {
        InterfaceC30523b<T> interfaceC30523bMo96202g = mo96202g(c32499a0);
        if (interfaceC30523bMo96202g == null) {
            return null;
        }
        return interfaceC30523bMo96202g.get();
    }

    /* renamed from: i */
    default <T> InterfaceC30522a<T> mo96204i(Class<T> cls) {
        return mo96198b(C32499a0.m96196b(cls));
    }
}
