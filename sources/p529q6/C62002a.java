package p529q6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import java.io.IOException;
import java.util.ArrayDeque;
import p037b6.InterfaceC6093r;

/* compiled from: DefaultEbmlReader.java */
/* renamed from: q6.a */
/* loaded from: classes12.dex */
public final class C62002a implements InterfaceC62004c {

    /* renamed from: a */
    public final byte[] f246442a = new byte[8];

    /* renamed from: b */
    public final ArrayDeque<b> f246443b = new ArrayDeque<>();

    /* renamed from: c */
    public final C62008g f246444c = new C62008g();

    /* renamed from: d */
    public InterfaceC62003b f246445d;

    /* renamed from: e */
    public int f246446e;

    /* renamed from: f */
    public int f246447f;

    /* renamed from: g */
    public long f246448g;

    /* compiled from: DefaultEbmlReader.java */
    /* renamed from: q6.a$b */
    public static final class b {

        /* renamed from: a */
        public final int f246449a;

        /* renamed from: b */
        public final long f246450b;

        public b(int i14, long j14) {
            this.f246449a = i14;
            this.f246450b = j14;
        }
    }

    /* renamed from: f */
    public static String m193307f(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        if (i14 == 0) {
            return "";
        }
        byte[] bArr = new byte[i14];
        interfaceC6093r.readFully(bArr, 0, i14);
        while (i14 > 0 && bArr[i14 - 1] == 0) {
            i14--;
        }
        return new String(bArr, 0, i14);
    }

    @Override // p529q6.InterfaceC62004c
    /* renamed from: a */
    public boolean mo193308a(InterfaceC6093r interfaceC6093r) throws IOException {
        C4176a.m19078i(this.f246445d);
        while (true) {
            b bVarPeek = this.f246443b.peek();
            if (bVarPeek != null && interfaceC6093r.getPosition() >= bVarPeek.f246450b) {
                this.f246445d.mo193315a(this.f246443b.pop().f246449a);
                return true;
            }
            if (this.f246446e == 0) {
                long jM193376d = this.f246444c.m193376d(interfaceC6093r, true, false, 4);
                if (jM193376d == -2) {
                    jM193376d = m193310c(interfaceC6093r);
                }
                if (jM193376d == -1) {
                    return false;
                }
                this.f246447f = (int) jM193376d;
                this.f246446e = 1;
            }
            if (this.f246446e == 1) {
                this.f246448g = this.f246444c.m193376d(interfaceC6093r, false, true, 8);
                this.f246446e = 2;
            }
            int iMo193321g = this.f246445d.mo193321g(this.f246447f);
            if (iMo193321g != 0) {
                if (iMo193321g == 1) {
                    long position = interfaceC6093r.getPosition();
                    this.f246443b.push(new b(this.f246447f, this.f246448g + position));
                    this.f246445d.mo193320f(this.f246447f, position, this.f246448g);
                    this.f246446e = 0;
                    return true;
                }
                if (iMo193321g == 2) {
                    long j14 = this.f246448g;
                    if (j14 <= 8) {
                        this.f246445d.mo193318d(this.f246447f, m193312e(interfaceC6093r, (int) j14));
                        this.f246446e = 0;
                        return true;
                    }
                    throw ParserException.m18851a("Invalid integer size: " + this.f246448g, null);
                }
                if (iMo193321g == 3) {
                    long j15 = this.f246448g;
                    if (j15 <= 2147483647L) {
                        this.f246445d.mo193319e(this.f246447f, m193307f(interfaceC6093r, (int) j15));
                        this.f246446e = 0;
                        return true;
                    }
                    throw ParserException.m18851a("String element size: " + this.f246448g, null);
                }
                if (iMo193321g == 4) {
                    this.f246445d.mo193317c(this.f246447f, (int) this.f246448g, interfaceC6093r);
                    this.f246446e = 0;
                    return true;
                }
                if (iMo193321g != 5) {
                    throw ParserException.m18851a("Invalid element type " + iMo193321g, null);
                }
                long j16 = this.f246448g;
                if (j16 == 4 || j16 == 8) {
                    this.f246445d.mo193316b(this.f246447f, m193311d(interfaceC6093r, (int) j16));
                    this.f246446e = 0;
                    return true;
                }
                throw ParserException.m18851a("Invalid float size: " + this.f246448g, null);
            }
            interfaceC6093r.mo26888m((int) this.f246448g);
            this.f246446e = 0;
        }
    }

    @Override // p529q6.InterfaceC62004c
    /* renamed from: b */
    public void mo193309b(InterfaceC62003b interfaceC62003b) {
        this.f246445d = interfaceC62003b;
    }

    /* renamed from: c */
    public final long m193310c(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26885j();
        while (true) {
            interfaceC6093r.mo26883h(this.f246442a, 0, 4);
            int iM193374c = C62008g.m193374c(this.f246442a[0]);
            if (iM193374c != -1 && iM193374c <= 4) {
                int iM193373a = (int) C62008g.m193373a(this.f246442a, iM193374c, false);
                if (this.f246445d.mo193322h(iM193373a)) {
                    interfaceC6093r.mo26888m(iM193374c);
                    return iM193373a;
                }
            }
            interfaceC6093r.mo26888m(1);
        }
    }

    /* renamed from: d */
    public final double m193311d(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        return i14 == 4 ? Float.intBitsToFloat((int) r1) : Double.longBitsToDouble(m193312e(interfaceC6093r, i14));
    }

    /* renamed from: e */
    public final long m193312e(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        interfaceC6093r.readFully(this.f246442a, 0, i14);
        long j14 = 0;
        for (int i15 = 0; i15 < i14; i15++) {
            j14 = (j14 << 8) | (this.f246442a[i15] & 255);
        }
        return j14;
    }

    @Override // p529q6.InterfaceC62004c
    public void reset() {
        this.f246446e = 0;
        this.f246443b.clear();
        this.f246444c.m193377e();
    }
}
