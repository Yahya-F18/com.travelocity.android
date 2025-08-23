package p284ha;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.msgpack.core.MessagePack;
import p284ha.AbstractC31649c;

/* compiled from: JsonUtf8Reader.java */
/* renamed from: ha.e */
/* loaded from: classes12.dex */
public final class C31651e extends AbstractC31649c {

    /* renamed from: q */
    public static final ByteString f118994q = ByteString.encodeUtf8("'\\");

    /* renamed from: r */
    public static final ByteString f118995r = ByteString.encodeUtf8("\"\\");

    /* renamed from: s */
    public static final ByteString f118996s = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: t */
    public static final ByteString f118997t = ByteString.encodeUtf8("\n\r");

    /* renamed from: u */
    public static final ByteString f118998u = ByteString.encodeUtf8("*/");

    /* renamed from: k */
    public final BufferedSource f118999k;

    /* renamed from: l */
    public final Buffer f119000l;

    /* renamed from: m */
    public int f119001m = 0;

    /* renamed from: n */
    public long f119002n;

    /* renamed from: o */
    public int f119003o;

    /* renamed from: p */
    public String f119004p;

    public C31651e(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f118999k = bufferedSource;
        this.f119000l = bufferedSource.getBufferField();
        m94027h(6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f119000l.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f118999k.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        m94044v();
        r3 = r6.f119000l.getByte(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f119000l.readByte();
        r6.f119000l.readByte();
        m94042i0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f119000l.readByte();
        r6.f119000l.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (m94041c0() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw m94030s("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        m94044v();
        m94042i0();
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m94034A(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            okio.BufferedSource r2 = r6.f118999k
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            okio.Buffer r2 = r6.f119000l
            long r4 = (long) r1
            byte r2 = r2.getByte(r4)
            r4 = 10
            if (r2 == r4) goto L7e
            r4 = 32
            if (r2 == r4) goto L7e
            r4 = 13
            if (r2 == r4) goto L7e
            r4 = 9
            if (r2 != r4) goto L25
            goto L7e
        L25:
            okio.Buffer r3 = r6.f119000l
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            okio.BufferedSource r3 = r6.f118999k
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            goto L7d
        L3a:
            r6.m94044v()
            okio.Buffer r3 = r6.f119000l
            r4 = 1
            byte r3 = r3.getByte(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            goto L7d
        L4c:
            okio.Buffer r1 = r6.f119000l
            r1.readByte()
            okio.Buffer r1 = r6.f119000l
            r1.readByte()
            r6.m94042i0()
            goto L1
        L5a:
            okio.Buffer r1 = r6.f119000l
            r1.readByte()
            okio.Buffer r1 = r6.f119000l
            r1.readByte()
            boolean r1 = r6.m94041c0()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            ha.b r6 = r6.m94030s(r7)
            throw r6
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.m94044v()
            r6.m94042i0()
            goto L1
        L7d:
            return r2
        L7e:
            r1 = r3
            goto L2
        L80:
            if (r7 != 0) goto L84
            r6 = -1
            return r6
        L84:
            java.io.EOFException r6 = new java.io.EOFException
            java.lang.String r7 = "End of input"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p284ha.C31651e.m94034A(boolean):int");
    }

    /* renamed from: I */
    public final String m94035I(ByteString byteString) throws IOException {
        StringBuilder sb4 = null;
        while (true) {
            long jIndexOfElement = this.f118999k.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m94030s("Unterminated string");
            }
            if (this.f119000l.getByte(jIndexOfElement) != 92) {
                if (sb4 == null) {
                    String utf8 = this.f119000l.readUtf8(jIndexOfElement);
                    this.f119000l.readByte();
                    return utf8;
                }
                sb4.append(this.f119000l.readUtf8(jIndexOfElement));
                this.f119000l.readByte();
                return sb4.toString();
            }
            if (sb4 == null) {
                sb4 = new StringBuilder();
            }
            sb4.append(this.f119000l.readUtf8(jIndexOfElement));
            this.f119000l.readByte();
            sb4.append(m94039Y());
        }
    }

    /* renamed from: J */
    public final String m94036J() throws IOException {
        long jIndexOfElement = this.f118999k.indexOfElement(f118996s);
        Buffer buffer = this.f119000l;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    /* renamed from: O */
    public final int m94037O() throws IOException {
        String str;
        String str2;
        int i14;
        byte b14 = this.f119000l.getByte(0L);
        if (b14 == 116 || b14 == 84) {
            str = InterfaceC20301b.a.f69438p;
            str2 = "TRUE";
            i14 = 5;
        } else if (b14 == 102 || b14 == 70) {
            str = "false";
            str2 = "FALSE";
            i14 = 6;
        } else {
            if (b14 != 110 && b14 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i14 = 7;
        }
        int length = str.length();
        int i15 = 1;
        while (i15 < length) {
            int i16 = i15 + 1;
            if (!this.f118999k.request(i16)) {
                return 0;
            }
            byte b15 = this.f119000l.getByte(i15);
            if (b15 != str.charAt(i15) && b15 != str2.charAt(i15)) {
                return 0;
            }
            i15 = i16;
        }
        if (this.f118999k.request(length + 1) && m94047z(this.f119000l.getByte(length))) {
            return 0;
        }
        this.f119000l.skip(length);
        this.f119001m = i14;
        return i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (m94047z(r1) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (r6 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r7 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        if (r10 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
    
        if (r8 != r16) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009b, code lost:
    
        if (r10 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009d, code lost:
    
        if (r10 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
    
        r19.f119002n = r8;
        r19.f119000l.skip(r5);
        r19.f119001m = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
    
        if (r6 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r6 == 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b3, code lost:
    
        if (r6 != 7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b6, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b7, code lost:
    
        r19.f119003o = r5;
        r19.f119001m = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bd, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00be, code lost:
    
        return 0;
     */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m94038Q() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p284ha.C31651e.m94038Q():int");
    }

    /* renamed from: Y */
    public final char m94039Y() throws IOException {
        int i14;
        if (!this.f118999k.request(1L)) {
            throw m94030s("Unterminated escape sequence");
        }
        byte b14 = this.f119000l.readByte();
        if (b14 == 10 || b14 == 34 || b14 == 39 || b14 == 47 || b14 == 92) {
            return (char) b14;
        }
        if (b14 == 98) {
            return '\b';
        }
        if (b14 == 102) {
            return '\f';
        }
        if (b14 == 110) {
            return '\n';
        }
        if (b14 == 114) {
            return '\r';
        }
        if (b14 == 116) {
            return '\t';
        }
        if (b14 != 117) {
            if (this.f118979h) {
                return (char) b14;
            }
            throw m94030s("Invalid escape sequence: \\" + ((char) b14));
        }
        if (!this.f118999k.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c14 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            byte b15 = this.f119000l.getByte(i15);
            char c15 = (char) (c14 << 4);
            if (b15 >= 48 && b15 <= 57) {
                i14 = b15 + MessagePack.Code.INT8;
            } else if (b15 >= 97 && b15 <= 102) {
                i14 = b15 - 87;
            } else {
                if (b15 < 65 || b15 > 70) {
                    throw m94030s("\\u" + this.f119000l.readUtf8(4L));
                }
                i14 = b15 + MessagePack.Code.EXT32;
            }
            c14 = (char) (c15 + i14);
        }
        this.f119000l.skip(4L);
        return c14;
    }

    /* renamed from: Z */
    public final void m94040Z(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f118999k.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m94030s("Unterminated string");
            }
            if (this.f119000l.getByte(jIndexOfElement) != 92) {
                this.f119000l.skip(jIndexOfElement + 1);
                return;
            } else {
                this.f119000l.skip(jIndexOfElement + 1);
                m94039Y();
            }
        }
    }

    @Override // p284ha.AbstractC31649c
    /* renamed from: b */
    public void mo94022b() throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 3) {
            m94027h(1);
            this.f118978g[this.f118975d - 1] = 0;
            this.f119001m = 0;
        } else {
            throw new C31647a("Expected BEGIN_ARRAY but was " + mo94026g() + " at path " + getPath());
        }
    }

    @Override // p284ha.AbstractC31649c
    /* renamed from: c */
    public void mo94023c() throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 1) {
            m94027h(3);
            this.f119001m = 0;
            return;
        }
        throw new C31647a("Expected BEGIN_OBJECT but was " + mo94026g() + " at path " + getPath());
    }

    /* renamed from: c0 */
    public final boolean m94041c0() throws IOException {
        long jIndexOf = this.f118999k.indexOf(f118998u);
        boolean z14 = jIndexOf != -1;
        Buffer buffer = this.f119000l;
        buffer.skip(z14 ? jIndexOf + r1.size() : buffer.size());
        return z14;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f119001m = 0;
        this.f118976e[0] = 8;
        this.f118975d = 1;
        this.f119000l.clear();
        this.f118999k.close();
    }

    @Override // p284ha.AbstractC31649c
    /* renamed from: d */
    public void mo94024d() throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x != 4) {
            throw new C31647a("Expected END_ARRAY but was " + mo94026g() + " at path " + getPath());
        }
        int i14 = this.f118975d;
        this.f118975d = i14 - 1;
        int[] iArr = this.f118978g;
        int i15 = i14 - 2;
        iArr[i15] = iArr[i15] + 1;
        this.f119001m = 0;
    }

    @Override // p284ha.AbstractC31649c
    /* renamed from: e */
    public void mo94025e() throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x != 2) {
            throw new C31647a("Expected END_OBJECT but was " + mo94026g() + " at path " + getPath());
        }
        int i14 = this.f118975d;
        int i15 = i14 - 1;
        this.f118975d = i15;
        this.f118977f[i15] = null;
        int[] iArr = this.f118978g;
        int i16 = i14 - 2;
        iArr[i16] = iArr[i16] + 1;
        this.f119001m = 0;
    }

    @Override // p284ha.AbstractC31649c
    /* renamed from: g */
    public AbstractC31649c.b mo94026g() throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        switch (iM94045x) {
            case 1:
                return AbstractC31649c.b.BEGIN_OBJECT;
            case 2:
                return AbstractC31649c.b.END_OBJECT;
            case 3:
                return AbstractC31649c.b.BEGIN_ARRAY;
            case 4:
                return AbstractC31649c.b.END_ARRAY;
            case 5:
            case 6:
                return AbstractC31649c.b.BOOLEAN;
            case 7:
                return AbstractC31649c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return AbstractC31649c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return AbstractC31649c.b.NAME;
            case 16:
            case 17:
                return AbstractC31649c.b.NUMBER;
            case 18:
                return AbstractC31649c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // p284ha.AbstractC31649c
    public boolean hasNext() throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        return (iM94045x == 2 || iM94045x == 4 || iM94045x == 18) ? false : true;
    }

    /* renamed from: i0 */
    public final void m94042i0() throws IOException {
        long jIndexOfElement = this.f118999k.indexOfElement(f118997t);
        Buffer buffer = this.f119000l;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    /* renamed from: k0 */
    public final void m94043k0() throws IOException {
        long jIndexOfElement = this.f118999k.indexOfElement(f118996s);
        Buffer buffer = this.f119000l;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    @Override // p284ha.AbstractC31649c
    /* renamed from: l */
    public int mo94028l(AbstractC31649c.a aVar) throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x < 12 || iM94045x > 15) {
            return -1;
        }
        if (iM94045x == 15) {
            return m94046y(this.f119004p, aVar);
        }
        int iSelect = this.f118999k.select(aVar.f118982b);
        if (iSelect != -1) {
            this.f119001m = 0;
            this.f118977f[this.f118975d - 1] = aVar.f118981a[iSelect];
            return iSelect;
        }
        String str = this.f118977f[this.f118975d - 1];
        String strNextName = nextName();
        int iM94046y = m94046y(strNextName, aVar);
        if (iM94046y == -1) {
            this.f119001m = 15;
            this.f119004p = strNextName;
            this.f118977f[this.f118975d - 1] = str;
        }
        return iM94046y;
    }

    @Override // p284ha.AbstractC31649c
    /* renamed from: m */
    public void mo94029m() throws IOException {
        if (this.f118980i) {
            throw new C31647a("Cannot skip unexpected " + mo94026g() + " at " + getPath());
        }
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 14) {
            m94043k0();
        } else if (iM94045x == 13) {
            m94040Z(f118995r);
        } else if (iM94045x == 12) {
            m94040Z(f118994q);
        } else if (iM94045x != 15) {
            throw new C31647a("Expected a name but was " + mo94026g() + " at path " + getPath());
        }
        this.f119001m = 0;
        this.f118977f[this.f118975d - 1] = "null";
    }

    @Override // p284ha.AbstractC31649c
    public boolean nextBoolean() throws IOException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 5) {
            this.f119001m = 0;
            int[] iArr = this.f118978g;
            int i14 = this.f118975d - 1;
            iArr[i14] = iArr[i14] + 1;
            return true;
        }
        if (iM94045x == 6) {
            this.f119001m = 0;
            int[] iArr2 = this.f118978g;
            int i15 = this.f118975d - 1;
            iArr2[i15] = iArr2[i15] + 1;
            return false;
        }
        throw new C31647a("Expected a boolean but was " + mo94026g() + " at path " + getPath());
    }

    @Override // p284ha.AbstractC31649c
    public double nextDouble() throws IOException, NumberFormatException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 16) {
            this.f119001m = 0;
            int[] iArr = this.f118978g;
            int i14 = this.f118975d - 1;
            iArr[i14] = iArr[i14] + 1;
            return this.f119002n;
        }
        if (iM94045x == 17) {
            this.f119004p = this.f119000l.readUtf8(this.f119003o);
        } else if (iM94045x == 9) {
            this.f119004p = m94035I(f118995r);
        } else if (iM94045x == 8) {
            this.f119004p = m94035I(f118994q);
        } else if (iM94045x == 10) {
            this.f119004p = m94036J();
        } else if (iM94045x != 11) {
            throw new C31647a("Expected a double but was " + mo94026g() + " at path " + getPath());
        }
        this.f119001m = 11;
        try {
            double d14 = Double.parseDouble(this.f119004p);
            if (this.f118979h || !(Double.isNaN(d14) || Double.isInfinite(d14))) {
                this.f119004p = null;
                this.f119001m = 0;
                int[] iArr2 = this.f118978g;
                int i15 = this.f118975d - 1;
                iArr2[i15] = iArr2[i15] + 1;
                return d14;
            }
            throw new C31648b("JSON forbids NaN and infinities: " + d14 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new C31647a("Expected a double but was " + this.f119004p + " at path " + getPath());
        }
    }

