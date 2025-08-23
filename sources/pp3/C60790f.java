package pp3;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19434l;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import up3.C76131a;
import up3.EnumC76132b;

/* compiled from: JsonTreeReader.java */
/* renamed from: pp3.f */
/* loaded from: classes10.dex */
public final class C60790f extends C76131a {

    /* renamed from: w */
    public static final Reader f241893w = new a();

    /* renamed from: x */
    public static final Object f241894x = new Object();

    /* renamed from: s */
    public Object[] f241895s;

    /* renamed from: t */
    public int f241896t;

    /* renamed from: u */
    public String[] f241897u;

    /* renamed from: v */
    public int[] f241898v;

    /* compiled from: JsonTreeReader.java */
    /* renamed from: pp3.f$a */
    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i14, int i15) {
            throw new AssertionError();
        }
    }

    /* compiled from: JsonTreeReader.java */
    /* renamed from: pp3.f$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f241899a;

        static {
            int[] iArr = new int[EnumC76132b.values().length];
            f241899a = iArr;
            try {
                iArr[EnumC76132b.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f241899a[EnumC76132b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f241899a[EnumC76132b.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f241899a[EnumC76132b.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C60790f(AbstractC19433k abstractC19433k) {
        super(f241893w);
        this.f241895s = new Object[32];
        this.f241896t = 0;
        this.f241897u = new String[32];
        this.f241898v = new int[32];
        m189869z0(abstractC19433k);
    }

    /* renamed from: v */
    private String m189854v() {
        return " at path " + getPath();
    }

    @Override // up3.C76131a
    /* renamed from: I */
    public EnumC76132b mo189855I() throws IOException {
        if (this.f241896t == 0) {
            return EnumC76132b.END_DOCUMENT;
        }
        Object objM189865t0 = m189865t0();
        if (objM189865t0 instanceof Iterator) {
            boolean z14 = this.f241895s[this.f241896t - 2] instanceof C19435m;
            Iterator it = (Iterator) objM189865t0;
            if (!it.hasNext()) {
                return z14 ? EnumC76132b.END_OBJECT : EnumC76132b.END_ARRAY;
            }
            if (z14) {
                return EnumC76132b.NAME;
            }
            m189869z0(it.next());
            return mo189855I();
        }
        if (objM189865t0 instanceof C19435m) {
            return EnumC76132b.BEGIN_OBJECT;
        }
        if (objM189865t0 instanceof C19430h) {
            return EnumC76132b.BEGIN_ARRAY;
        }
        if (objM189865t0 instanceof C19437o) {
            C19437o c19437o = (C19437o) objM189865t0;
            if (c19437o.m53981A()) {
                return EnumC76132b.STRING;
            }
            if (c19437o.m53983v()) {
                return EnumC76132b.BOOLEAN;
            }
            if (c19437o.m53984y()) {
                return EnumC76132b.NUMBER;
            }
            throw new AssertionError();
        }
        if (objM189865t0 instanceof C19434l) {
            return EnumC76132b.NULL;
        }
        if (objM189865t0 == f241894x) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objM189865t0.getClass().getName() + " is not supported");
    }

    @Override // up3.C76131a
    /* renamed from: a */
    public void mo189856a() throws IOException {
        m189862n0(EnumC76132b.BEGIN_ARRAY);
        m189869z0(((C19430h) m189865t0()).iterator());
        this.f241898v[this.f241896t - 1] = 0;
    }

    @Override // up3.C76131a
    /* renamed from: b */
    public void mo189857b() throws IOException {
        m189862n0(EnumC76132b.BEGIN_OBJECT);
        m189869z0(((C19435m) m189865t0()).m53964C().iterator());
    }

    @Override // up3.C76131a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f241895s = new Object[]{f241894x};
        this.f241896t = 1;
    }

    @Override // up3.C76131a
    /* renamed from: f */
    public void mo189858f() throws IOException {
        m189862n0(EnumC76132b.END_ARRAY);
        m189866w0();
        m189866w0();
        int i14 = this.f241896t;
        if (i14 > 0) {
            int[] iArr = this.f241898v;
            int i15 = i14 - 1;
            iArr[i15] = iArr[i15] + 1;
        }
    }

    @Override // up3.C76131a
    /* renamed from: g */
    public void mo189859g() throws IOException {
        m189862n0(EnumC76132b.END_OBJECT);
        this.f241897u[this.f241896t - 1] = null;
        m189866w0();
        m189866w0();
        int i14 = this.f241896t;
        if (i14 > 0) {
            int[] iArr = this.f241898v;
            int i15 = i14 - 1;
            iArr[i15] = iArr[i15] + 1;
        }
    }

    @Override // up3.C76131a
    public String getPath() {
        return m189860l(false);
    }

    @Override // up3.C76131a
    public boolean hasNext() throws IOException {
        EnumC76132b enumC76132bMo189855I = mo189855I();
        return (enumC76132bMo189855I == EnumC76132b.END_OBJECT || enumC76132bMo189855I == EnumC76132b.END_ARRAY || enumC76132bMo189855I == EnumC76132b.END_DOCUMENT) ? false : true;
    }

    /* renamed from: l */
    public final String m189860l(boolean z14) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append('$');
        int i14 = 0;
        while (true) {
            int i15 = this.f241896t;
            if (i14 >= i15) {
                return sb4.toString();
            }
            Object[] objArr = this.f241895s;
            Object obj = objArr[i14];
            if (obj instanceof C19430h) {
                i14++;
                if (i14 < i15 && (objArr[i14] instanceof Iterator)) {
                    int i16 = this.f241898v[i14];
                    if (z14 && i16 > 0 && (i14 == i15 - 1 || i14 == i15 - 2)) {
                        i16--;
                    }
                    sb4.append('[');
                    sb4.append(i16);
                    sb4.append(']');
                }
            } else if ((obj instanceof C19435m) && (i14 = i14 + 1) < i15 && (objArr[i14] instanceof Iterator)) {
                sb4.append('.');
                String str = this.f241897u[i14];
                if (str != null) {
                    sb4.append(str);
                }
            }
            i14++;
        }
    }

    @Override // up3.C76131a
    /* renamed from: m */
    public String mo189861m() {
        return m189860l(true);
    }

    /* renamed from: n0 */
    public final void m189862n0(EnumC76132b enumC76132b) throws IOException {
        if (mo189855I() == enumC76132b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC76132b + " but was " + mo189855I() + m189854v());
    }

    @Override // up3.C76131a
    public boolean nextBoolean() throws IOException {
        m189862n0(EnumC76132b.BOOLEAN);
        boolean zMo53945b = ((C19437o) m189866w0()).mo53945b();
        int i14 = this.f241896t;
        if (i14 > 0) {
            int[] iArr = this.f241898v;
            int i15 = i14 - 1;
            iArr[i15] = iArr[i15] + 1;
        }
        return zMo53945b;
    }

    @Override // up3.C76131a
    public double nextDouble() throws IOException {
        EnumC76132b enumC76132bMo189855I = mo189855I();
        EnumC76132b enumC76132b = EnumC76132b.NUMBER;
        if (enumC76132bMo189855I != enumC76132b && enumC76132bMo189855I != EnumC76132b.STRING) {
            throw new IllegalStateException("Expected " + enumC76132b + " but was " + enumC76132bMo189855I + m189854v());
        }
        double dM53982u = ((C19437o) m189865t0()).m53982u();
        if (!m238416r() && (Double.isNaN(dM53982u) || Double.isInfinite(dM53982u))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dM53982u);
        }
        m189866w0();
        int i14 = this.f241896t;
        if (i14 > 0) {
            int[] iArr = this.f241898v;
            int i15 = i14 - 1;
            iArr[i15] = iArr[i15] + 1;
        }
        return dM53982u;
    }

    @Override // up3.C76131a
    public int nextInt() throws IOException {
        EnumC76132b enumC76132bMo189855I = mo189855I();
        EnumC76132b enumC76132b = EnumC76132b.NUMBER;
        if (enumC76132bMo189855I != enumC76132b && enumC76132bMo189855I != EnumC76132b.STRING) {
            throw new IllegalStateException("Expected " + enumC76132b + " but was " + enumC76132bMo189855I + m189854v());
        }
        int iMo53946i = ((C19437o) m189865t0()).mo53946i();
        m189866w0();
        int i14 = this.f241896t;
        if (i14 > 0) {
            int[] iArr = this.f241898v;
            int i15 = i14 - 1;
            iArr[i15] = iArr[i15] + 1;
        }
        return iMo53946i;
    }

    @Override // up3.C76131a
    public long nextLong() throws IOException {
        EnumC76132b enumC76132bMo189855I = mo189855I();
        EnumC76132b enumC76132b = EnumC76132b.NUMBER;
        if (enumC76132bMo189855I != enumC76132b && enumC76132bMo189855I != EnumC76132b.STRING) {
            throw new IllegalStateException("Expected " + enumC76132b + " but was " + enumC76132bMo189855I + m189854v());
        }
        long jMo53947m = ((C19437o) m189865t0()).mo53947m();
        m189866w0();
        int i14 = this.f241896t;
        if (i14 > 0) {
            int[] iArr = this.f241898v;
            int i15 = i14 - 1;
            iArr[i15] = iArr[i15] + 1;
        }
        return jMo53947m;
    }

    @Override // up3.C76131a
    public String nextName() throws IOException {
        return m189864q0(false);
    }

    @Override // up3.C76131a
    public String nextString() throws IOException {
        EnumC76132b enumC76132bMo189855I = mo189855I();
        EnumC76132b enumC76132b = EnumC76132b.STRING;
        if (enumC76132bMo189855I == enumC76132b || enumC76132bMo189855I == EnumC76132b.NUMBER) {
            String strMo53949o = ((C19437o) m189866w0()).mo53949o();
            int i14 = this.f241896t;
            if (i14 > 0) {
                int[] iArr = this.f241898v;
                int i15 = i14 - 1;
                iArr[i15] = iArr[i15] + 1;
            }
            return strMo53949o;
        }
        throw new IllegalStateException("Expected " + enumC76132b + " but was " + enumC76132bMo189855I + m189854v());
    }

    /* renamed from: o0 */
    public AbstractC19433k m189863o0() throws IOException {
        EnumC76132b enumC76132bMo189855I = mo189855I();
        if (enumC76132bMo189855I != EnumC76132b.NAME && enumC76132bMo189855I != EnumC76132b.END_ARRAY && enumC76132bMo189855I != EnumC76132b.END_OBJECT && enumC76132bMo189855I != EnumC76132b.END_DOCUMENT) {
            AbstractC19433k abstractC19433k = (AbstractC19433k) m189865t0();
            skipValue();
            return abstractC19433k;
        }
        throw new IllegalStateException("Unexpected " + enumC76132bMo189855I + " when reading a JsonElement.");
    }

    /* renamed from: q0 */
    public final String m189864q0(boolean z14) throws IOException {
        m189862n0(EnumC76132b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m189865t0()).next();
        String str = (String) entry.getKey();
        this.f241897u[this.f241896t - 1] = z14 ? "<skipped>" : str;
        m189869z0(entry.getValue());
        return str;
    }

    @Override // up3.C76131a
    public void skipValue() throws IOException {
        int i14 = b.f241899a[mo189855I().ordinal()];
        if (i14 == 1) {
            m189864q0(true);
            return;
        }
        if (i14 == 2) {
            mo189858f();
            return;
        }
        if (i14 == 3) {
            mo189859g();
            return;
        }
        if (i14 != 4) {
            m189866w0();
            int i15 = this.f241896t;
            if (i15 > 0) {
                int[] iArr = this.f241898v;
                int i16 = i15 - 1;
                iArr[i16] = iArr[i16] + 1;
            }
        }
    }

    /* renamed from: t0 */
    public final Object m189865t0() {
        return this.f241895s[this.f241896t - 1];
    }

    @Override // up3.C76131a
    public String toString() {
        return C60790f.class.getSimpleName() + m189854v();
    }

    /* renamed from: w0 */
    public final Object m189866w0() {
        Object[] objArr = this.f241895s;
        int i14 = this.f241896t - 1;
        this.f241896t = i14;
        Object obj = objArr[i14];
        objArr[i14] = null;
        return obj;
    }

    @Override // up3.C76131a
    /* renamed from: y */
    public void mo189867y() throws IOException {
        m189862n0(EnumC76132b.NULL);
        m189866w0();
        int i14 = this.f241896t;
        if (i14 > 0) {
            int[] iArr = this.f241898v;
            int i15 = i14 - 1;
            iArr[i15] = iArr[i15] + 1;
        }
    }

    /* renamed from: y0 */
    public void m189868y0() throws IOException {
        m189862n0(EnumC76132b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m189865t0()).next();
        m189869z0(entry.getValue());
        m189869z0(new C19437o((String) entry.getKey()));
    }

    /* renamed from: z0 */
    public final void m189869z0(Object obj) {
        int i14 = this.f241896t;
        Object[] objArr = this.f241895s;
        if (i14 == objArr.length) {
            int i15 = i14 * 2;
            this.f241895s = Arrays.copyOf(objArr, i15);
            this.f241898v = Arrays.copyOf(this.f241898v, i15);
            this.f241897u = (String[]) Arrays.copyOf(this.f241897u, i15);
        }
        Object[] objArr2 = this.f241895s;
        int i16 = this.f241896t;
        this.f241896t = i16 + 1;
        objArr2[i16] = obj;
    }
}
