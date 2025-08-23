package hj3;

import bj3.AbstractC6655f;
import bj3.InterfaceC6661l;
import bj3.InterfaceC6662m;
import ej3.C24970k;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: DefaultPrettyPrinter.java */
/* renamed from: hj3.e */
/* loaded from: classes9.dex */
public class C32261e implements InterfaceC6661l, InterfaceC32262f<C32261e>, Serializable {

    /* renamed from: k */
    public static final C24970k f121269k = new C24970k(" ");
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public b f121270d;

    /* renamed from: e */
    public b f121271e;

    /* renamed from: f */
    public final InterfaceC6662m f121272f;

    /* renamed from: g */
    public boolean f121273g;

    /* renamed from: h */
    public transient int f121274h;

    /* renamed from: i */
    public C32270n f121275i;

    /* renamed from: j */
    public String f121276j;

    /* compiled from: DefaultPrettyPrinter.java */
    /* renamed from: hj3.e$a */
    public static class a extends c {

        /* renamed from: e */
        public static final a f121277e = new a();

        @Override // hj3.C32261e.c, hj3.C32261e.b
        /* renamed from: a */
        public void mo95551a(AbstractC6655f abstractC6655f, int i14) throws IOException {
            abstractC6655f.mo4072e1(' ');
        }

        @Override // hj3.C32261e.c, hj3.C32261e.b
        public boolean isInline() {
            return true;
        }
    }

    /* compiled from: DefaultPrettyPrinter.java */
    /* renamed from: hj3.e$b */
    public interface b {
        /* renamed from: a */
        void mo95551a(AbstractC6655f abstractC6655f, int i14) throws IOException;

        boolean isInline();
    }

    public C32261e() {
        this(f121269k);
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: a */
    public void mo28965a(AbstractC6655f abstractC6655f, int i14) throws IOException {
        if (!this.f121270d.isInline()) {
            this.f121274h--;
        }
        if (i14 > 0) {
            this.f121270d.mo95551a(abstractC6655f, this.f121274h);
        } else {
            abstractC6655f.mo4072e1(' ');
        }
        abstractC6655f.mo4072e1(']');
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: b */
    public void mo28966b(AbstractC6655f abstractC6655f) throws IOException {
        this.f121270d.mo95551a(abstractC6655f, this.f121274h);
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: c */
    public void mo28967c(AbstractC6655f abstractC6655f) throws IOException {
        if (!this.f121270d.isInline()) {
            this.f121274h++;
        }
        abstractC6655f.mo4072e1('[');
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: d */
    public void mo28968d(AbstractC6655f abstractC6655f) throws IOException {
        if (this.f121273g) {
            abstractC6655f.mo4076g1(this.f121276j);
        } else {
            abstractC6655f.mo4072e1(this.f121275i.m95566d());
        }
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: e */
    public void mo28969e(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1(this.f121275i.m95564b());
        this.f121270d.mo95551a(abstractC6655f, this.f121274h);
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: f */
    public void mo28970f(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1('{');
        if (this.f121271e.isInline()) {
            return;
        }
        this.f121274h++;
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: g */
    public void mo28971g(AbstractC6655f abstractC6655f) throws IOException {
        InterfaceC6662m interfaceC6662m = this.f121272f;
        if (interfaceC6662m != null) {
            abstractC6655f.mo4074f1(interfaceC6662m);
        }
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: i */
    public void mo28972i(AbstractC6655f abstractC6655f) throws IOException {
        this.f121271e.mo95551a(abstractC6655f, this.f121274h);
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: j */
    public void mo28973j(AbstractC6655f abstractC6655f) throws IOException {
        abstractC6655f.mo4072e1(this.f121275i.m95565c());
        this.f121271e.mo95551a(abstractC6655f, this.f121274h);
    }

    @Override // bj3.InterfaceC6661l
    /* renamed from: l */
    public void mo28974l(AbstractC6655f abstractC6655f, int i14) throws IOException {
        if (!this.f121271e.isInline()) {
            this.f121274h--;
        }
        if (i14 > 0) {
            this.f121271e.mo95551a(abstractC6655f, this.f121274h);
        } else {
            abstractC6655f.mo4072e1(' ');
        }
        abstractC6655f.mo4072e1('}');
    }

    @Override // hj3.InterfaceC32262f
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C32261e mo95552h() {
        if (getClass() == C32261e.class) {
            return new C32261e(this);
        }
        throw new IllegalStateException("Failed `createInstance()`: " + getClass().getName() + " does not override method; it has to");
    }

    /* renamed from: n */
    public C32261e m95554n(C32270n c32270n) {
        this.f121275i = c32270n;
        this.f121276j = " " + c32270n.m95566d() + " ";
        return this;
    }

    public C32261e(InterfaceC6662m interfaceC6662m) {
        this.f121270d = a.f121277e;
        this.f121271e = C32260d.f121265i;
        this.f121273g = true;
        this.f121272f = interfaceC6662m;
        m95554n(InterfaceC6661l.f35000i0);
    }

    public C32261e(C32261e c32261e) {
        this(c32261e, c32261e.f121272f);
    }

    public C32261e(C32261e c32261e, InterfaceC6662m interfaceC6662m) {
        this.f121270d = a.f121277e;
        this.f121271e = C32260d.f121265i;
        this.f121273g = true;
        this.f121270d = c32261e.f121270d;
        this.f121271e = c32261e.f121271e;
        this.f121273g = c32261e.f121273g;
        this.f121274h = c32261e.f121274h;
        this.f121275i = c32261e.f121275i;
        this.f121276j = c32261e.f121276j;
        this.f121272f = interfaceC6662m;
    }

    /* compiled from: DefaultPrettyPrinter.java */
    /* renamed from: hj3.e$c */
    public static class c implements b, Serializable {

        /* renamed from: d */
        public static final c f121278d = new c();

        @Override // hj3.C32261e.b
        public boolean isInline() {
            return true;
        }

        @Override // hj3.C32261e.b
        /* renamed from: a */
        public void mo95551a(AbstractC6655f abstractC6655f, int i14) throws IOException {
        }
    }
}
