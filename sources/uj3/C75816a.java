package uj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34823l;
import ij3.AbstractC34826o;
import ij3.C34817f;
import java.io.Serializable;
import java.util.HashMap;
import lj3.InterfaceC44143p;
import sj3.AbstractC68909e;
import zj3.C87914a;
import zj3.C87915b;
import zj3.C87917d;
import zj3.C87918e;
import zj3.C87920g;
import zj3.C87921h;
import zj3.C87923j;

/* compiled from: SimpleDeserializers.java */
/* renamed from: uj3.a */
/* loaded from: classes10.dex */
public class C75816a extends InterfaceC44143p.a implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public HashMap<C87915b, AbstractC34822k<?>> f307069d = null;

    /* renamed from: e */
    public boolean f307070e = false;

    @Override // lj3.InterfaceC44143p
    /* renamed from: a */
    public AbstractC34822k<?> mo138910a(C87917d c87917d, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        return m237485j(c87917d);
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: b */
    public AbstractC34822k<?> mo138911b(C87918e c87918e, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        return m237485j(c87918e);
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: c */
    public AbstractC34822k<?> mo138912c(Class<? extends AbstractC34823l> cls, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        HashMap<C87915b, AbstractC34822k<?>> map = this.f307069d;
        if (map == null) {
            return null;
        }
        return map.get(new C87915b(cls));
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: d */
    public AbstractC34822k<?> mo138913d(C87923j c87923j, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        return m237485j(c87923j);
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: e */
    public AbstractC34822k<?> mo138914e(C87921h c87921h, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC34826o abstractC34826o, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        return m237485j(c87921h);
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: f */
    public AbstractC34822k<?> mo138915f(Class<?> cls, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        HashMap<C87915b, AbstractC34822k<?>> map = this.f307069d;
        if (map == null) {
            return null;
        }
        AbstractC34822k<?> abstractC34822k = map.get(new C87915b(cls));
        return (abstractC34822k == null && this.f307070e && cls.isEnum()) ? this.f307069d.get(new C87915b(Enum.class)) : abstractC34822k;
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: g */
    public AbstractC34822k<?> mo138916g(C87914a c87914a, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        return m237485j(c87914a);
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: h */
    public AbstractC34822k<?> mo138917h(AbstractC34821j abstractC34821j, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        return m237485j(abstractC34821j);
    }

    @Override // lj3.InterfaceC44143p
    /* renamed from: i */
    public AbstractC34822k<?> mo138918i(C87920g c87920g, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC34826o abstractC34826o, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        return m237485j(c87920g);
    }

    /* renamed from: j */
    public final AbstractC34822k<?> m237485j(AbstractC34821j abstractC34821j) {
        HashMap<C87915b, AbstractC34822k<?>> map = this.f307069d;
        if (map == null) {
            return null;
        }
        return map.get(new C87915b(abstractC34821j.m104054r()));
    }

    /* renamed from: l */
    public <T> void m237486l(Class<T> cls, AbstractC34822k<? extends T> abstractC34822k) {
        C87915b c87915b = new C87915b(cls);
        if (this.f307069d == null) {
            this.f307069d = new HashMap<>();
        }
        this.f307069d.put(c87915b, abstractC34822k);
        if (cls == Enum.class) {
            this.f307070e = true;
        }
    }
}
