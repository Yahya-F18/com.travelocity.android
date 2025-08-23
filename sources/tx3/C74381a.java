package tx3;

import java.util.Queue;
import sx3.InterfaceC70230a;
import sx3.InterfaceC70232c;
import ux3.C76786e;

/* compiled from: EventRecodingLogger.java */
/* renamed from: tx3.a */
/* loaded from: classes11.dex */
public class C74381a implements InterfaceC70230a {

    /* renamed from: d */
    public String f300453d;

    /* renamed from: e */
    public C76786e f300454e;

    /* renamed from: f */
    public Queue<C74384d> f300455f;

    public C74381a(C76786e c76786e, Queue<C74384d> queue) {
        this.f300454e = c76786e;
        this.f300453d = c76786e.getName();
        this.f300455f = queue;
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: a */
    public void mo219067a(String str, Object obj) {
        m234424i(EnumC74382b.WARN, str, new Object[]{obj}, null);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: b */
    public void mo219068b(String str, Object... objArr) {
        m234424i(EnumC74382b.WARN, str, objArr, null);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: c */
    public void mo219069c(String str, Object obj, Object obj2) {
        m234424i(EnumC74382b.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: d */
    public void mo219070d(String str, Throwable th4) {
        m234424i(EnumC74382b.TRACE, str, null, th4);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: e */
    public void mo219071e(String str) {
        m234424i(EnumC74382b.TRACE, str, null, null);
    }

    @Override // sx3.InterfaceC70230a
    public void error(String str) {
        m234424i(EnumC74382b.ERROR, str, null, null);
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: f */
    public boolean mo219072f() {
        return true;
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: g */
    public void mo219073g(String str, Object obj) {
        m234424i(EnumC74382b.TRACE, str, new Object[]{obj}, null);
    }

    @Override // sx3.InterfaceC70230a
    public String getName() {
        return this.f300453d;
    }

    @Override // sx3.InterfaceC70230a
    /* renamed from: h */
    public void mo219074h(String str) {
        m234424i(EnumC74382b.WARN, str, null, null);
    }

    /* renamed from: i */
    public final void m234424i(EnumC74382b enumC74382b, String str, Object[] objArr, Throwable th4) {
        m234425j(enumC74382b, null, str, objArr, th4);
    }

    /* renamed from: j */
    public final void m234425j(EnumC74382b enumC74382b, InterfaceC70232c interfaceC70232c, String str, Object[] objArr, Throwable th4) {
        C74384d c74384d = new C74384d();
        c74384d.m234435j(System.currentTimeMillis());
        c74384d.m234428c(enumC74382b);
        c74384d.m234429d(this.f300454e);
        c74384d.m234430e(this.f300453d);
        c74384d.m234431f(interfaceC70232c);
        c74384d.m234432g(str);
        c74384d.m234427b(objArr);
        c74384d.m234434i(th4);
        c74384d.m234433h(Thread.currentThread().getName());
        this.f300455f.add(c74384d);
    }

    @Override // sx3.InterfaceC70230a
    public void error(String str, Throwable th4) {
        m234424i(EnumC74382b.ERROR, str, null, th4);
    }
}
