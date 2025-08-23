package xj3;

import ak3.AbstractC1272q;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import java.io.IOException;
import java.util.Set;
import sj3.AbstractC68912h;
import wj3.C79575c;
import yj3.AbstractC85612d;

/* compiled from: BeanAsArraySerializer.java */
/* renamed from: xj3.b */
/* loaded from: classes10.dex */
public class C83048b extends AbstractC85612d {
    private static final long serialVersionUID = 1;

    /* renamed from: p */
    public final AbstractC85612d f342722p;

    public C83048b(AbstractC85612d abstractC85612d) {
        super(abstractC85612d, (C83055i) null);
        this.f342722p = abstractC85612d;
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: G */
    public AbstractC85612d mo250819G(Object obj) {
        return new C83048b(this, this.f353184l, obj);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: H */
    public AbstractC85612d mo250820H(C83055i c83055i) {
        return this.f342722p.mo250820H(c83055i);
    }

    /* renamed from: J */
    public final boolean m262205J(AbstractC34812a0 abstractC34812a0) {
        return ((this.f353180h == null || abstractC34812a0.m103747X() == null) ? this.f353179g : this.f353180h).length == 1;
    }

    /* renamed from: K */
    public final void m262206K(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        C79575c[] c79575cArr = (this.f353180h == null || abstractC34812a0.m103747X() == null) ? this.f353179g : this.f353180h;
        int i14 = 0;
        try {
            int length = c79575cArr.length;
            while (i14 < length) {
                C79575c c79575c = c79575cArr[i14];
                if (c79575c == null) {
                    abstractC6655f.mo4044C0();
                } else {
                    c79575c.mo250811v(obj, abstractC6655f, abstractC34812a0);
                }
                i14++;
            }
        } catch (Exception e14) {
            m268995v(abstractC34812a0, e14, obj, c79575cArr[i14].getName());
        } catch (StackOverflowError e15) {
            JsonMappingException jsonMappingExceptionM49474i = JsonMappingException.m49474i(abstractC6655f, "Infinite recursion (StackOverflowError)", e15);
            jsonMappingExceptionM49474i.mo49472e(obj, c79575cArr[i14].getName());
            throw jsonMappingExceptionM49474i;
        }
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public C83048b mo250818F(Set<String> set, Set<String> set2) {
        return new C83048b(this, set, set2);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: e */
    public boolean mo104080e() {
        return false;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public final void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) && m262205J(abstractC34812a0)) {
            m262206K(obj, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4084m1(obj);
        m262206K(obj, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85612d, ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (this.f353184l != null) {
            m268933x(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
            return;
        }
        C18756c c18756cM268935z = m268935z(abstractC68912h, obj, EnumC6659j.START_ARRAY);
        abstractC68912h.mo215325g(abstractC6655f, c18756cM268935z);
        abstractC6655f.mo28906z(obj);
        m262206K(obj, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cM268935z);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: h */
    public AbstractC34825n<Object> mo104081h(AbstractC1272q abstractC1272q) {
        return this.f342722p.mo104081h(abstractC1272q);
    }

    public String toString() {
        return "BeanAsArraySerializer for " + mo104078c().getName();
    }

    public C83048b(AbstractC85612d abstractC85612d, Set<String> set, Set<String> set2) {
        super(abstractC85612d, set, set2);
        this.f342722p = abstractC85612d;
    }

    public C83048b(AbstractC85612d abstractC85612d, C83055i c83055i, Object obj) {
        super(abstractC85612d, c83055i, obj);
        this.f342722p = abstractC85612d;
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: A */
    public AbstractC85612d mo250817A() {
        return this;
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: I */
    public AbstractC85612d mo250821I(C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        return this;
    }
}
