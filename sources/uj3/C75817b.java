package uj3;

import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34826o;
import ij3.C34817f;
import java.io.Serializable;
import java.util.HashMap;
import lj3.InterfaceC44144q;
import zj3.C87915b;

/* compiled from: SimpleKeyDeserializers.java */
/* renamed from: uj3.b */
/* loaded from: classes10.dex */
public class C75817b implements InterfaceC44144q, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public HashMap<C87915b, AbstractC34826o> f307071d = null;

    @Override // lj3.InterfaceC44144q
    /* renamed from: a */
    public AbstractC34826o mo138919a(AbstractC34821j abstractC34821j, C34817f c34817f, AbstractC34814c abstractC34814c) {
        HashMap<C87915b, AbstractC34826o> map = this.f307071d;
        if (map == null) {
            return null;
        }
        return map.get(new C87915b(abstractC34821j.m104054r()));
    }

    /* renamed from: b */
    public C75817b m237487b(Class<?> cls, AbstractC34826o abstractC34826o) {
        if (this.f307071d == null) {
            this.f307071d = new HashMap<>();
        }
        this.f307071d.put(new C87915b(cls), abstractC34826o);
        return this;
    }
}
