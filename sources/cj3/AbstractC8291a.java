package cj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6658i;
import bj3.AbstractC6660k;
import bj3.InterfaceC6662m;
import fj3.C27359b;
import fj3.C27363f;
import java.io.IOException;
import java.math.BigDecimal;
import okio.Utf8;

/* compiled from: GeneratorBase.java */
/* renamed from: cj3.a */
/* loaded from: classes9.dex */
public abstract class AbstractC8291a extends AbstractC6655f {

    /* renamed from: m */
    public static final int f42523m = (AbstractC6655f.b.WRITE_NUMBERS_AS_STRINGS.m28910l() | AbstractC6655f.b.ESCAPE_NON_ASCII.m28910l()) | AbstractC6655f.b.STRICT_DUPLICATE_DETECTION.m28910l();

    /* renamed from: h */
    public AbstractC6660k f42524h;

    /* renamed from: i */
    public int f42525i;

    /* renamed from: j */
    public boolean f42526j;

    /* renamed from: k */
    public C27363f f42527k;

    /* renamed from: l */
    public boolean f42528l;

    public AbstractC8291a(int i14, AbstractC6660k abstractC6660k) {
        this.f42525i = i14;
        this.f42524h = abstractC6660k;
        this.f42527k = C27363f.m81346q(AbstractC6655f.b.STRICT_DUPLICATE_DETECTION.m28909i(i14) ? C27359b.m81324e(this) : null);
        this.f42526j = AbstractC6655f.b.WRITE_NUMBERS_AS_STRINGS.m28909i(i14);
    }

    @Override // bj3.AbstractC6655f
    @Deprecated
    /* renamed from: A */
    public AbstractC6655f mo4041A(int i14) {
        int i15 = this.f42525i ^ i14;
        this.f42525i = i14;
        if (i15 != 0) {
            mo33994z1(i14, i15);
        }
        return this;
    }

    /* renamed from: A1 */
    public final int m33991A1(int i14, int i15) throws IOException {
        if (i15 < 56320 || i15 > 57343) {
            m28888a(String.format("Incomplete surrogate pair: first char 0x%04X, second 0x%04X", Integer.valueOf(i14), Integer.valueOf(i15)));
        }
        return ((i14 - 55296) << 10) + 65536 + (i15 - Utf8.LOG_SURROGATE_HEADER);
    }

    /* renamed from: B1 */
    public abstract void mo33992B1(String str) throws IOException;

    @Override // bj3.AbstractC6655f, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42528l = true;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: i1 */
    public void mo28896i1(InterfaceC6662m interfaceC6662m) throws IOException {
        mo33992B1("write raw value");
        mo4074f1(interfaceC6662m);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: j1 */
    public void mo4079j1(String str) throws IOException {
        mo33992B1("write raw value");
        mo4076g1(str);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: l */
    public AbstractC6655f mo4082l(AbstractC6655f.b bVar) {
        int iM28910l = bVar.m28910l();
        this.f42525i &= ~iM28910l;
        if ((iM28910l & f42523m) != 0) {
            if (bVar == AbstractC6655f.b.WRITE_NUMBERS_AS_STRINGS) {
                this.f42526j = false;
                return this;
            }
            if (bVar == AbstractC6655f.b.ESCAPE_NON_ASCII) {
                mo28882I(0);
                return this;
            }
            if (bVar == AbstractC6655f.b.STRICT_DUPLICATE_DETECTION) {
                this.f42527k = this.f42527k.m81356v(null);
            }
        }
        return this;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: m */
    public int mo4083m() {
        return this.f42525i;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: r */
    public AbstractC6658i mo4092r() {
        return this.f42527k;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: v */
    public final boolean mo4097v(AbstractC6655f.b bVar) {
        return (this.f42525i & bVar.m28910l()) != 0;
    }

    @Override // bj3.AbstractC6655f
    public void writeObject(Object obj) throws IOException {
        if (obj == null) {
            mo4044C0();
            return;
        }
        AbstractC6660k abstractC6660k = this.f42524h;
        if (abstractC6660k != null) {
            abstractC6660k.mo28964a(this, obj);
        } else {
            m28892d(obj);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: y */
    public AbstractC6655f mo4099y(int i14, int i15) {
        int i16 = this.f42525i;
        int i17 = (i14 & i15) | ((~i15) & i16);
        int i18 = i16 ^ i17;
        if (i18 != 0) {
            this.f42525i = i17;
            mo33994z1(i17, i18);
        }
        return this;
    }

    /* renamed from: y1 */
    public String m33993y1(BigDecimal bigDecimal) throws IOException {
        if (!AbstractC6655f.b.WRITE_BIGDECIMAL_AS_PLAIN.m28909i(this.f42525i)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale < -9999 || iScale > 9999) {
            m28888a(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), 9999, 9999));
        }
        return bigDecimal.toPlainString();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: z */
    public void mo28906z(Object obj) {
        C27363f c27363f = this.f42527k;
        if (c27363f != null) {
            c27363f.mo4163i(obj);
        }
    }

    /* renamed from: z1 */
    public void mo33994z1(int i14, int i15) {
        if ((f42523m & i15) == 0) {
            return;
        }
        this.f42526j = AbstractC6655f.b.WRITE_NUMBERS_AS_STRINGS.m28909i(i14);
        AbstractC6655f.b bVar = AbstractC6655f.b.ESCAPE_NON_ASCII;
        if (bVar.m28909i(i15)) {
            if (bVar.m28909i(i14)) {
                mo28882I(127);
            } else {
                mo28882I(0);
            }
        }
        AbstractC6655f.b bVar2 = AbstractC6655f.b.STRICT_DUPLICATE_DETECTION;
        if (bVar2.m28909i(i15)) {
            if (!bVar2.m28909i(i14)) {
                this.f42527k = this.f42527k.m81356v(null);
            } else if (this.f42527k.m81352r() == null) {
                this.f42527k = this.f42527k.m81356v(C27359b.m81324e(this));
            }
        }
    }
}