    @Override // p284ha.AbstractC31649c
    public int nextInt() throws IOException, NumberFormatException {
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 16) {
            long j14 = this.f119002n;
            int i14 = (int) j14;
            if (j14 == i14) {
                this.f119001m = 0;
                int[] iArr = this.f118978g;
                int i15 = this.f118975d - 1;
                iArr[i15] = iArr[i15] + 1;
                return i14;
            }
            throw new C31647a("Expected an int but was " + this.f119002n + " at path " + getPath());
        }
        if (iM94045x == 17) {
            this.f119004p = this.f119000l.readUtf8(this.f119003o);
        } else if (iM94045x == 9 || iM94045x == 8) {
            String strM94035I = iM94045x == 9 ? m94035I(f118995r) : m94035I(f118994q);
            this.f119004p = strM94035I;
            try {
                int i16 = Integer.parseInt(strM94035I);
                this.f119001m = 0;
                int[] iArr2 = this.f118978g;
                int i17 = this.f118975d - 1;
                iArr2[i17] = iArr2[i17] + 1;
                return i16;
            } catch (NumberFormatException unused) {
            }
        } else if (iM94045x != 11) {
            throw new C31647a("Expected an int but was " + mo94026g() + " at path " + getPath());
        }
        this.f119001m = 11;
        try {
            double d14 = Double.parseDouble(this.f119004p);
            int i18 = (int) d14;
            if (i18 == d14) {
                this.f119004p = null;
                this.f119001m = 0;
                int[] iArr3 = this.f118978g;
                int i19 = this.f118975d - 1;
                iArr3[i19] = iArr3[i19] + 1;
                return i18;
            }
            throw new C31647a("Expected an int but was " + this.f119004p + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new C31647a("Expected an int but was " + this.f119004p + " at path " + getPath());
        }
    }

