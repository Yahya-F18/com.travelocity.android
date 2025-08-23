package yj3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import jj3.InterfaceC37005a;
import wj3.InterfaceC79581i;

/* compiled from: NumberSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.w */
/* loaded from: classes10.dex */
public class C85645w extends AbstractC85623i0<Number> implements InterfaceC79581i {

    /* renamed from: g */
    public static final C85645w f353252g = new C85645w(Number.class);

    /* renamed from: f */
    public final boolean f353253f;

    /* compiled from: NumberSerializer.java */
    /* renamed from: yj3.w$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353254a;

        static {
            int[] iArr = new int[InterfaceC1146k.c.values().length];
            f353254a = iArr;
            try {
                iArr[InterfaceC1146k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: NumberSerializer.java */
    /* renamed from: yj3.w$b */
    public static final class b extends AbstractC85635o0 {

        /* renamed from: f */
        public static final b f353255f = new b();

        public b() {
            super(BigDecimal.class);
        }

        @Override // yj3.AbstractC85635o0, ij3.AbstractC34825n
        /* renamed from: d */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Object obj) {
            return false;
        }

        @Override // yj3.AbstractC85635o0, yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            String string;
            if (abstractC6655f.mo4097v(AbstractC6655f.b.WRITE_BIGDECIMAL_AS_PLAIN)) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                if (!m269062x(abstractC6655f, bigDecimal)) {
                    abstractC34812a0.m103774t0(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(bigDecimal.scale()), 9999, 9999), new Object[0]);
                }
                string = bigDecimal.toPlainString();
            } else {
                string = obj.toString();
            }
            abstractC6655f.mo4094s1(string);
        }

        @Override // yj3.AbstractC85635o0
        /* renamed from: w */
        public String mo74359w(Object obj) {
            throw new IllegalStateException();
        }

        /* renamed from: x */
        public boolean m269062x(AbstractC6655f abstractC6655f, BigDecimal bigDecimal) throws IOException {
            int iScale = bigDecimal.scale();
            return iScale >= -9999 && iScale <= 9999;
        }
    }

    public C85645w(Class<? extends Number> cls) {
        super(cls, false);
        this.f353253f = cls == BigInteger.class;
    }

    /* renamed from: w */
    public static AbstractC34825n<?> m269060w() {
        return b.f353255f;
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c());
        return (dVarM268990q == null || a.f353254a[dVarM268990q.m3661i().ordinal()] != 1) ? this : mo104078c() == BigDecimal.class ? m269060w() : C85633n0.f353213f;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Number number, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (number instanceof BigDecimal) {
            abstractC6655f.mo4067V0((BigDecimal) number);
            return;
        }
        if (number instanceof BigInteger) {
            abstractC6655f.mo4068W0((BigInteger) number);
            return;
        }
        if (number instanceof Long) {
            abstractC6655f.mo4057L0(number.longValue());
            return;
        }
        if (number instanceof Double) {
            abstractC6655f.mo4047E0(number.doubleValue());
            return;
        }
        if (number instanceof Float) {
            abstractC6655f.mo4053J0(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            abstractC6655f.mo4055K0(number.intValue());
        } else {
            abstractC6655f.mo4060N0(number.toString());
        }
    }
}
