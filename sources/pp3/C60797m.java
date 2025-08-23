package pp3;

import com.google.gson.AbstractC19433k;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.lang.reflect.Type;
import op3.C58184a;
import op3.C58196m;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;

/* compiled from: TreeTypeAdapter.java */
/* renamed from: pp3.m */
/* loaded from: classes10.dex */
public final class C60797m<T> extends AbstractC60796l<T> {

    /* renamed from: a */
    public final InterfaceC19439q<T> f241945a;

    /* renamed from: b */
    public final InterfaceC19432j<T> f241946b;

    /* renamed from: c */
    public final C19427e f241947c;

    /* renamed from: d */
    public final C73923a<T> f241948d;

    /* renamed from: e */
    public final InterfaceC19445w f241949e;

    /* renamed from: f */
    public final C60797m<T>.b f241950f;

    /* renamed from: g */
    public final boolean f241951g;

    /* renamed from: h */
    public volatile AbstractC19444v<T> f241952h;

    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: pp3.m$b */
    public final class b implements InterfaceC19438p, InterfaceC19431i {
        public b() {
        }

        @Override // com.google.gson.InterfaceC19431i
        /* renamed from: a */
        public <R> R mo53954a(AbstractC19433k abstractC19433k, Type type) throws JsonParseException {
            return (R) C60797m.this.f241947c.m53902h(abstractC19433k, type);
        }

        @Override // com.google.gson.InterfaceC19438p
        public AbstractC19433k serialize(Object obj) {
            return C60797m.this.f241947c.m53897D(obj);
        }
    }

    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: pp3.m$c */
    public static final class c implements InterfaceC19445w {

        /* renamed from: d */
        public final C73923a<?> f241954d;

        /* renamed from: e */
        public final boolean f241955e;

        /* renamed from: f */
        public final Class<?> f241956f;

        /* renamed from: g */
        public final InterfaceC19439q<?> f241957g;

        /* renamed from: h */
        public final InterfaceC19432j<?> f241958h;

        public c(Object obj, C73923a<?> c73923a, boolean z14, Class<?> cls) {
            InterfaceC19439q<?> interfaceC19439q = obj instanceof InterfaceC19439q ? (InterfaceC19439q) obj : null;
            this.f241957g = interfaceC19439q;
            InterfaceC19432j<?> interfaceC19432j = obj instanceof InterfaceC19432j ? (InterfaceC19432j) obj : null;
            this.f241958h = interfaceC19432j;
            C58184a.m182005a((interfaceC19439q == null && interfaceC19432j == null) ? false : true);
            this.f241954d = c73923a;
            this.f241955e = z14;
            this.f241956f = cls;
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            C73923a<?> c73923a2 = this.f241954d;
            if (c73923a2 != null ? c73923a2.equals(c73923a) || (this.f241955e && this.f241954d.getType() == c73923a.getRawType()) : this.f241956f.isAssignableFrom(c73923a.getRawType())) {
                return new C60797m(this.f241957g, this.f241958h, c19427e, c73923a, this);
            }
            return null;
        }
    }

    public C60797m(InterfaceC19439q<T> interfaceC19439q, InterfaceC19432j<T> interfaceC19432j, C19427e c19427e, C73923a<T> c73923a, InterfaceC19445w interfaceC19445w, boolean z14) {
        this.f241950f = new b();
        this.f241945a = interfaceC19439q;
        this.f241946b = interfaceC19432j;
        this.f241947c = c19427e;
        this.f241948d = c73923a;
        this.f241949e = interfaceC19445w;
        this.f241951g = z14;
    }

    /* renamed from: b */
    private AbstractC19444v<T> m189913b() {
        AbstractC19444v<T> abstractC19444v = this.f241952h;
        if (abstractC19444v != null) {
            return abstractC19444v;
        }
        AbstractC19444v<T> abstractC19444vM53913s = this.f241947c.m53913s(this.f241949e, this.f241948d);
        this.f241952h = abstractC19444vM53913s;
        return abstractC19444vM53913s;
    }

    /* renamed from: c */
    public static InterfaceC19445w m189914c(C73923a<?> c73923a, Object obj) {
        return new c(obj, c73923a, c73923a.getType() == c73923a.getRawType(), null);
    }

    @Override // pp3.AbstractC60796l
    /* renamed from: a */
    public AbstractC19444v<T> mo53931a() {
        return this.f241945a != null ? this : m189913b();
    }

    @Override // com.google.gson.AbstractC19444v
    public T read(C76131a c76131a) throws JsonParseException, IOException {
        if (this.f241946b == null) {
            return m189913b().read(c76131a);
        }
        AbstractC19433k abstractC19433kM182076a = C58196m.m182076a(c76131a);
        if (this.f241951g && abstractC19433kM182076a.m53959q()) {
            return null;
        }
        return this.f241946b.deserialize(abstractC19433kM182076a, this.f241948d.getType(), this.f241950f);
    }

    @Override // com.google.gson.AbstractC19444v
    public void write(C76133c c76133c, T t14) throws IOException {
        InterfaceC19439q<T> interfaceC19439q = this.f241945a;
        if (interfaceC19439q == null) {
            m189913b().write(c76133c, t14);
        } else if (this.f241951g && t14 == null) {
            c76133c.mo189884x();
        } else {
            C58196m.m182077b(interfaceC19439q.serialize(t14, this.f241948d.getType(), this.f241950f), c76133c);
        }
    }

    public C60797m(InterfaceC19439q<T> interfaceC19439q, InterfaceC19432j<T> interfaceC19432j, C19427e c19427e, C73923a<T> c73923a, InterfaceC19445w interfaceC19445w) {
        this(interfaceC19439q, interfaceC19432j, c19427e, c73923a, interfaceC19445w, true);
    }
}
