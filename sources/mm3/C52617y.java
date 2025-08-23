package mm3;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import mm3.C52617y;

/* compiled from: Suppliers.java */
/* renamed from: mm3.y */
/* loaded from: classes10.dex */
public final class C52617y {

    /* compiled from: Suppliers.java */
    /* renamed from: mm3.y$a */
    public static class a<T> implements InterfaceC52616x<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public transient Object f210629d = new Object();

        /* renamed from: e */
        public final InterfaceC52616x<T> f210630e;

        /* renamed from: f */
        public volatile transient boolean f210631f;

        /* renamed from: g */
        public transient T f210632g;

        public a(InterfaceC52616x<T> interfaceC52616x) {
            this.f210630e = (InterfaceC52616x) C52609q.m165296q(interfaceC52616x);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f210629d = new Object();
        }

        @Override // mm3.InterfaceC52616x
        public T get() {
            if (!this.f210631f) {
                synchronized (this.f210629d) {
                    try {
                        if (!this.f210631f) {
                            T t14 = this.f210630e.get();
                            this.f210632g = t14;
                            this.f210631f = true;
                            return t14;
                        }
                    } finally {
                    }
                }
            }
            return (T) C52604l.m165270a(this.f210632g);
        }

        public String toString() {
            Object obj;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Suppliers.memoize(");
            if (this.f210631f) {
                obj = "<supplier that returned " + this.f210632g + ">";
            } else {
                obj = this.f210630e;
            }
            sb4.append(obj);
            sb4.append(")");
            return sb4.toString();
        }
    }

    /* compiled from: Suppliers.java */
    /* renamed from: mm3.y$b */
    public static class b<T> implements InterfaceC52616x<T> {

        /* renamed from: g */
        public static final InterfaceC52616x<Void> f210633g = new InterfaceC52616x() { // from class: mm3.z
            @Override // mm3.InterfaceC52616x
            public final Object get() {
                return C52617y.b.m165340a();
            }
        };

        /* renamed from: d */
        public final Object f210634d = new Object();

        /* renamed from: e */
        public volatile InterfaceC52616x<T> f210635e;

        /* renamed from: f */
        public T f210636f;

        public b(InterfaceC52616x<T> interfaceC52616x) {
            this.f210635e = (InterfaceC52616x) C52609q.m165296q(interfaceC52616x);
        }

        /* renamed from: a */
        public static /* synthetic */ Void m165340a() {
            throw new IllegalStateException();
        }

        @Override // mm3.InterfaceC52616x
        public T get() {
            InterfaceC52616x<T> interfaceC52616x = this.f210635e;
            InterfaceC52616x<T> interfaceC52616x2 = (InterfaceC52616x<T>) f210633g;
            if (interfaceC52616x != interfaceC52616x2) {
                synchronized (this.f210634d) {
                    try {
                        if (this.f210635e != interfaceC52616x2) {
                            T t14 = this.f210635e.get();
                            this.f210636f = t14;
                            this.f210635e = interfaceC52616x2;
                            return t14;
                        }
                    } finally {
                    }
                }
            }
            return (T) C52604l.m165270a(this.f210636f);
        }

        public String toString() {
            Object obj = this.f210635e;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Suppliers.memoize(");
            if (obj == f210633g) {
                obj = "<supplier that returned " + this.f210636f + ">";
            }
            sb4.append(obj);
            sb4.append(")");
            return sb4.toString();
        }
    }

    /* compiled from: Suppliers.java */
    /* renamed from: mm3.y$c */
    public static class c<T> implements InterfaceC52616x<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final T f210637d;

        public c(T t14) {
            this.f210637d = t14;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return C52605m.m165271a(this.f210637d, ((c) obj).f210637d);
            }
            return false;
        }

        @Override // mm3.InterfaceC52616x
        public T get() {
            return this.f210637d;
        }

        public int hashCode() {
            return C52605m.m165272b(this.f210637d);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f210637d + ")";
        }
    }

    /* renamed from: a */
    public static <T> InterfaceC52616x<T> m165338a(InterfaceC52616x<T> interfaceC52616x) {
        return ((interfaceC52616x instanceof b) || (interfaceC52616x instanceof a)) ? interfaceC52616x : interfaceC52616x instanceof Serializable ? new a(interfaceC52616x) : new b(interfaceC52616x);
    }

    /* renamed from: b */
    public static <T> InterfaceC52616x<T> m165339b(T t14) {
        return new c(t14);
    }
}
