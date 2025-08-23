package pp3;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19434l;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import up3.C76133c;

/* compiled from: JsonTreeWriter.java */
/* renamed from: pp3.g */
/* loaded from: classes10.dex */
public final class C60791g extends C76133c {

    /* renamed from: s */
    public static final Writer f241900s = new a();

    /* renamed from: t */
    public static final C19437o f241901t = new C19437o("closed");

    /* renamed from: p */
    public final List<AbstractC19433k> f241902p;

    /* renamed from: q */
    public String f241903q;

    /* renamed from: r */
    public AbstractC19433k f241904r;

    /* compiled from: JsonTreeWriter.java */
    /* renamed from: pp3.g$a */
    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i14, int i15) {
            throw new AssertionError();
        }
    }

    public C60791g() {
        super(f241900s);
        this.f241902p = new ArrayList();
        this.f241904r = C19434l.f64291d;
    }

    @Override // up3.C76133c
    /* renamed from: c */
    public C76133c mo189870c() throws IOException {
        C19430h c19430h = new C19430h();
        m189883w0(c19430h);
        this.f241902p.add(c19430h);
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: c0 */
    public C76133c mo189871c0(double d14) throws IOException {
        if (m238434m() || !(Double.isNaN(d14) || Double.isInfinite(d14))) {
            m189883w0(new C19437o(Double.valueOf(d14)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d14);
    }

    @Override // up3.C76133c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f241902p.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f241902p.add(f241901t);
    }

    @Override // up3.C76133c
    /* renamed from: d */
    public C76133c mo189872d() throws IOException {
        C19435m c19435m = new C19435m();
        m189883w0(c19435m);
        this.f241902p.add(c19435m);
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: f */
    public C76133c mo189873f() throws IOException {
        if (this.f241902p.isEmpty() || this.f241903q != null) {
            throw new IllegalStateException();
        }
        if (!(m189882t0() instanceof C19430h)) {
            throw new IllegalStateException();
        }
        this.f241902p.remove(r0.size() - 1);
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: g */
    public C76133c mo189874g() throws IOException {
        if (this.f241902p.isEmpty() || this.f241903q != null) {
            throw new IllegalStateException();
        }
        if (!(m189882t0() instanceof C19435m)) {
            throw new IllegalStateException();
        }
        this.f241902p.remove(r0.size() - 1);
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: i0 */
    public C76133c mo189875i0(long j14) throws IOException {
        m189883w0(new C19437o(Long.valueOf(j14)));
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: k0 */
    public C76133c mo189876k0(Boolean bool) throws IOException {
        if (bool == null) {
            return mo189884x();
        }
        m189883w0(new C19437o(bool));
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: l0 */
    public C76133c mo189877l0(Number number) throws IOException {
        if (number == null) {
            return mo189884x();
        }
        if (!m238434m()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m189883w0(new C19437o(number));
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: m0 */
    public C76133c mo189878m0(String str) throws IOException {
        if (str == null) {
            return mo189884x();
        }
        m189883w0(new C19437o(str));
        return this;
    }

    @Override // up3.C76133c
    /* renamed from: n0 */
    public C76133c mo189879n0(boolean z14) throws IOException {
        m189883w0(new C19437o(Boolean.valueOf(z14)));
        return this;
    }

    /* renamed from: q0 */
    public AbstractC19433k m189880q0() {
        if (this.f241902p.isEmpty()) {
            return this.f241904r;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f241902p);
    }

    @Override // up3.C76133c
    /* renamed from: s */
    public C76133c mo189881s(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.f241902p.isEmpty() || this.f241903q != null) {
            throw new IllegalStateException();
        }
        if (!(m189882t0() instanceof C19435m)) {
            throw new IllegalStateException();
        }
        this.f241903q = str;
        return this;
    }

    /* renamed from: t0 */
    public final AbstractC19433k m189882t0() {
        return this.f241902p.get(r1.size() - 1);
    }

    /* renamed from: w0 */
    public final void m189883w0(AbstractC19433k abstractC19433k) {
        if (this.f241903q != null) {
            if (!abstractC19433k.m53959q() || m238432h()) {
                ((C19435m) m189882t0()).m53972u(this.f241903q, abstractC19433k);
            }
            this.f241903q = null;
            return;
        }
        if (this.f241902p.isEmpty()) {
            this.f241904r = abstractC19433k;
            return;
        }
        AbstractC19433k abstractC19433kM189882t0 = m189882t0();
        if (!(abstractC19433kM189882t0 instanceof C19430h)) {
            throw new IllegalStateException();
        }
        ((C19430h) abstractC19433kM189882t0).m53950u(abstractC19433k);
    }

    @Override // up3.C76133c
    /* renamed from: x */
    public C76133c mo189884x() throws IOException {
        m189883w0(C19434l.f64291d);
        return this;
    }

    @Override // up3.C76133c, java.io.Flushable
    public void flush() throws IOException {
    }
}
