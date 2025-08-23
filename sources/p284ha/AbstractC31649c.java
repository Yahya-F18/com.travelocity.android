package p284ha;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* compiled from: JsonReader.java */
/* renamed from: ha.c */
/* loaded from: classes12.dex */
public abstract class AbstractC31649c implements Closeable {

    /* renamed from: j */
    public static final String[] f118974j = new String[128];

    /* renamed from: d */
    public int f118975d;

    /* renamed from: e */
    public int[] f118976e = new int[32];

    /* renamed from: f */
    public String[] f118977f = new String[32];

    /* renamed from: g */
    public int[] f118978g = new int[32];

    /* renamed from: h */
    public boolean f118979h;

    /* renamed from: i */
    public boolean f118980i;

    /* compiled from: JsonReader.java */
    /* renamed from: ha.c$a */
    public static final class a {

        /* renamed from: a */
        public final String[] f118981a;

        /* renamed from: b */
        public final Options f118982b;

        public a(String[] strArr, Options options) {
            this.f118981a = strArr;
            this.f118982b = options;
        }

        /* renamed from: a */
        public static a m94031a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i14 = 0; i14 < strArr.length; i14++) {
                    AbstractC31649c.m94021r(buffer, strArr[i14]);
                    buffer.readByte();
                    byteStringArr[i14] = buffer.readByteString();
                }
                return new a((String[]) strArr.clone(), Options.m181085of(byteStringArr));
            } catch (IOException e14) {
                throw new AssertionError(e14);
            }
        }
    }

    /* compiled from: JsonReader.java */
    /* renamed from: ha.c$b */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i14 = 0; i14 <= 31; i14++) {
            f118974j[i14] = String.format("\\u%04x", Integer.valueOf(i14));
        }
        String[] strArr = f118974j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* renamed from: f */
    public static AbstractC31649c m94020f(BufferedSource bufferedSource) {
        return new C31651e(bufferedSource);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m94021r(okio.BufferedSink r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = p284ha.AbstractC31649c.f118974j
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.writeUtf8(r8, r4, r3)
        L2e:
            r7.writeUtf8(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.writeUtf8(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p284ha.AbstractC31649c.m94021r(okio.BufferedSink, java.lang.String):void");
    }

    /* renamed from: b */
    public abstract void mo94022b() throws IOException;

    /* renamed from: c */
    public abstract void mo94023c() throws IOException;

    /* renamed from: d */
    public abstract void mo94024d() throws IOException;

    /* renamed from: e */
    public abstract void mo94025e() throws IOException;

    /* renamed from: g */
    public abstract b mo94026g() throws IOException;

    public final String getPath() {
        return C31650d.m94033a(this.f118975d, this.f118976e, this.f118977f, this.f118978g);
    }

    /* renamed from: h */
    public final void m94027h(int i14) {
        int i15 = this.f118975d;
        int[] iArr = this.f118976e;
        if (i15 == iArr.length) {
            if (i15 == 256) {
                throw new C31647a("Nesting too deep at " + getPath());
            }
            this.f118976e = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f118977f;
            this.f118977f = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f118978g;
            this.f118978g = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f118976e;
        int i16 = this.f118975d;
        this.f118975d = i16 + 1;
        iArr3[i16] = i14;
    }

    public abstract boolean hasNext() throws IOException;

    /* renamed from: l */
    public abstract int mo94028l(a aVar) throws IOException;

    /* renamed from: m */
    public abstract void mo94029m() throws IOException;

    public abstract boolean nextBoolean() throws IOException;

    public abstract double nextDouble() throws IOException;

    public abstract int nextInt() throws IOException;

    public abstract String nextName() throws IOException;

    public abstract String nextString() throws IOException;

    /* renamed from: s */
    public final C31648b m94030s(String str) throws C31648b {
        throw new C31648b(str + " at path " + getPath());
    }

    public abstract void skipValue() throws IOException;
}
