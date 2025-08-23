package nm3;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import mm3.AbstractC52598f;
import mm3.C52594c;
import mm3.C52603k;
import mm3.C52609q;
import nm3.ConcurrentMapC55543x0;

/* compiled from: MapMaker.java */
/* renamed from: nm3.w0 */
/* loaded from: classes10.dex */
public final class C55540w0 {

    /* renamed from: a */
    public boolean f219839a;

    /* renamed from: b */
    public int f219840b = -1;

    /* renamed from: c */
    public int f219841c = -1;

    /* renamed from: d */
    public ConcurrentMapC55543x0.o f219842d;

    /* renamed from: e */
    public ConcurrentMapC55543x0.o f219843e;

    /* renamed from: f */
    public AbstractC52598f<Object> f219844f;

    /* renamed from: a */
    public C55540w0 m173099a(int i14) {
        int i15 = this.f219841c;
        C52609q.m165304y(i15 == -1, "concurrency level was already set to %s", i15);
        C52609q.m165283d(i14 > 0);
        this.f219841c = i14;
        return this;
    }

    /* renamed from: b */
    public int m173100b() {
        int i14 = this.f219841c;
        if (i14 == -1) {
            return 4;
        }
        return i14;
    }

    /* renamed from: c */
    public int m173101c() {
        int i14 = this.f219840b;
        if (i14 == -1) {
            return 16;
        }
        return i14;
    }

    /* renamed from: d */
    public AbstractC52598f<Object> m173102d() {
        return (AbstractC52598f) C52603k.m165254a(this.f219844f, m173103e().mo173180b());
    }

    /* renamed from: e */
    public ConcurrentMapC55543x0.o m173103e() {
        return (ConcurrentMapC55543x0.o) C52603k.m165254a(this.f219842d, ConcurrentMapC55543x0.o.f219889d);
    }

    /* renamed from: f */
    public ConcurrentMapC55543x0.o m173104f() {
        return (ConcurrentMapC55543x0.o) C52603k.m165254a(this.f219843e, ConcurrentMapC55543x0.o.f219889d);
    }

    /* renamed from: g */
    public C55540w0 m173105g(int i14) {
        int i15 = this.f219840b;
        C52609q.m165304y(i15 == -1, "initial capacity was already set to %s", i15);
        C52609q.m165283d(i14 >= 0);
        this.f219840b = i14;
        return this;
    }

    /* renamed from: h */
    public C55540w0 m173106h(AbstractC52598f<Object> abstractC52598f) {
        AbstractC52598f<Object> abstractC52598f2 = this.f219844f;
        C52609q.m165305z(abstractC52598f2 == null, "key equivalence was already set to %s", abstractC52598f2);
        this.f219844f = (AbstractC52598f) C52609q.m165296q(abstractC52598f);
        this.f219839a = true;
        return this;
    }

    /* renamed from: i */
    public <K, V> ConcurrentMap<K, V> m173107i() {
        return !this.f219839a ? new ConcurrentHashMap(m173101c(), 0.75f, m173100b()) : ConcurrentMapC55543x0.m173114a(this);
    }

    /* renamed from: j */
    public C55540w0 m173108j(ConcurrentMapC55543x0.o oVar) {
        ConcurrentMapC55543x0.o oVar2 = this.f219842d;
        C52609q.m165305z(oVar2 == null, "Key strength was already set to %s", oVar2);
        this.f219842d = (ConcurrentMapC55543x0.o) C52609q.m165296q(oVar);
        if (oVar != ConcurrentMapC55543x0.o.f219889d) {
            this.f219839a = true;
        }
        return this;
    }

    /* renamed from: k */
    public C55540w0 m173109k(ConcurrentMapC55543x0.o oVar) {
        ConcurrentMapC55543x0.o oVar2 = this.f219843e;
        C52609q.m165305z(oVar2 == null, "Value strength was already set to %s", oVar2);
        this.f219843e = (ConcurrentMapC55543x0.o) C52609q.m165296q(oVar);
        if (oVar != ConcurrentMapC55543x0.o.f219889d) {
            this.f219839a = true;
        }
        return this;
    }

    /* renamed from: l */
    public C55540w0 m173110l() {
        return m173108j(ConcurrentMapC55543x0.o.f219890e);
    }

    public String toString() {
        C52603k.b bVarM165256c = C52603k.m165256c(this);
        int i14 = this.f219840b;
        if (i14 != -1) {
            bVarM165256c.m165259b("initialCapacity", i14);
        }
        int i15 = this.f219841c;
        if (i15 != -1) {
            bVarM165256c.m165259b("concurrencyLevel", i15);
        }
        ConcurrentMapC55543x0.o oVar = this.f219842d;
        if (oVar != null) {
            bVarM165256c.m165261d("keyStrength", C52594c.m165221e(oVar.toString()));
        }
        ConcurrentMapC55543x0.o oVar2 = this.f219843e;
        if (oVar2 != null) {
            bVarM165256c.m165261d("valueStrength", C52594c.m165221e(oVar2.toString()));
        }
        if (this.f219844f != null) {
            bVarM165256c.m165268k("keyEquivalence");
        }
        return bVarM165256c.toString();
    }
}
