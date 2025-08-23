package fj3;

import bj3.AbstractC6657h;
import bj3.AbstractC6660k;
import bj3.C6654e;
import bj3.EnumC6653d;
import com.expedia.bookings.data.SuggestionResultType;
import ej3.C24964e;
import ej3.C24966g;
import ej3.C24971l;
import gj3.C30203a;
import gj3.C30204b;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* compiled from: ByteSourceJsonBootstrapper.java */
/* renamed from: fj3.a */
/* loaded from: classes9.dex */
public final class C27358a {

    /* renamed from: a */
    public final C24964e f100603a;

    /* renamed from: b */
    public final InputStream f100604b;

    /* renamed from: c */
    public final byte[] f100605c;

    /* renamed from: d */
    public int f100606d;

    /* renamed from: e */
    public int f100607e;

    /* renamed from: f */
    public final boolean f100608f;

    /* renamed from: g */
    public boolean f100609g;

    /* renamed from: h */
    public int f100610h;

    public C27358a(C24964e c24964e, InputStream inputStream) {
        this.f100609g = true;
        this.f100603a = c24964e;
        this.f100604b = inputStream;
        this.f100605c = c24964e.m74167g();
        this.f100606d = 0;
        this.f100607e = 0;
        this.f100608f = true;
    }

    /* renamed from: a */
    public final boolean m81316a(int i14) {
        if ((65280 & i14) == 0) {
            this.f100609g = true;
        } else {
            if ((i14 & SuggestionResultType.REGION) != 0) {
                return false;
            }
            this.f100609g = false;
        }
        this.f100610h = 2;
        return true;
    }

    /* renamed from: b */
    public final boolean m81317b(int i14) throws IOException {
        if ((i14 >> 8) == 0) {
            this.f100609g = true;
        } else if ((16777215 & i14) == 0) {
            this.f100609g = false;
        } else if (((-16711681) & i14) == 0) {
            m81323h("3412");
        } else {
            if ((i14 & (-65281)) != 0) {
                return false;
            }
            m81323h("2143");
        }
        this.f100610h = 4;
        return true;
    }

    /* renamed from: c */
    public AbstractC6657h m81318c(int i14, AbstractC6660k abstractC6660k, C30203a c30203a, C30204b c30204b, int i15) throws IOException {
        int i16 = this.f100606d;
        EnumC6653d enumC6653dM81320e = m81320e();
        int i17 = this.f100606d - i16;
        if (enumC6653dM81320e != EnumC6653d.UTF8 || !C6654e.a.CANONICALIZE_FIELD_NAMES.m28881l(i15)) {
            return new C27364g(this.f100603a, i14, m81319d(), abstractC6660k, c30204b.m90199n(i15));
        }
        return new C27366i(this.f100603a, i14, this.f100604b, abstractC6660k, c30203a.m90151A(i15), this.f100605c, this.f100606d, this.f100607e, i17, this.f100608f);
    }

