package gj3;

import bj3.C6654e;
import hj3.C32263g;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;

/* compiled from: ByteQuadsCanonicalizer.java */
/* renamed from: gj3.a */
/* loaded from: classes9.dex */
public final class C30203a {

    /* renamed from: a */
    public final C30203a f112887a;

    /* renamed from: b */
    public final AtomicReference<a> f112888b;

    /* renamed from: c */
    public final int f112889c;

    /* renamed from: d */
    public final boolean f112890d;

    /* renamed from: e */
    public final boolean f112891e;

    /* renamed from: f */
    public int[] f112892f;

    /* renamed from: g */
    public int f112893g;

    /* renamed from: h */
    public int f112894h;

    /* renamed from: i */
    public int f112895i;

    /* renamed from: j */
    public int f112896j;

    /* renamed from: k */
    public int f112897k;

    /* renamed from: l */
    public String[] f112898l;

    /* renamed from: m */
    public int f112899m;

    /* renamed from: n */
    public int f112900n;

    /* renamed from: o */
    public boolean f112901o;

    public C30203a(int i14, int i15) {
        this.f112887a = null;
        this.f112897k = 0;
        this.f112901o = true;
        this.f112889c = i15;
        this.f112890d = false;
        this.f112891e = true;
        int i16 = 16;
        if (i14 < 16) {
            i14 = i16;
        } else if (((i14 - 1) & i14) != 0) {
            while (i16 < i14) {
                i16 += i16;
            }
            i14 = i16;
        }
        this.f112888b = new AtomicReference<>(a.m90185a(i14));
    }

    /* renamed from: c */
    public static int m90148c(int i14) {
        int i15 = i14 >> 2;
        if (i15 < 64) {
            return 4;
        }
        if (i15 <= 256) {
            return 5;
        }
        return i15 <= 1024 ? 6 : 7;
    }

