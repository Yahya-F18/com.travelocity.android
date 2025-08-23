package tj3;

import bj3.AbstractC6655f;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.InterfaceC34815d;
import java.io.IOException;
import sj3.AbstractC68912h;
import sj3.InterfaceC68910f;

/* compiled from: TypeSerializerBase.java */
/* renamed from: tj3.t */
/* loaded from: classes10.dex */
public abstract class AbstractC72739t extends AbstractC68912h {

    /* renamed from: a */
    public final InterfaceC68910f f293659a;

    /* renamed from: b */
    public final InterfaceC34815d f293660b;

    public AbstractC72739t(InterfaceC68910f interfaceC68910f, InterfaceC34815d interfaceC34815d) {
        this.f293659a = interfaceC68910f;
        this.f293660b = interfaceC34815d;
    }

    @Override // sj3.AbstractC68912h
    /* renamed from: b */
    public String mo215320b() {
        return null;
    }

    @Override // sj3.AbstractC68912h
    /* renamed from: g */
    public C18756c mo215325g(AbstractC6655f abstractC6655f, C18756c c18756c) throws IOException {
        m229121i(c18756c);
        return abstractC6655f.m28903w1(c18756c);
    }

    @Override // sj3.AbstractC68912h
    /* renamed from: h */
    public C18756c mo215326h(AbstractC6655f abstractC6655f, C18756c c18756c) throws IOException {
        return abstractC6655f.m28905x1(c18756c);
    }

    /* renamed from: i */
    public void m229121i(C18756c c18756c) {
        if (c18756c.f61045c == null) {
            Object obj = c18756c.f61043a;
            Class<?> cls = c18756c.f61044b;
            c18756c.f61045c = cls == null ? m229123k(obj) : m229124l(obj, cls);
        }
    }

    /* renamed from: k */
    public String m229123k(Object obj) {
        String strMo215304a = this.f293659a.mo215304a(obj);
        if (strMo215304a == null) {
            m229122j(obj);
        }
        return strMo215304a;
    }

    /* renamed from: l */
    public String m229124l(Object obj, Class<?> cls) {
        String strMo215308e = this.f293659a.mo215308e(obj, cls);
        if (strMo215308e == null) {
            m229122j(obj);
        }
        return strMo215308e;
    }

    /* renamed from: j */
    public void m229122j(Object obj) {
    }
}
