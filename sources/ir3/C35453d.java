package ir3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: EventHandler.java */
/* renamed from: ir3.d */
/* loaded from: classes11.dex */
public class C35453d {

    /* renamed from: a */
    public final Object f135465a;

    /* renamed from: b */
    public final Method f135466b;

    /* renamed from: c */
    public final int f135467c;

    /* renamed from: d */
    public boolean f135468d = true;

    public C35453d(Object obj, Method method) throws SecurityException {
        if (obj == null) {
            throw new NullPointerException("EventHandler target cannot be null.");
        }
        if (method == null) {
            throw new NullPointerException("EventHandler method cannot be null.");
        }
        this.f135465a = obj;
        this.f135466b = method;
        method.setAccessible(true);
        this.f135467c = ((method.hashCode() + 31) * 31) + obj.hashCode();
    }

    /* renamed from: a */
    public void m105882a(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!this.f135468d) {
            throw new IllegalStateException(toString() + " has been invalidated and can no longer handle events.");
        }
        try {
            this.f135466b.invoke(this.f135465a, obj);
        } catch (IllegalAccessException e14) {
            throw new AssertionError(e14);
        } catch (InvocationTargetException e15) {
            if (!(e15.getCause() instanceof Error)) {
                throw e15;
            }
            throw ((Error) e15.getCause());
        }
    }

    /* renamed from: b */
    public void m105883b() {
        this.f135468d = false;
    }

    /* renamed from: c */
    public boolean m105884c() {
        return this.f135468d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C35453d c35453d = (C35453d) obj;
        return this.f135466b.equals(c35453d.f135466b) && this.f135465a == c35453d.f135465a;
    }

    public int hashCode() {
        return this.f135467c;
    }

    public String toString() {
        return "[EventHandler " + this.f135466b + "]";
    }
}
