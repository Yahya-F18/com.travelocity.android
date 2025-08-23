package tj3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nj3.C55346u;
import sj3.AbstractC68909e;
import sj3.InterfaceC68910f;

/* compiled from: TypeDeserializerBase.java */
/* renamed from: tj3.q */
/* loaded from: classes10.dex */
public abstract class AbstractC72736q extends AbstractC68909e implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final InterfaceC68910f f293645d;

    /* renamed from: e */
    public final AbstractC34821j f293646e;

    /* renamed from: f */
    public final InterfaceC34815d f293647f;

    /* renamed from: g */
    public final AbstractC34821j f293648g;

    /* renamed from: h */
    public final String f293649h;

    /* renamed from: i */
    public final boolean f293650i;

    /* renamed from: j */
    public final Map<String, AbstractC34822k<Object>> f293651j;

    /* renamed from: k */
    public AbstractC34822k<Object> f293652k;

    public AbstractC72736q(AbstractC34821j abstractC34821j, InterfaceC68910f interfaceC68910f, String str, boolean z14, AbstractC34821j abstractC34821j2) {
        this.f293646e = abstractC34821j;
        this.f293645d = interfaceC68910f;
        this.f293649h = C1263h.m3879Z(str);
        this.f293650i = z14;
        this.f293651j = new ConcurrentHashMap(16, 0.75f, 2);
        this.f293648g = abstractC34821j2;
        this.f293647f = null;
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: h */
    public Class<?> mo215299h() {
        return C1263h.m3887d0(this.f293648g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: i */
    public final String mo215300i() {
        return this.f293649h;
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: j */
    public InterfaceC68910f mo215301j() {
        return this.f293645d;
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: m */
    public boolean mo215303m() {
        return this.f293648g != null;
    }

    /* renamed from: n */
    public Object m229110n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        AbstractC34822k<Object> abstractC34822kM229112p;
        if (obj == null) {
            abstractC34822kM229112p = m229111o(abstractC34818g);
            if (abstractC34822kM229112p == null) {
                return abstractC34818g.m103945F0(m229115s(), "No (native) type id found when one was expected for polymorphic type handling", new Object[0]);
            }
        } else {
            abstractC34822kM229112p = m229112p(abstractC34818g, obj instanceof String ? (String) obj : String.valueOf(obj));
        }
        return abstractC34822kM229112p.deserialize(abstractC6657h, abstractC34818g);
    }

    /* renamed from: o */
    public final AbstractC34822k<Object> m229111o(AbstractC34818g abstractC34818g) throws IOException {
        AbstractC34822k<Object> abstractC34822k;
        AbstractC34821j abstractC34821j = this.f293648g;
        if (abstractC34821j == null) {
            if (abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_INVALID_SUBTYPE)) {
                return null;
            }
            return C55346u.f219144h;
        }
        if (C1263h.m3863J(abstractC34821j.m104054r())) {
            return C55346u.f219144h;
        }
        synchronized (this.f293648g) {
            try {
                if (this.f293652k == null) {
                    this.f293652k = abstractC34818g.m103950I(this.f293648g, this.f293647f);
                }
                abstractC34822k = this.f293652k;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return abstractC34822k;
    }

    /* renamed from: p */
    public final AbstractC34822k<Object> m229112p(AbstractC34818g abstractC34818g, String str) throws IOException {
        AbstractC34822k<Object> abstractC34822kM103950I = this.f293651j.get(str);
        if (abstractC34822kM103950I == null) {
            AbstractC34821j abstractC34821jMo215306c = this.f293645d.mo215306c(abstractC34818g, str);
            if (abstractC34821jMo215306c == null) {
                abstractC34822kM103950I = m229111o(abstractC34818g);
                if (abstractC34822kM103950I == null) {
                    AbstractC34821j abstractC34821jM229114r = m229114r(abstractC34818g, str);
                    if (abstractC34821jM229114r == null) {
                        return C55346u.f219144h;
                    }
                    abstractC34822kM103950I = abstractC34818g.m103950I(abstractC34821jM229114r, this.f293647f);
                }
            } else {
                AbstractC34821j abstractC34821j = this.f293646e;
                if (abstractC34821j != null && abstractC34821j.getClass() == abstractC34821jMo215306c.getClass() && !abstractC34821jMo215306c.mo104060x()) {
                    try {
                        abstractC34821jMo215306c = abstractC34818g.m103936B(this.f293646e, abstractC34821jMo215306c.m104054r());
                    } catch (IllegalArgumentException e14) {
                        throw abstractC34818g.mo103765n(this.f293646e, str, e14.getMessage());
                    }
                }
                abstractC34822kM103950I = abstractC34818g.m103950I(abstractC34821jMo215306c, this.f293647f);
            }
            this.f293651j.put(str, abstractC34822kM103950I);
        }
        return abstractC34822kM103950I;
    }

    /* renamed from: q */
    public AbstractC34821j m229113q(AbstractC34818g abstractC34818g, String str) throws IOException {
        return abstractC34818g.m103985d0(this.f293646e, this.f293645d, str);
    }

    /* renamed from: r */
    public AbstractC34821j m229114r(AbstractC34818g abstractC34818g, String str) throws IOException {
        String str2;
        String strMo215305b = this.f293645d.mo215305b();
        if (strMo215305b == null) {
            str2 = "type ids are not statically known";
        } else {
            str2 = "known type ids = " + strMo215305b;
        }
        InterfaceC34815d interfaceC34815d = this.f293647f;
        if (interfaceC34815d != null) {
            str2 = String.format("%s (for POJO property '%s')", str2, interfaceC34815d.getName());
        }
        return abstractC34818g.m103993l0(this.f293646e, str, this.f293645d, str2);
    }

    /* renamed from: s */
    public AbstractC34821j m229115s() {
        return this.f293646e;
    }

    /* renamed from: t */
    public String m229116t() {
        return this.f293646e.m104054r().getName();
    }

    public String toString() {
        return '[' + getClass().getName() + "; base-type:" + this.f293646e + "; id-resolver: " + this.f293645d + ']';
    }

    public AbstractC72736q(AbstractC72736q abstractC72736q, InterfaceC34815d interfaceC34815d) {
        this.f293646e = abstractC72736q.f293646e;
        this.f293645d = abstractC72736q.f293645d;
        this.f293649h = abstractC72736q.f293649h;
        this.f293650i = abstractC72736q.f293650i;
        this.f293651j = abstractC72736q.f293651j;
        this.f293648g = abstractC72736q.f293648g;
        this.f293652k = abstractC72736q.f293652k;
        this.f293647f = interfaceC34815d;
    }
}
