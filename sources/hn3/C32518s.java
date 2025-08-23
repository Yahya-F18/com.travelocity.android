package hn3;

import do3.C22837a;
import do3.InterfaceC22838b;
import do3.InterfaceC22839c;
import do3.InterfaceC22840d;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: EventBus.java */
/* renamed from: hn3.s */
/* loaded from: classes10.dex */
public class C32518s implements InterfaceC22840d, InterfaceC22839c {

    /* renamed from: a */
    public final Map<Class<?>, ConcurrentHashMap<InterfaceC22838b<Object>, Executor>> f122241a = new HashMap();

    /* renamed from: b */
    public Queue<C22837a<?>> f122242b = new ArrayDeque();

    /* renamed from: c */
    public final Executor f122243c;

    public C32518s(Executor executor) {
        this.f122243c = executor;
    }

    @Override // do3.InterfaceC22840d
    /* renamed from: a */
    public synchronized <T> void mo66904a(Class<T> cls, Executor executor, InterfaceC22838b<? super T> interfaceC22838b) {
        try {
            C32525z.m96301b(cls);
            C32525z.m96301b(interfaceC22838b);
            C32525z.m96301b(executor);
            if (!this.f122241a.containsKey(cls)) {
                this.f122241a.put(cls, new ConcurrentHashMap<>());
            }
            this.f122241a.get(cls).put(interfaceC22838b, executor);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // do3.InterfaceC22840d
    /* renamed from: b */
    public <T> void mo66905b(Class<T> cls, InterfaceC22838b<? super T> interfaceC22838b) {
        mo66904a(cls, this.f122243c, interfaceC22838b);
    }

    /* renamed from: d */
    public void m96287d() {
        Queue<C22837a<?>> queue;
        synchronized (this) {
            try {
                queue = this.f122242b;
                if (queue != null) {
                    this.f122242b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (queue != null) {
            Iterator<C22837a<?>> it = queue.iterator();
            while (it.hasNext()) {
                m96289f(it.next());
            }
        }
    }

    /* renamed from: e */
    public final synchronized Set<Map.Entry<InterfaceC22838b<Object>, Executor>> m96288e(C22837a<?> c22837a) {
        ConcurrentHashMap<InterfaceC22838b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.f122241a.get(c22837a.m66903b());
        } catch (Throwable th4) {
            throw th4;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    /* renamed from: f */
    public void m96289f(final C22837a<?> c22837a) {
        C32525z.m96301b(c22837a);
        synchronized (this) {
            try {
                Queue<C22837a<?>> queue = this.f122242b;
                if (queue != null) {
                    queue.add(c22837a);
                    return;
                }
                for (final Map.Entry<InterfaceC22838b<Object>, Executor> entry : m96288e(c22837a)) {
                    entry.getValue().execute(new Runnable() { // from class: hn3.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC22838b) entry.getKey()).mo53435a(c22837a);
                        }
                    });
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
