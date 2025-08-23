package hj3;

import bj3.AbstractC6655f;
import bj3.InterfaceC6661l;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: MinimalPrettyPrinter.java */
/* renamed from: hj3.l */
/* loaded from: classes9.dex */
public class C32268l implements InterfaceC6661l, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public String f121287d;

    /* renamed from: e */
    public C32270n f121288e;

    public C32268l() {
        this(InterfaceC6661l.f35001j0.toString());
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: a */
    public void mo28965a(AbstractC6655f abstractC6655f, int i14) throws IOException {
        abstractC6655f.mo4072e1(']');
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: c */
    public void mo28967c(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1('[');
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: d */
    public void mo28968d(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1(this.f121288e.m95566d());
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: e */
    public void mo28969e(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1(this.f121288e.m95564b());
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: f */
    public void mo28970f(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1('{');
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: g */
    public void mo28971g(AbstractC6655f abstractC6655f) throws IOException {
        String str = this.f121287d;
        if (str != null) {
            abstractC6655f.mo4076g1(str);
        }
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: j */
    public void mo28973j(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1(this.f121288e.m95565c());
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: l */
    public void mo28974l(AbstractC6655f abstractC6655f, int i14) throws IOException {
        abstractC6655f.mo4072e1('}');
    }

    public C32268l(String str) {
        this.f121287d = str;
        this.f121288e = InterfaceC6661l.f35000i0;
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: b */
    public void mo28966b(AbstractC6655f abstractC6655f) throws IOException {
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: i */
    public void mo28972i(AbstractC6655f abstractC6655f) throws IOException {
    }
}
