package yj3;

import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34833v;
import ij3.C34834w;
import ij3.InterfaceC34815d;
import pj3.AbstractC60351j;
import sj3.AbstractC68912h;
import wj3.AbstractC79586n;

/* compiled from: MapProperty.java */
/* renamed from: yj3.t */
/* loaded from: classes10.dex */
public class C85642t extends AbstractC79586n {

    /* renamed from: l */
    public static final InterfaceC34815d f353226l = new InterfaceC34815d.a();
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final AbstractC68912h f353227f;

    /* renamed from: g */
    public final InterfaceC34815d f353228g;

    /* renamed from: h */
    public Object f353229h;

    /* renamed from: i */
    public Object f353230i;

    /* renamed from: j */
    public AbstractC34825n<Object> f353231j;

    /* renamed from: k */
    public AbstractC34825n<Object> f353232k;

    public C85642t(AbstractC68912h abstractC68912h, InterfaceC34815d interfaceC34815d) {
        super(interfaceC34815d == null ? C34833v.f132496m : interfaceC34815d.getMetadata());
        this.f353227f = abstractC68912h;
        this.f353228g = interfaceC34815d == null ? f353226l : interfaceC34815d;
    }

    @Override // ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return this.f353228g.mo103893a();
    }

    /* renamed from: e */
    public void m269035e(Object obj, Object obj2, AbstractC34825n<Object> abstractC34825n, AbstractC34825n<Object> abstractC34825n2) {
        this.f353229h = obj;
        this.f353230i = obj2;
        this.f353231j = abstractC34825n;
        this.f353232k = abstractC34825n2;
    }

    @Override // ij3.InterfaceC34815d, ak3.InterfaceC1273r
    public String getName() {
        Object obj = this.f353229h;
        return obj instanceof String ? (String) obj : String.valueOf(obj);
    }

    @Override // ij3.InterfaceC34815d
    public AbstractC34821j getType() {
        return this.f353228g.getType();
    }

    @Override // ij3.InterfaceC34815d
    /* renamed from: l */
    public C34834w mo103896l() {
        return new C34834w(getName());
    }
}
