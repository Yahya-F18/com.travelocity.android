package hn3;

import com.google.firebase.components.DependencyException;
import do3.InterfaceC22839c;
import go3.InterfaceC30522a;
import go3.InterfaceC30523b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: RestrictedComponentContainer.java */
/* renamed from: hn3.b0 */
/* loaded from: classes10.dex */
public final class C32501b0 implements InterfaceC32503d {

    /* renamed from: a */
    public final Set<C32499a0<?>> f122183a;

    /* renamed from: b */
    public final Set<C32499a0<?>> f122184b;

    /* renamed from: c */
    public final Set<C32499a0<?>> f122185c;

    /* renamed from: d */
    public final Set<C32499a0<?>> f122186d;

    /* renamed from: e */
    public final Set<C32499a0<?>> f122187e;

    /* renamed from: f */
    public final Set<Class<?>> f122188f;

    /* renamed from: g */
    public final InterfaceC32503d f122189g;

    /* compiled from: RestrictedComponentContainer.java */
    /* renamed from: hn3.b0$a */
    public static class a implements InterfaceC22839c {

        /* renamed from: a */
        public final Set<Class<?>> f122190a;

        /* renamed from: b */
        public final InterfaceC22839c f122191b;

        public a(Set<Class<?>> set, InterfaceC22839c interfaceC22839c) {
            this.f122190a = set;
            this.f122191b = interfaceC22839c;
        }
    }

    public C32501b0(C32502c<?> c32502c, InterfaceC32503d interfaceC32503d) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (C32516q c32516q : c32502c.m96214g()) {
            if (c32516q.m96283e()) {
                if (c32516q.m96285g()) {
                    hashSet4.add(c32516q.m96281c());
                } else {
                    hashSet.add(c32516q.m96281c());
                }
            } else if (c32516q.m96282d()) {
                hashSet3.add(c32516q.m96281c());
            } else if (c32516q.m96285g()) {
                hashSet5.add(c32516q.m96281c());
            } else {
                hashSet2.add(c32516q.m96281c());
            }
        }
        if (!c32502c.m96218k().isEmpty()) {
            hashSet.add(C32499a0.m96196b(InterfaceC22839c.class));
        }
        this.f122183a = Collections.unmodifiableSet(hashSet);
        this.f122184b = Collections.unmodifiableSet(hashSet2);
        this.f122185c = Collections.unmodifiableSet(hashSet3);
        this.f122186d = Collections.unmodifiableSet(hashSet4);
        this.f122187e = Collections.unmodifiableSet(hashSet5);
        this.f122188f = c32502c.m96218k();
        this.f122189g = interfaceC32503d;
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: a */
    public <T> T mo96197a(Class<T> cls) {
        if (!this.f122183a.contains(C32499a0.m96196b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t14 = (T) this.f122189g.mo96197a(cls);
        return !cls.equals(InterfaceC22839c.class) ? t14 : (T) new a(this.f122188f, (InterfaceC22839c) t14);
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: b */
    public <T> InterfaceC30522a<T> mo96198b(C32499a0<T> c32499a0) {
        if (this.f122185c.contains(c32499a0)) {
            return this.f122189g.mo96198b(c32499a0);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", c32499a0));
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: d */
    public <T> Set<T> mo96199d(C32499a0<T> c32499a0) {
        if (this.f122186d.contains(c32499a0)) {
            return this.f122189g.mo96199d(c32499a0);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", c32499a0));
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: e */
    public <T> InterfaceC30523b<T> mo96200e(Class<T> cls) {
        return mo96202g(C32499a0.m96196b(cls));
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: f */
    public <T> InterfaceC30523b<Set<T>> mo96201f(C32499a0<T> c32499a0) {
        if (this.f122187e.contains(c32499a0)) {
            return this.f122189g.mo96201f(c32499a0);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", c32499a0));
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: g */
    public <T> InterfaceC30523b<T> mo96202g(C32499a0<T> c32499a0) {
        if (this.f122184b.contains(c32499a0)) {
            return this.f122189g.mo96202g(c32499a0);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", c32499a0));
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: h */
    public <T> T mo96203h(C32499a0<T> c32499a0) {
        if (this.f122183a.contains(c32499a0)) {
            return (T) this.f122189g.mo96203h(c32499a0);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", c32499a0));
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: i */
    public <T> InterfaceC30522a<T> mo96204i(Class<T> cls) {
        return mo96198b(C32499a0.m96196b(cls));
    }
}
