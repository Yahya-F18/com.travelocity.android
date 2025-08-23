package hn3;

import go3.InterfaceC30523b;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LazySet.java */
/* renamed from: hn3.u */
/* loaded from: classes10.dex */
public class C32520u<T> implements InterfaceC30523b<Set<T>> {

    /* renamed from: b */
    public volatile Set<T> f122248b = null;

    /* renamed from: a */
    public volatile Set<InterfaceC30523b<T>> f122247a = Collections.newSetFromMap(new ConcurrentHashMap());

    public C32520u(Collection<InterfaceC30523b<T>> collection) {
        this.f122247a.addAll(collection);
    }

    /* renamed from: b */
    public static C32520u<?> m96290b(Collection<InterfaceC30523b<?>> collection) {
        return new C32520u<>((Set) collection);
    }

    /* renamed from: a */
    public synchronized void m96291a(InterfaceC30523b<T> interfaceC30523b) {
        try {
            if (this.f122248b == null) {
                this.f122247a.add(interfaceC30523b);
            } else {
                this.f122248b.add(interfaceC30523b.get());
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // go3.InterfaceC30523b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f122248b == null) {
            synchronized (this) {
                try {
                    if (this.f122248b == null) {
                        this.f122248b = Collections.newSetFromMap(new ConcurrentHashMap());
                        m96293d();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f122248b);
    }

    /* renamed from: d */
    public final synchronized void m96293d() {
        try {
            Iterator<InterfaceC30523b<T>> it = this.f122247a.iterator();
            while (it.hasNext()) {
                this.f122248b.add(it.next().get());
            }
            this.f122247a = null;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
