package wj3;

import ak3.C1255a0;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import xj3.C83058l;

/* compiled from: SerializerCache.java */
/* renamed from: wj3.p */
/* loaded from: classes10.dex */
public final class C79588p {

    /* renamed from: a */
    public final HashMap<C1255a0, AbstractC34825n<Object>> f328433a = new HashMap<>(64);

    /* renamed from: b */
    public final AtomicReference<C83058l> f328434b = new AtomicReference<>();

    /* renamed from: a */
    public final synchronized C83058l m250889a() {
        C83058l c83058lM262252b;
        c83058lM262252b = this.f328434b.get();
        if (c83058lM262252b == null) {
            c83058lM262252b = C83058l.m262252b(this.f328433a);
            this.f328434b.set(c83058lM262252b);
        }
        return c83058lM262252b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m250890b(AbstractC34821j abstractC34821j, AbstractC34825n<Object> abstractC34825n, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        synchronized (this) {
            try {
                if (this.f328433a.put(new C1255a0(abstractC34821j, false), abstractC34825n) == null) {
                    this.f328434b.set(null);
                }
                if (abstractC34825n instanceof InterfaceC79587o) {
                    ((InterfaceC79587o) abstractC34825n).mo250888b(abstractC34812a0);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public void m250891c(Class<?> cls, AbstractC34821j abstractC34821j, AbstractC34825n<Object> abstractC34825n, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        synchronized (this) {
            try {
                AbstractC34825n<Object> abstractC34825nPut = this.f328433a.put(new C1255a0(cls, false), abstractC34825n);
                AbstractC34825n<Object> abstractC34825nPut2 = this.f328433a.put(new C1255a0(abstractC34821j, false), abstractC34825n);
                if (abstractC34825nPut == null || abstractC34825nPut2 == null) {
                    this.f328434b.set(null);
                }
                if (abstractC34825n instanceof InterfaceC79587o) {
                    ((InterfaceC79587o) abstractC34825n).mo250888b(abstractC34812a0);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public void m250892d(AbstractC34821j abstractC34821j, AbstractC34825n<Object> abstractC34825n) {
        synchronized (this) {
            try {
                if (this.f328433a.put(new C1255a0(abstractC34821j, true), abstractC34825n) == null) {
                    this.f328434b.set(null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public void m250893e(Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
        synchronized (this) {
            try {
                if (this.f328433a.put(new C1255a0(cls, true), abstractC34825n) == null) {
                    this.f328434b.set(null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public C83058l m250894f() {
        C83058l c83058l = this.f328434b.get();
        return c83058l != null ? c83058l : m250889a();
    }

    /* renamed from: g */
    public AbstractC34825n<Object> m250895g(AbstractC34821j abstractC34821j) {
        AbstractC34825n<Object> abstractC34825n;
        synchronized (this) {
            abstractC34825n = this.f328433a.get(new C1255a0(abstractC34821j, true));
        }
        return abstractC34825n;
    }

    /* renamed from: h */
    public AbstractC34825n<Object> m250896h(Class<?> cls) {
        AbstractC34825n<Object> abstractC34825n;
        synchronized (this) {
            abstractC34825n = this.f328433a.get(new C1255a0(cls, true));
        }
        return abstractC34825n;
    }

    /* renamed from: i */
    public AbstractC34825n<Object> m250897i(AbstractC34821j abstractC34821j) {
        AbstractC34825n<Object> abstractC34825n;
        synchronized (this) {
            abstractC34825n = this.f328433a.get(new C1255a0(abstractC34821j, false));
        }
        return abstractC34825n;
    }

    /* renamed from: j */
    public AbstractC34825n<Object> m250898j(Class<?> cls) {
        AbstractC34825n<Object> abstractC34825n;
        synchronized (this) {
            abstractC34825n = this.f328433a.get(new C1255a0(cls, false));
        }
        return abstractC34825n;
    }
}