    /* renamed from: d */
    public Reader m81319d() throws IOException {
        EnumC6653d enumC6653dM74173m = this.f100603a.m74173m();
        int iM28850a = enumC6653dM74173m.m28850a();
        if (iM28850a != 8 && iM28850a != 16) {
            if (iM28850a != 32) {
                throw new RuntimeException("Internal error");
            }
            C24964e c24964e = this.f100603a;
            return new C24971l(c24964e, this.f100604b, this.f100605c, this.f100606d, this.f100607e, c24964e.m74173m().m28852i());
        }
        InputStream c24966g = this.f100604b;
        if (c24966g == null) {
            c24966g = new ByteArrayInputStream(this.f100605c, this.f100606d, this.f100607e);
        } else if (this.f100606d < this.f100607e) {
            c24966g = new C24966g(this.f100603a, c24966g, this.f100605c, this.f100606d, this.f100607e);
        }
        return new InputStreamReader(c24966g, enumC6653dM74173m.m28851b());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bj3.EnumC6653d m81320e() throws java.io.IOException {
        /*
            r7 = this;
            r0 = 4
            boolean r1 = r7.m81321f(r0)
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            byte[] r1 = r7.f100605c
            int r4 = r7.f100606d
            r5 = r1[r4]
            int r5 = r5 << 24
            int r6 = r4 + 1
            r6 = r1[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 16
            r5 = r5 | r6
            int r6 = r4 + 2
            r6 = r1[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 8
            r5 = r5 | r6
            int r4 = r4 + 3
            r1 = r1[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r5
            boolean r4 = r7.m81322g(r1)
            if (r4 == 0) goto L31
            goto L5d
        L31:
            boolean r4 = r7.m81317b(r1)
            if (r4 == 0) goto L38
            goto L5d
        L38:
            int r1 = r1 >>> 16
            boolean r1 = r7.m81316a(r1)
            if (r1 == 0) goto L84
            goto L5d
        L41:
            boolean r1 = r7.m81321f(r2)
            if (r1 == 0) goto L84
            byte[] r1 = r7.f100605c
            int r4 = r7.f100606d
            r5 = r1[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            int r4 = r4 + r3
            r1 = r1[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r5
            boolean r1 = r7.m81316a(r1)
            if (r1 == 0) goto L84
        L5d:
            int r1 = r7.f100610h
            if (r1 == r3) goto L81
            if (r1 == r2) goto L77
            if (r1 != r0) goto L6f
            boolean r0 = r7.f100609g
            if (r0 == 0) goto L6c
            bj3.d r0 = bj3.EnumC6653d.UTF32_BE
            goto L86
        L6c:
            bj3.d r0 = bj3.EnumC6653d.UTF32_LE
            goto L86
        L6f:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.String r0 = "Internal error"
            r7.<init>(r0)
            throw r7
        L77:
            boolean r0 = r7.f100609g
            if (r0 == 0) goto L7e
            bj3.d r0 = bj3.EnumC6653d.UTF16_BE
            goto L86
        L7e:
            bj3.d r0 = bj3.EnumC6653d.UTF16_LE
            goto L86
        L81:
            bj3.d r0 = bj3.EnumC6653d.UTF8
            goto L86
        L84:
            bj3.d r0 = bj3.EnumC6653d.UTF8
        L86:
            ej3.e r7 = r7.f100603a
            r7.m74181u(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27358a.m81320e():bj3.d");
    }

    /* renamed from: f */
    public boolean m81321f(int i14) throws IOException {
        int i15;
        int i16 = this.f100607e - this.f100606d;
        while (i16 < i14) {
            InputStream inputStream = this.f100604b;
            if (inputStream == null) {
                i15 = -1;
            } else {
                byte[] bArr = this.f100605c;
                int i17 = this.f100607e;
                i15 = inputStream.read(bArr, i17, bArr.length - i17);
            }
            if (i15 < 1) {
                return false;
            }
            this.f100607e += i15;
            i16 += i15;
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m81322g(int i14) throws IOException {
        if (i14 == -16842752) {
            m81323h("3412");
        } else {
            if (i14 == -131072) {
                this.f100606d += 4;
                this.f100610h = 4;
                this.f100609g = false;
                return true;
            }
            if (i14 == 65279) {
                this.f100609g = true;
                this.f100606d += 4;
                this.f100610h = 4;
                return true;
            }
            if (i14 == 65534) {
                m81323h("2143");
            }
        }
        int i15 = i14 >>> 16;
        if (i15 == 65279) {
            this.f100606d += 2;
            this.f100610h = 2;
            this.f100609g = true;
            return true;
        }
        if (i15 == 65534) {
            this.f100606d += 2;
            this.f100610h = 2;
            this.f100609g = false;
            return true;
        }
        if ((i14 >>> 8) != 15711167) {
            return false;
        }
        this.f100606d += 3;
        this.f100610h = 1;
        this.f100609g = true;
        return true;
    }

    /* renamed from: h */
    public final void m81323h(String str) throws IOException {
        throw new CharConversionException("Unsupported UCS-4 endianness (" + str + ") detected");
    }

    public C27358a(C24964e c24964e, byte[] bArr, int i14, int i15) {
        this.f100609g = true;
        this.f100603a = c24964e;
        this.f100604b = null;
        this.f100605c = bArr;
        this.f100606d = i14;
        this.f100607e = i14 + i15;
        this.f100608f = false;
    }
}
