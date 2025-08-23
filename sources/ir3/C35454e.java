package ir3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: EventProducer.java */
/* renamed from: ir3.e */
/* loaded from: classes11.dex */
public class C35454e {

    /* renamed from: a */
    public final Object f135469a;

    /* renamed from: b */
    public final Method f135470b;

    /* renamed from: c */
    public final int f135471c;

    /* renamed from: d */
    public boolean f135472d = true;

    public C35454e(Object obj, Method method) throws SecurityException {
        if (obj == null) {
            throw new NullPointerException("EventProducer target cannot be null.");
        }
        if (method == null) {
            throw new NullPointerException("EventProducer method cannot be null.");
        }
        this.f135469a = obj;
        this.f135470b = method;
        method.setAccessible(true);
        this.f135471c = ((method.hashCode() + 31) * 31) + obj.hashCode();
    }

    /* renamed from: a */
    public void m105885a() {
        this.f135472d = false;
    }

    /* renamed from: b */
    public boolean m105886b() {
        return this.f135472d;
    }

    /* renamed from: c */
    public Object m105887c() throws InvocationTargetException {
        if (!this.f135472d) {
            throw new IllegalStateException(toString() + " has been invalidated and can no longer produce events.");
        }
        try {
            return this.f135470b.invoke(this.f135469a, null);
        } catch (IllegalAccessException e14) {
            throw new AssertionError(e14);
        } catch (InvocationTargetException e15) {
            if (e15.getCause() instanceof Error) {
                throw ((Error) e15.getCause());
            }
            throw e15;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C35454e c35454e = (C35454e) obj;
        return this.f135470b.equals(c35454e.f135470b) && this.f135469a == c35454e.f135469a;
    }

    public int hashCode() {
        return this.f135471c;
    }

    public String toString() {
        return "[EventProducer " + this.f135470b + "]";
    }
}
