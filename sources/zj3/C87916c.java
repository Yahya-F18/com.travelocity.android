package zj3;

import ij3.AbstractC34821j;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ClassStack.java */
/* renamed from: zj3.c */
/* loaded from: classes10.dex */
public final class C87916c {

    /* renamed from: a */
    public final C87916c f363871a;

    /* renamed from: b */
    public final Class<?> f363872b;

    /* renamed from: c */
    public ArrayList<C87924k> f363873c;

    public C87916c(Class<?> cls) {
        this(null, cls);
    }

    /* renamed from: a */
    public void m276514a(C87924k c87924k) {
        if (this.f363873c == null) {
            this.f363873c = new ArrayList<>();
        }
        this.f363873c.add(c87924k);
    }

    /* renamed from: b */
    public C87916c m276515b(Class<?> cls) {
        return new C87916c(this, cls);
    }

    /* renamed from: c */
    public C87916c m276516c(Class<?> cls) {
        if (this.f363872b == cls) {
            return this;
        }
        do {
            this = this.f363871a;
            if (this == null) {
                return null;
            }
        } while (this.f363872b != cls);
        return this;
    }

    /* renamed from: d */
    public void m276517d(AbstractC34821j abstractC34821j) {
        ArrayList<C87924k> arrayList = this.f363873c;
        if (arrayList != null) {
            Iterator<C87924k> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().m276559d0(abstractC34821j);
            }
        }
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[ClassStack (self-refs: ");
        ArrayList<C87924k> arrayList = this.f363873c;
        sb4.append(arrayList == null ? "0" : String.valueOf(arrayList.size()));
        sb4.append(')');
        while (this != null) {
            sb4.append(' ');
            sb4.append(this.f363872b.getName());
            this = this.f363871a;
        }
        sb4.append(']');
        return sb4.toString();
    }

    public C87916c(C87916c c87916c, Class<?> cls) {
        this.f363871a = c87916c;
        this.f363872b = cls;
    }
}
