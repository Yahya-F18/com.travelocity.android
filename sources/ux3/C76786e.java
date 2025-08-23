package ux3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import sx3.InterfaceC70230a;
import tx3.C74381a;
import tx3.C74384d;
import tx3.InterfaceC74383c;

/* compiled from: SubstituteLogger.java */
/* renamed from: ux3.e */
/* loaded from: classes11.dex */
public class C76786e implements InterfaceC70230a {

    /* renamed from: d */
    public final String f311511d;

    /* renamed from: e */
    public volatile InterfaceC70230a f311512e;

    /* renamed from: f */
    public Boolean f311513f;

    /* renamed from: g */
    public Method f311514g;

    /* renamed from: h */
    public C74381a f311515h;

    /* renamed from: i */
    public Queue<C74384d> f311516i;

    /* renamed from: j */
    public final boolean f311517j;

    public C76786e(String str, Queue<C74384d> queue, boolean z14) {
        this.f311511d = str;
        this.f311516i = queue;
        this.f311517j = z14;
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: a */
    public void mo219067a(String str, Object obj) {
        m240569i().mo219067a(str, obj);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: b */
    public void mo219068b(String str, Object... objArr) {
        m240569i().mo219068b(str, objArr);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: c */
    public void mo219069c(String str, Object obj, Object obj2) {
        m240569i().mo219069c(str, obj, obj2);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: d */
    public void mo219070d(String str, Throwable th4) {
        m240569i().mo219070d(str, th4);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: e */
    public void mo219071e(String str) {
        m240569i().mo219071e(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f311511d.equals(((C76786e) obj).f311511d);
    }

    @Override // sx3.InterfaceC70230a
    public void error(String str) {
        m240569i().error(str);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: f */
    public boolean mo219072f() {
        return m240569i().mo219072f();
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: g */
    public void mo219073g(String str, Object obj) {
        m240569i().mo219073g(str, obj);
    }

    @Override // sx3.InterfaceC70230a
    public String getName() {
        return this.f311511d;
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: h */
    public void mo219074h(String str) {
        m240569i().mo219074h(str);
    }

    public int hashCode() {
        return this.f311511d.hashCode();
    }

    /* renamed from: i */
    public InterfaceC70230a m240569i() {
        return this.f311512e != null ? this.f311512e : this.f311517j ? C76783b.f311509e : m240570j();
    }

    /* renamed from: j */
    public final InterfaceC70230a m240570j() {
        if (this.f311515h == null) {
            this.f311515h = new C74381a(this, this.f311516i);
        }
        return this.f311515h;
    }

    /* renamed from: k */
    public boolean m240571k() {
        Boolean bool = this.f311513f;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f311514g = this.f311512e.getClass().getMethod("log", InterfaceC74383c.class);
            this.f311513f = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f311513f = Boolean.FALSE;
        }
        return this.f311513f.booleanValue();
    }

    /* renamed from: l */
    public boolean m240572l() {
        return this.f311512e instanceof C76783b;
    }

    /* renamed from: m */
    public boolean m240573m() {
        return this.f311512e == null;
    }

    /* renamed from: n */
    public void m240574n(InterfaceC74383c interfaceC74383c) {
        if (m240571k()) {
            try {
                this.f311514g.invoke(this.f311512e, interfaceC74383c);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    /* renamed from: o */
    public void m240575o(InterfaceC70230a interfaceC70230a) {
        this.f311512e = interfaceC70230a;
    }

    @Override // sx3.InterfaceC70230a
    public void error(String str, Throwable th4) {
        m240569i().error(str, th4);
    }
}
