package xj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.util.Arrays;

/* compiled from: PropertySerializerMap.java */
/* renamed from: xj3.k */
/* loaded from: classes10.dex */
public abstract class AbstractC83057k {

    /* renamed from: a */
    public final boolean f342748a;

    /* compiled from: PropertySerializerMap.java */
    /* renamed from: xj3.k$a */
    public static final class a extends AbstractC83057k {

        /* renamed from: b */
        public final Class<?> f342749b;

        /* renamed from: c */
        public final Class<?> f342750c;

        /* renamed from: d */
        public final AbstractC34825n<Object> f342751d;

        /* renamed from: e */
        public final AbstractC34825n<Object> f342752e;

        public a(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34825n<Object> abstractC34825n, Class<?> cls2, AbstractC34825n<Object> abstractC34825n2) {
            super(abstractC83057k);
            this.f342749b = cls;
            this.f342751d = abstractC34825n;
            this.f342750c = cls2;
            this.f342752e = abstractC34825n2;
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: i */
        public AbstractC83057k mo262249i(Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
            return new c(this, new f[]{new f(this.f342749b, this.f342751d), new f(this.f342750c, this.f342752e), new f(cls, abstractC34825n)});
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: j */
        public AbstractC34825n<Object> mo262250j(Class<?> cls) {
            if (cls == this.f342749b) {
                return this.f342751d;
            }
            if (cls == this.f342750c) {
                return this.f342752e;
            }
            return null;
        }
    }

    /* compiled from: PropertySerializerMap.java */
    /* renamed from: xj3.k$b */
    public static final class b extends AbstractC83057k {

        /* renamed from: b */
        public static final b f342753b = new b(false);

        /* renamed from: c */
        public static final b f342754c = new b(true);

        public b(boolean z14) {
            super(z14);
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: i */
        public AbstractC83057k mo262249i(Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
            return new e(this, cls, abstractC34825n);
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: j */
        public AbstractC34825n<Object> mo262250j(Class<?> cls) {
            return null;
        }
    }

    /* compiled from: PropertySerializerMap.java */
    /* renamed from: xj3.k$c */
    public static final class c extends AbstractC83057k {

        /* renamed from: b */
        public final f[] f342755b;

        public c(AbstractC83057k abstractC83057k, f[] fVarArr) {
            super(abstractC83057k);
            this.f342755b = fVarArr;
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: i */
        public AbstractC83057k mo262249i(Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
            f[] fVarArr = this.f342755b;
            int length = fVarArr.length;
            if (length == 8) {
                return this.f342748a ? new e(this, cls, abstractC34825n) : this;
            }
            f[] fVarArr2 = (f[]) Arrays.copyOf(fVarArr, length + 1);
            fVarArr2[length] = new f(cls, abstractC34825n);
            return new c(this, fVarArr2);
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: j */
        public AbstractC34825n<Object> mo262250j(Class<?> cls) {
            f[] fVarArr = this.f342755b;
            f fVar = fVarArr[0];
            if (fVar.f342760a == cls) {
                return fVar.f342761b;
            }
            f fVar2 = fVarArr[1];
            if (fVar2.f342760a == cls) {
                return fVar2.f342761b;
            }
            f fVar3 = fVarArr[2];
            if (fVar3.f342760a == cls) {
                return fVar3.f342761b;
            }
            switch (fVarArr.length) {
                case 8:
                    f fVar4 = fVarArr[7];
                    if (fVar4.f342760a == cls) {
                        return fVar4.f342761b;
                    }
                case 7:
                    f fVar5 = fVarArr[6];
                    if (fVar5.f342760a == cls) {
                        return fVar5.f342761b;
                    }
                case 6:
                    f fVar6 = fVarArr[5];
                    if (fVar6.f342760a == cls) {
                        return fVar6.f342761b;
                    }
                case 5:
                    f fVar7 = fVarArr[4];
                    if (fVar7.f342760a == cls) {
                        return fVar7.f342761b;
                    }
                case 4:
                    f fVar8 = fVarArr[3];
                    if (fVar8.f342760a == cls) {
                        return fVar8.f342761b;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    /* compiled from: PropertySerializerMap.java */
    /* renamed from: xj3.k$d */
    public static final class d {

        /* renamed from: a */
        public final AbstractC34825n<Object> f342756a;

        /* renamed from: b */
        public final AbstractC83057k f342757b;

        public d(AbstractC34825n<Object> abstractC34825n, AbstractC83057k abstractC83057k) {
            this.f342756a = abstractC34825n;
            this.f342757b = abstractC83057k;
        }
    }

    /* compiled from: PropertySerializerMap.java */
    /* renamed from: xj3.k$e */
    public static final class e extends AbstractC83057k {

        /* renamed from: b */
        public final Class<?> f342758b;

        /* renamed from: c */
        public final AbstractC34825n<Object> f342759c;

        public e(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
            super(abstractC83057k);
            this.f342758b = cls;
            this.f342759c = abstractC34825n;
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: i */
        public AbstractC83057k mo262249i(Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
            return new a(this, this.f342758b, this.f342759c, cls, abstractC34825n);
        }

        @Override // xj3.AbstractC83057k
        /* renamed from: j */
        public AbstractC34825n<Object> mo262250j(Class<?> cls) {
            if (cls == this.f342758b) {
                return this.f342759c;
            }
            return null;
        }
    }

    /* compiled from: PropertySerializerMap.java */
    /* renamed from: xj3.k$f */
    public static final class f {

        /* renamed from: a */
        public final Class<?> f342760a;

        /* renamed from: b */
        public final AbstractC34825n<Object> f342761b;

        public f(Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
            this.f342760a = cls;
            this.f342761b = abstractC34825n;
        }
    }

    public AbstractC83057k(boolean z14) {
        this.f342748a = z14;
    }

    /* renamed from: c */
    public static AbstractC83057k m262241c() {
        return b.f342753b;
    }

    /* renamed from: a */
    public final d m262242a(AbstractC34821j abstractC34821j, AbstractC34825n<Object> abstractC34825n) {
        return new d(abstractC34825n, mo262249i(abstractC34821j.m104054r(), abstractC34825n));
    }

    /* renamed from: b */
    public final d m262243b(Class<?> cls, AbstractC34825n<Object> abstractC34825n) {
        return new d(abstractC34825n, mo262249i(cls, abstractC34825n));
    }

    /* renamed from: d */
    public final d m262244d(Class<?> cls, AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM103735L = abstractC34812a0.m103735L(cls, interfaceC34815d);
        return new d(abstractC34825nM103735L, mo262249i(cls, abstractC34825nM103735L));
    }

    /* renamed from: e */
    public final d m262245e(AbstractC34821j abstractC34821j, AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM103739P = abstractC34812a0.m103739P(abstractC34821j, interfaceC34815d);
        return new d(abstractC34825nM103739P, mo262249i(abstractC34821j.m104054r(), abstractC34825nM103739P));
    }

    /* renamed from: f */
    public final d m262246f(Class<?> cls, AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM103740Q = abstractC34812a0.m103740Q(cls, interfaceC34815d);
        return new d(abstractC34825nM103740Q, mo262249i(cls, abstractC34825nM103740Q));
    }

    /* renamed from: g */
    public final d m262247g(AbstractC34821j abstractC34821j, AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM103732I = abstractC34812a0.m103732I(abstractC34821j, interfaceC34815d);
        return new d(abstractC34825nM103732I, mo262249i(abstractC34821j.m104054r(), abstractC34825nM103732I));
    }

    /* renamed from: h */
    public final d m262248h(Class<?> cls, AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM103733J = abstractC34812a0.m103733J(cls, interfaceC34815d);
        return new d(abstractC34825nM103733J, mo262249i(cls, abstractC34825nM103733J));
    }

    /* renamed from: i */
    public abstract AbstractC83057k mo262249i(Class<?> cls, AbstractC34825n<Object> abstractC34825n);

    /* renamed from: j */
    public abstract AbstractC34825n<Object> mo262250j(Class<?> cls);

    public AbstractC83057k(AbstractC83057k abstractC83057k) {
        this.f342748a = abstractC83057k.f342748a;
    }
}