    @Override // p284ha.AbstractC31649c
    public String nextName() throws IOException {
        String strM94035I;
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 14) {
            strM94035I = m94036J();
        } else if (iM94045x == 13) {
            strM94035I = m94035I(f118995r);
        } else if (iM94045x == 12) {
            strM94035I = m94035I(f118994q);
        } else {
            if (iM94045x != 15) {
                throw new C31647a("Expected a name but was " + mo94026g() + " at path " + getPath());
            }
            strM94035I = this.f119004p;
        }
        this.f119001m = 0;
        this.f118977f[this.f118975d - 1] = strM94035I;
        return strM94035I;
    }

    @Override // p284ha.AbstractC31649c
    public String nextString() throws IOException {
        String utf8;
        int iM94045x = this.f119001m;
        if (iM94045x == 0) {
            iM94045x = m94045x();
        }
        if (iM94045x == 10) {
            utf8 = m94036J();
        } else if (iM94045x == 9) {
            utf8 = m94035I(f118995r);
        } else if (iM94045x == 8) {
            utf8 = m94035I(f118994q);
        } else if (iM94045x == 11) {
            utf8 = this.f119004p;
            this.f119004p = null;
        } else if (iM94045x == 16) {
            utf8 = Long.toString(this.f119002n);
        } else {
            if (iM94045x != 17) {
                throw new C31647a("Expected a string but was " + mo94026g() + " at path " + getPath());
            }
            utf8 = this.f119000l.readUtf8(this.f119003o);
        }
        this.f119001m = 0;
        int[] iArr = this.f118978g;
        int i14 = this.f118975d - 1;
        iArr[i14] = iArr[i14] + 1;
        return utf8;
    }

    @Override // p284ha.AbstractC31649c
    public void skipValue() throws IOException {
        if (this.f118980i) {
            throw new C31647a("Cannot skip unexpected " + mo94026g() + " at " + getPath());
        }
        int i14 = 0;
        do {
            int iM94045x = this.f119001m;
            if (iM94045x == 0) {
                iM94045x = m94045x();
            }
            if (iM94045x == 3) {
                m94027h(1);
            } else if (iM94045x == 1) {
                m94027h(3);
            } else {
                if (iM94045x == 4) {
                    i14--;
                    if (i14 < 0) {
                        throw new C31647a("Expected a value but was " + mo94026g() + " at path " + getPath());
                    }
                    this.f118975d--;
                } else if (iM94045x == 2) {
                    i14--;
                    if (i14 < 0) {
                        throw new C31647a("Expected a value but was " + mo94026g() + " at path " + getPath());
                    }
                    this.f118975d--;
                } else if (iM94045x == 14 || iM94045x == 10) {
                    m94043k0();
                } else if (iM94045x == 9 || iM94045x == 13) {
                    m94040Z(f118995r);
                } else if (iM94045x == 8 || iM94045x == 12) {
                    m94040Z(f118994q);
                } else if (iM94045x == 17) {
                    this.f119000l.skip(this.f119003o);
                } else if (iM94045x == 18) {
                    throw new C31647a("Expected a value but was " + mo94026g() + " at path " + getPath());
                }
                this.f119001m = 0;
            }
            i14++;
            this.f119001m = 0;
        } while (i14 != 0);
        int[] iArr = this.f118978g;
        int i15 = this.f118975d;
        int i16 = i15 - 1;
        iArr[i16] = iArr[i16] + 1;
        this.f118977f[i15 - 1] = "null";
    }

    public String toString() {
        return "JsonReader(" + this.f118999k + ")";
    }

    /* renamed from: v */
    public final void m94044v() throws IOException {
        if (!this.f118979h) {
            throw m94030s("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: x */
    public final int m94045x() throws IOException {
        int[] iArr = this.f118976e;
        int i14 = this.f118975d;
        int i15 = iArr[i14 - 1];
        if (i15 == 1) {
            iArr[i14 - 1] = 2;
        } else if (i15 == 2) {
            int iM94034A = m94034A(true);
            this.f119000l.readByte();
            if (iM94034A != 44) {
                if (iM94034A != 59) {
                    if (iM94034A != 93) {
                        throw m94030s("Unterminated array");
                    }
                    this.f119001m = 4;
                    return 4;
                }
                m94044v();
            }
        } else {
            if (i15 == 3 || i15 == 5) {
                iArr[i14 - 1] = 4;
                if (i15 == 5) {
                    int iM94034A2 = m94034A(true);
                    this.f119000l.readByte();
                    if (iM94034A2 != 44) {
                        if (iM94034A2 != 59) {
                            if (iM94034A2 != 125) {
                                throw m94030s("Unterminated object");
                            }
                            this.f119001m = 2;
                            return 2;
                        }
                        m94044v();
                    }
                }
                int iM94034A3 = m94034A(true);
                if (iM94034A3 == 34) {
                    this.f119000l.readByte();
                    this.f119001m = 13;
                    return 13;
                }
                if (iM94034A3 == 39) {
                    this.f119000l.readByte();
                    m94044v();
                    this.f119001m = 12;
                    return 12;
                }
                if (iM94034A3 != 125) {
                    m94044v();
                    if (!m94047z((char) iM94034A3)) {
                        throw m94030s("Expected name");
                    }
                    this.f119001m = 14;
                    return 14;
                }
                if (i15 == 5) {
                    throw m94030s("Expected name");
                }
                this.f119000l.readByte();
                this.f119001m = 2;
                return 2;
            }
            if (i15 == 4) {
                iArr[i14 - 1] = 5;
                int iM94034A4 = m94034A(true);
                this.f119000l.readByte();
                if (iM94034A4 != 58) {
                    if (iM94034A4 != 61) {
                        throw m94030s("Expected ':'");
                    }
                    m94044v();
                    if (this.f118999k.request(1L) && this.f119000l.getByte(0L) == 62) {
                        this.f119000l.readByte();
                    }
                }
            } else if (i15 == 6) {
                iArr[i14 - 1] = 7;
            } else if (i15 == 7) {
                if (m94034A(false) == -1) {
                    this.f119001m = 18;
                    return 18;
                }
                m94044v();
            } else if (i15 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM94034A5 = m94034A(true);
        if (iM94034A5 == 34) {
            this.f119000l.readByte();
            this.f119001m = 9;
            return 9;
        }
        if (iM94034A5 == 39) {
            m94044v();
            this.f119000l.readByte();
            this.f119001m = 8;
            return 8;
        }
        if (iM94034A5 != 44 && iM94034A5 != 59) {
            if (iM94034A5 == 91) {
                this.f119000l.readByte();
                this.f119001m = 3;
                return 3;
            }
            if (iM94034A5 != 93) {
                if (iM94034A5 == 123) {
                    this.f119000l.readByte();
                    this.f119001m = 1;
                    return 1;
                }
                int iM94037O = m94037O();
                if (iM94037O != 0) {
                    return iM94037O;
                }
                int iM94038Q = m94038Q();
                if (iM94038Q != 0) {
                    return iM94038Q;
                }
                if (!m94047z(this.f119000l.getByte(0L))) {
                    throw m94030s("Expected value");
                }
                m94044v();
                this.f119001m = 10;
                return 10;
            }
            if (i15 == 1) {
                this.f119000l.readByte();
                this.f119001m = 4;
                return 4;
            }
        }
        if (i15 != 1 && i15 != 2) {
            throw m94030s("Unexpected value");
        }
        m94044v();
        this.f119001m = 7;
        return 7;
    }

    /* renamed from: y */
    public final int m94046y(String str, AbstractC31649c.a aVar) {
        int length = aVar.f118981a.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (str.equals(aVar.f118981a[i14])) {
                this.f119001m = 0;
                this.f118977f[this.f118975d - 1] = str;
                return i14;
            }
        }
        return -1;
    }

    /* renamed from: z */
    public final boolean m94047z(int i14) throws IOException {
        if (i14 == 9 || i14 == 10 || i14 == 12 || i14 == 13 || i14 == 32) {
            return false;
        }
        if (i14 != 35) {
            if (i14 == 44) {
                return false;
            }
            if (i14 != 47 && i14 != 61) {
                if (i14 == 123 || i14 == 125 || i14 == 58) {
                    return false;
                }
                if (i14 != 59) {
                    switch (i14) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m94044v();
        return false;
    }
}