    /* renamed from: u */
    public static C30203a m90149u() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return m90150v((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    /* renamed from: v */
    public static C30203a m90150v(int i14) {
        return new C30203a(64, i14);
    }

    /* renamed from: A */
    public C30203a m90151A(int i14) {
        return new C30203a(this, this.f112889c, this.f112888b.get(), C6654e.a.INTERN_FIELD_NAMES.m28881l(i14), C6654e.a.FAIL_ON_SYMBOL_HASH_OVERFLOW.m28881l(i14));
    }

    /* renamed from: B */
    public boolean m90152B() {
        return !this.f112901o;
    }

    /* renamed from: C */
    public final void m90153C(a aVar) {
        int i14 = aVar.f112903b;
        a aVar2 = this.f112888b.get();
        if (i14 == aVar2.f112903b) {
            return;
        }
        if (i14 > 6000) {
            aVar = a.m90185a(64);
        }
        C76896e1.m240924a(this.f112888b, aVar2, aVar);
    }

    /* renamed from: D */
    public final void m90154D(boolean z14) {
        this.f112897k = 0;
        this.f112899m = m90172l();
        this.f112900n = this.f112893g << 3;
        if (z14) {
            Arrays.fill(this.f112892f, 0);
            Arrays.fill(this.f112898l, (Object) null);
        }
    }

    /* renamed from: E */
    public int m90155E() {
        int i14 = this.f112894h;
        int i15 = 0;
        for (int i16 = 3; i16 < i14; i16 += 4) {
            if (this.f112892f[i16] != 0) {
                i15++;
            }
        }
        return i15;
    }

    /* renamed from: F */
    public final void m90156F() {
        this.f112901o = false;
        int[] iArr = this.f112892f;
        String[] strArr = this.f112898l;
        int i14 = this.f112893g;
        int i15 = this.f112897k;
        int i16 = i14 + i14;
        int i17 = this.f112899m;
        if (i16 > 65536) {
            m90154D(true);
            return;
        }
        this.f112892f = new int[iArr.length + (i14 << 3)];
        this.f112893g = i16;
        int i18 = i16 << 2;
        this.f112894h = i18;
        this.f112895i = i18 + (i18 >> 1);
        this.f112896j = m90148c(i16);
        this.f112898l = new String[strArr.length << 1];
        m90154D(false);
        int[] iArr2 = new int[16];
        int i19 = 0;
        for (int i24 = 0; i24 < i17; i24 += 4) {
            int i25 = iArr[i24 + 3];
            if (i25 != 0) {
                i19++;
                String str = strArr[i24 >> 2];
                if (i25 == 1) {
                    iArr2[0] = iArr[i24];
                    m90176p(str, iArr2, 1);
                } else if (i25 == 2) {
                    iArr2[0] = iArr[i24];
                    iArr2[1] = iArr[i24 + 1];
                    m90176p(str, iArr2, 2);
                } else if (i25 != 3) {
                    if (i25 > iArr2.length) {
                        iArr2 = new int[i25];
                    }
                    System.arraycopy(iArr, iArr[i24 + 1], iArr2, 0, i25);
                    m90176p(str, iArr2, i25);
                } else {
                    iArr2[0] = iArr[i24];
                    iArr2[1] = iArr[i24 + 1];
                    iArr2[2] = iArr[i24 + 2];
                    m90176p(str, iArr2, 3);
                }
            }
        }
        if (i19 == i15) {
            return;
        }
        throw new IllegalStateException("Failed rehash(): old count=" + i15 + ", copyCount=" + i19);
    }

    /* renamed from: G */
    public void m90157G() {
        if (this.f112887a == null || !m90152B()) {
            return;
        }
        this.f112887a.m90153C(new a(this));
        this.f112901o = true;
    }

    /* renamed from: H */
    public int m90158H() {
        int i14 = this.f112895i;
        int i15 = 0;
        for (int i16 = this.f112894h + 3; i16 < i14; i16 += 4) {
            if (this.f112892f[i16] != 0) {
                i15++;
            }
        }
        return i15;
    }

    /* renamed from: I */
    public int m90159I() {
        return (this.f112899m - m90172l()) >> 2;
    }

    /* renamed from: J */
    public int m90160J() {
        int i14 = this.f112895i + 3;
        int i15 = this.f112893g + i14;
        int i16 = 0;
        while (i14 < i15) {
            if (this.f112892f[i14] != 0) {
                i16++;
            }
            i14 += 4;
        }
        return i16;
    }

    /* renamed from: K */
    public int m90161K() {
        int i14 = this.f112893g << 3;
        int i15 = 0;
        for (int i16 = 3; i16 < i14; i16 += 4) {
            if (this.f112892f[i16] != 0) {
                i15++;
            }
        }
        return i15;
    }

    /* renamed from: a */
    public final int m90162a(int[] iArr, int i14) {
        int i15 = this.f112900n;
        int i16 = i15 + i14;
        int[] iArr2 = this.f112892f;
        if (i16 > iArr2.length) {
            this.f112892f = Arrays.copyOf(this.f112892f, this.f112892f.length + Math.max(i16 - iArr2.length, Math.min(4096, this.f112893g)));
        }
        System.arraycopy(iArr, 0, this.f112892f, i15, i14);
        this.f112900n += i14;
        return i15;
    }

    /* renamed from: b */
    public final int m90163b(int i14) {
        return ((this.f112893g - 1) & i14) << 2;
    }

    /* renamed from: d */
    public final boolean m90164d() {
        if (this.f112897k <= (this.f112893g >> 1)) {
            return false;
        }
        int iM90172l = (this.f112899m - m90172l()) >> 2;
        int i14 = this.f112897k;
        return iM90172l > ((i14 + 1) >> 7) || ((double) i14) > ((double) this.f112893g) * 0.8d;
    }

    /* renamed from: e */
    public final int m90165e(int i14) {
        int iM90163b = m90163b(i14);
        int[] iArr = this.f112892f;
        if (iArr[iM90163b + 3] == 0) {
            return iM90163b;
        }
        if (m90164d()) {
            return m90171k(i14);
        }
        int i15 = this.f112894h + ((iM90163b >> 3) << 2);
        if (iArr[i15 + 3] == 0) {
            return i15;
        }
        int i16 = this.f112895i;
        int i17 = this.f112896j;
        int i18 = i16 + ((iM90163b >> (i17 + 2)) << i17);
        int i19 = (1 << i17) + i18;
        while (i18 < i19) {
            if (iArr[i18 + 3] == 0) {
                return i18;
            }
            i18 += 4;
        }
        int i24 = this.f112899m;
        int i25 = i24 + 4;
        this.f112899m = i25;
        if (i25 < (this.f112893g << 3)) {
            return i24;
        }
        if (this.f112891e) {
            m90170j();
        }
        return m90171k(i14);
    }

    /* renamed from: f */
    public final String m90166f(int i14, int i15) {
        int i16 = this.f112895i;
        int i17 = this.f112896j;
        int i18 = i16 + ((i14 >> (i17 + 2)) << i17);
        int[] iArr = this.f112892f;
        int i19 = (1 << i17) + i18;
        while (i18 < i19) {
            int i24 = iArr[i18 + 3];
            if (i15 == iArr[i18] && 1 == i24) {
                return this.f112898l[i18 >> 2];
            }
            if (i24 == 0) {
                return null;
            }
            i18 += 4;
        }
        for (int iM90172l = m90172l(); iM90172l < this.f112899m; iM90172l += 4) {
            if (i15 == iArr[iM90172l] && 1 == iArr[iM90172l + 3]) {
                return this.f112898l[iM90172l >> 2];
            }
        }
        return null;
    }

    /* renamed from: g */
    public final String m90167g(int i14, int i15, int i16) {
        int i17 = this.f112895i;
        int i18 = this.f112896j;
        int i19 = i17 + ((i14 >> (i18 + 2)) << i18);
        int[] iArr = this.f112892f;
        int i24 = (1 << i18) + i19;
        while (i19 < i24) {
            int i25 = iArr[i19 + 3];
            if (i15 == iArr[i19] && i16 == iArr[i19 + 1] && 2 == i25) {
                return this.f112898l[i19 >> 2];
            }
            if (i25 == 0) {
                return null;
            }
            i19 += 4;
        }
        for (int iM90172l = m90172l(); iM90172l < this.f112899m; iM90172l += 4) {
            if (i15 == iArr[iM90172l] && i16 == iArr[iM90172l + 1] && 2 == iArr[iM90172l + 3]) {
                return this.f112898l[iM90172l >> 2];
            }
        }
        return null;
    }

    /* renamed from: h */
    public final String m90168h(int i14, int i15, int i16, int i17) {
        int i18 = this.f112895i;
        int i19 = this.f112896j;
        int i24 = i18 + ((i14 >> (i19 + 2)) << i19);
        int[] iArr = this.f112892f;
        int i25 = (1 << i19) + i24;
        while (i24 < i25) {
            int i26 = iArr[i24 + 3];
            if (i15 == iArr[i24] && i16 == iArr[i24 + 1] && i17 == iArr[i24 + 2] && 3 == i26) {
                return this.f112898l[i24 >> 2];
            }
            if (i26 == 0) {
                return null;
            }
            i24 += 4;
        }
        for (int iM90172l = m90172l(); iM90172l < this.f112899m; iM90172l += 4) {
            if (i15 == iArr[iM90172l] && i16 == iArr[iM90172l + 1] && i17 == iArr[iM90172l + 2] && 3 == iArr[iM90172l + 3]) {
                return this.f112898l[iM90172l >> 2];
            }
        }
        return null;
    }

    /* renamed from: i */
    public final String m90169i(int i14, int i15, int[] iArr, int i16) {
        int i17 = this.f112895i;
        int i18 = this.f112896j;
        int i19 = i17 + ((i14 >> (i18 + 2)) << i18);
        int[] iArr2 = this.f112892f;
        int i24 = (1 << i18) + i19;
        while (i19 < i24) {
            int i25 = iArr2[i19 + 3];
            if (i15 == iArr2[i19] && i16 == i25 && m90173m(iArr, i16, iArr2[i19 + 1])) {
                return this.f112898l[i19 >> 2];
            }
            if (i25 == 0) {
                return null;
            }
            i19 += 4;
        }
        for (int iM90172l = m90172l(); iM90172l < this.f112899m; iM90172l += 4) {
            if (i15 == iArr2[iM90172l] && i16 == iArr2[iM90172l + 3] && m90173m(iArr, i16, iArr2[iM90172l + 1])) {
                return this.f112898l[iM90172l >> 2];
            }
        }
        return null;
    }

    /* renamed from: j */
    public void m90170j() {
        if (this.f112893g <= 1024) {
            return;
        }
        throw new IllegalStateException("Spill-over slots in symbol table with " + this.f112897k + " entries, hash area of " + this.f112893g + " slots is now full (all " + (this.f112893g >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
    }

    /* renamed from: k */
    public final int m90171k(int i14) {
        m90156F();
        int iM90163b = m90163b(i14);
        int[] iArr = this.f112892f;
        if (iArr[iM90163b + 3] == 0) {
            return iM90163b;
        }
        int i15 = this.f112894h + ((iM90163b >> 3) << 2);
        if (iArr[i15 + 3] == 0) {
            return i15;
        }
        int i16 = this.f112895i;
        int i17 = this.f112896j;
        int i18 = i16 + ((iM90163b >> (i17 + 2)) << i17);
        int i19 = (1 << i17) + i18;
        while (i18 < i19) {
            if (iArr[i18 + 3] == 0) {
                return i18;
            }
            i18 += 4;
        }
        int i24 = this.f112899m;
        this.f112899m = i24 + 4;
        return i24;
    }

    /* renamed from: l */
    public final int m90172l() {
        int i14 = this.f112893g;
        return (i14 << 3) - i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m90173m(int[] r7, int r8, int r9) {
        /*
            r6 = this;
            int[] r0 = r6.f112892f
            r1 = 1
            r2 = 0
            switch(r8) {
                case 4: goto L42;
                case 5: goto L34;
                case 6: goto L26;
                case 7: goto L18;
                case 8: goto Lc;
                default: goto L7;
            }
        L7:
            boolean r6 = r6.m90174n(r7, r8, r9)
            return r6
        Lc:
            r6 = r7[r2]
            int r8 = r9 + 1
            r9 = r0[r9]
            if (r6 == r9) goto L15
            return r2
        L15:
            r9 = r8
            r6 = r1
            goto L19
        L18:
            r6 = r2
        L19:
            int r8 = r6 + 1
            r6 = r7[r6]
            int r3 = r9 + 1
            r9 = r0[r9]
            if (r6 == r9) goto L24
            return r2
        L24:
            r9 = r3
            goto L27
        L26:
            r8 = r2
        L27:
            int r6 = r8 + 1
            r8 = r7[r8]
            int r3 = r9 + 1
            r9 = r0[r9]
            if (r8 == r9) goto L32
            return r2
        L32:
            r9 = r3
            goto L35
        L34:
            r6 = r2
        L35:
            int r8 = r6 + 1
            r6 = r7[r6]
            int r3 = r9 + 1
            r9 = r0[r9]
            if (r6 == r9) goto L40
            return r2
        L40:
            r9 = r3
            goto L43
        L42:
            r8 = r2
        L43:
            int r6 = r8 + 1
            r3 = r7[r8]
            int r4 = r9 + 1
            r5 = r0[r9]
            if (r3 == r5) goto L4e
            return r2
        L4e:
            int r3 = r8 + 2
            r6 = r7[r6]
            int r5 = r9 + 2
            r4 = r0[r4]
            if (r6 == r4) goto L59
            return r2
        L59:
            int r8 = r8 + 3
            r6 = r7[r3]
            int r9 = r9 + 3
            r3 = r0[r5]
            if (r6 == r3) goto L64
            return r2
        L64:
            r6 = r7[r8]
            r7 = r0[r9]
            if (r6 == r7) goto L6b
            return r2
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gj3.C30203a.m90173m(int[], int, int):boolean");
    }

    /* renamed from: n */
    public final boolean m90174n(int[] iArr, int i14, int i15) {
        int i16 = 0;
        while (true) {
            int i17 = i16 + 1;
            int i18 = i15 + 1;
            if (iArr[i16] != this.f112892f[i15]) {
                return false;
            }
            if (i17 >= i14) {
                return true;
            }
            i16 = i17;
            i15 = i18;
        }
    }

    /* renamed from: o */
    public final void m90175o() {
        if (this.f112901o) {
            if (this.f112887a == null) {
                if (this.f112897k != 0) {
                    throw new IllegalStateException("Cannot add names to Placeholder symbol table");
                }
                throw new IllegalStateException("Cannot add names to Root symbol table");
            }
            int[] iArr = this.f112892f;
            this.f112892f = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = this.f112898l;
            this.f112898l = (String[]) Arrays.copyOf(strArr, strArr.length);
            this.f112901o = false;
        }
    }

    /* renamed from: p */
    public String m90176p(String str, int[] iArr, int i14) {
        int iM90165e;
        m90175o();
        if (this.f112890d) {
            str = C32263g.f121279e.m95555a(str);
        }
        if (i14 == 1) {
            iM90165e = m90165e(m90177q(iArr[0]));
            int[] iArr2 = this.f112892f;
            iArr2[iM90165e] = iArr[0];
            iArr2[iM90165e + 3] = 1;
        } else if (i14 == 2) {
            iM90165e = m90165e(m90178r(iArr[0], iArr[1]));
            int[] iArr3 = this.f112892f;
            iArr3[iM90165e] = iArr[0];
            iArr3[iM90165e + 1] = iArr[1];
            iArr3[iM90165e + 3] = 2;
        } else if (i14 != 3) {
            int iM90180t = m90180t(iArr, i14);
            iM90165e = m90165e(iM90180t);
            this.f112892f[iM90165e] = iM90180t;
            int iM90162a = m90162a(iArr, i14);
            int[] iArr4 = this.f112892f;
            iArr4[iM90165e + 1] = iM90162a;
            iArr4[iM90165e + 3] = i14;
        } else {
            int iM90165e2 = m90165e(m90179s(iArr[0], iArr[1], iArr[2]));
            int[] iArr5 = this.f112892f;
            iArr5[iM90165e2] = iArr[0];
            iArr5[iM90165e2 + 1] = iArr[1];
            iArr5[iM90165e2 + 2] = iArr[2];
            iArr5[iM90165e2 + 3] = 3;
            iM90165e = iM90165e2;
        }
        this.f112898l[iM90165e >> 2] = str;
        this.f112897k++;
        return str;
    }

    /* renamed from: q */
    public int m90177q(int i14) {
        int i15 = this.f112889c ^ i14;
        int i16 = i15 + (i15 >>> 16);
        int i17 = i16 ^ (i16 << 3);
        return i17 + (i17 >>> 12);
    }

    /* renamed from: r */
    public int m90178r(int i14, int i15) {
        int i16 = i14 + (i14 >>> 15);
        int i17 = this.f112889c ^ ((i16 ^ (i16 >>> 9)) + (i15 * 33));
        int i18 = i17 + (i17 >>> 16);
        int i19 = i18 ^ (i18 >>> 4);
        return i19 + (i19 << 3);
    }

    /* renamed from: s */
    public int m90179s(int i14, int i15, int i16) {
        int i17 = this.f112889c ^ i14;
        int i18 = (((i17 + (i17 >>> 9)) * 31) + i15) * 33;
        int i19 = (i18 + (i18 >>> 15)) ^ i16;
        int i24 = i19 + (i19 >>> 4);
        int i25 = i24 + (i24 >>> 15);
        return i25 ^ (i25 << 9);
    }

    /* renamed from: t */
    public int m90180t(int[] iArr, int i14) {
        if (i14 < 4) {
            throw new IllegalArgumentException();
        }
        int i15 = this.f112889c ^ iArr[0];
        int i16 = i15 + (i15 >>> 9) + iArr[1];
        int i17 = ((i16 + (i16 >>> 15)) * 33) ^ iArr[2];
        int i18 = i17 + (i17 >>> 4);
        for (int i19 = 3; i19 < i14; i19++) {
            int i24 = iArr[i19];
            i18 += i24 ^ (i24 >> 21);
        }
        int i25 = i18 * 65599;
        int i26 = i25 + (i25 >>> 19);
        return i26 ^ (i26 << 5);
    }

    public String toString() {
        int iM90155E = m90155E();
        int iM90158H = m90158H();
        int iM90160J = m90160J();
        int iM90159I = m90159I();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", C30203a.class.getName(), Integer.valueOf(this.f112897k), Integer.valueOf(this.f112893g), Integer.valueOf(iM90155E), Integer.valueOf(iM90158H), Integer.valueOf(iM90160J), Integer.valueOf(iM90159I), Integer.valueOf(iM90155E + iM90158H + iM90160J + iM90159I), Integer.valueOf(m90161K()));
    }

    /* renamed from: w */
    public String m90181w(int i14) {
        int iM90163b = m90163b(m90177q(i14));
        int[] iArr = this.f112892f;
        int i15 = iArr[iM90163b + 3];
        if (i15 == 1) {
            if (iArr[iM90163b] == i14) {
                return this.f112898l[iM90163b >> 2];
            }
        } else if (i15 == 0) {
            return null;
        }
        int i16 = this.f112894h + ((iM90163b >> 3) << 2);
        int i17 = iArr[i16 + 3];
        if (i17 == 1) {
            if (iArr[i16] == i14) {
                return this.f112898l[i16 >> 2];
            }
        } else if (i17 == 0) {
            return null;
        }
        return m90166f(iM90163b, i14);
    }

    /* renamed from: x */
    public String m90182x(int i14, int i15) {
        int iM90163b = m90163b(m90178r(i14, i15));
        int[] iArr = this.f112892f;
        int i16 = iArr[iM90163b + 3];
        if (i16 == 2) {
            if (i14 == iArr[iM90163b] && i15 == iArr[iM90163b + 1]) {
                return this.f112898l[iM90163b >> 2];
            }
        } else if (i16 == 0) {
            return null;
        }
        int i17 = this.f112894h + ((iM90163b >> 3) << 2);
        int i18 = iArr[i17 + 3];
        if (i18 == 2) {
            if (i14 == iArr[i17] && i15 == iArr[i17 + 1]) {
                return this.f112898l[i17 >> 2];
            }
        } else if (i18 == 0) {
            return null;
        }
        return m90167g(iM90163b, i14, i15);
    }

    /* renamed from: y */
    public String m90183y(int i14, int i15, int i16) {
        int iM90163b = m90163b(m90179s(i14, i15, i16));
        int[] iArr = this.f112892f;
        int i17 = iArr[iM90163b + 3];
        if (i17 == 3) {
            if (i14 == iArr[iM90163b] && iArr[iM90163b + 1] == i15 && iArr[iM90163b + 2] == i16) {
                return this.f112898l[iM90163b >> 2];
            }
        } else if (i17 == 0) {
            return null;
        }
        int i18 = this.f112894h + ((iM90163b >> 3) << 2);
        int i19 = iArr[i18 + 3];
        if (i19 == 3) {
            if (i14 == iArr[i18] && iArr[i18 + 1] == i15 && iArr[i18 + 2] == i16) {
                return this.f112898l[i18 >> 2];
            }
        } else if (i19 == 0) {
            return null;
        }
        return m90168h(iM90163b, i14, i15, i16);
    }

    /* renamed from: z */
    public String m90184z(int[] iArr, int i14) {
        if (i14 < 4) {
            return i14 != 1 ? i14 != 2 ? i14 != 3 ? "" : m90183y(iArr[0], iArr[1], iArr[2]) : m90182x(iArr[0], iArr[1]) : m90181w(iArr[0]);
        }
        int iM90180t = m90180t(iArr, i14);
        int iM90163b = m90163b(iM90180t);
        int[] iArr2 = this.f112892f;
        int i15 = iArr2[iM90163b + 3];
        if (iM90180t == iArr2[iM90163b] && i15 == i14 && m90173m(iArr, i14, iArr2[iM90163b + 1])) {
            return this.f112898l[iM90163b >> 2];
        }
        if (i15 == 0) {
            return null;
        }
        int i16 = this.f112894h + ((iM90163b >> 3) << 2);
        return (iM90180t == iArr2[i16] && iArr2[i16 + 3] == i14 && m90173m(iArr, i14, iArr2[i16 + 1])) ? this.f112898l[i16 >> 2] : m90169i(iM90163b, iM90180t, iArr, i14);
    }

    /* compiled from: ByteQuadsCanonicalizer.java */
    /* renamed from: gj3.a$a */
    public static final class a {

        /* renamed from: a */
        public final int f112902a;

        /* renamed from: b */
        public final int f112903b;

        /* renamed from: c */
        public final int f112904c;

        /* renamed from: d */
        public final int[] f112905d;

        /* renamed from: e */
        public final String[] f112906e;

        /* renamed from: f */
        public final int f112907f;

        /* renamed from: g */
        public final int f112908g;

        public a(int i14, int i15, int i16, int[] iArr, String[] strArr, int i17, int i18) {
            this.f112902a = i14;
            this.f112903b = i15;
            this.f112904c = i16;
            this.f112905d = iArr;
            this.f112906e = strArr;
            this.f112907f = i17;
            this.f112908g = i18;
        }

        /* renamed from: a */
        public static a m90185a(int i14) {
            int i15 = i14 << 3;
            return new a(i14, 0, C30203a.m90148c(i14), new int[i15], new String[i14 << 1], i15 - i14, i15);
        }

        public a(C30203a c30203a) {
            this.f112902a = c30203a.f112893g;
            this.f112903b = c30203a.f112897k;
            this.f112904c = c30203a.f112896j;
            this.f112905d = c30203a.f112892f;
            this.f112906e = c30203a.f112898l;
            this.f112907f = c30203a.f112899m;
            this.f112908g = c30203a.f112900n;
        }
    }

    public C30203a(C30203a c30203a, int i14, a aVar, boolean z14, boolean z15) {
        this.f112887a = c30203a;
        this.f112889c = i14;
        this.f112890d = z14;
        this.f112891e = z15;
        this.f112888b = null;
        this.f112897k = aVar.f112903b;
        int i15 = aVar.f112902a;
        this.f112893g = i15;
        int i16 = i15 << 2;
        this.f112894h = i16;
        this.f112895i = i16 + (i16 >> 1);
        this.f112896j = aVar.f112904c;
        this.f112892f = aVar.f112905d;
        this.f112898l = aVar.f112906e;
        this.f112899m = aVar.f112907f;
        this.f112900n = aVar.f112908g;
        this.f112901o = true;
    }
}
