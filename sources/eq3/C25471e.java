package eq3;

import java.util.Arrays;

/* compiled from: DefaultPlacement.java */
/* renamed from: eq3.e */
/* loaded from: classes11.dex */
public class C25471e {

    /* renamed from: a */
    public final CharSequence f91850a;

    /* renamed from: b */
    public final int f91851b;

    /* renamed from: c */
    public final int f91852c;

    /* renamed from: d */
    public final byte[] f91853d;

    public C25471e(CharSequence charSequence, int i14, int i15) {
        this.f91850a = charSequence;
        this.f91852c = i14;
        this.f91851b = i15;
        byte[] bArr = new byte[i14 * i15];
        this.f91853d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    /* renamed from: a */
    public final void m75513a(int i14) {
        m75519g(this.f91851b - 1, 0, i14, 1);
        m75519g(this.f91851b - 1, 1, i14, 2);
        m75519g(this.f91851b - 1, 2, i14, 3);
        m75519g(0, this.f91852c - 2, i14, 4);
        m75519g(0, this.f91852c - 1, i14, 5);
        m75519g(1, this.f91852c - 1, i14, 6);
        m75519g(2, this.f91852c - 1, i14, 7);
        m75519g(3, this.f91852c - 1, i14, 8);
    }

    /* renamed from: b */
    public final void m75514b(int i14) {
        m75519g(this.f91851b - 3, 0, i14, 1);
        m75519g(this.f91851b - 2, 0, i14, 2);
        m75519g(this.f91851b - 1, 0, i14, 3);
        m75519g(0, this.f91852c - 4, i14, 4);
        m75519g(0, this.f91852c - 3, i14, 5);
        m75519g(0, this.f91852c - 2, i14, 6);
        m75519g(0, this.f91852c - 1, i14, 7);
        m75519g(1, this.f91852c - 1, i14, 8);
    }

    /* renamed from: c */
    public final void m75515c(int i14) {
        m75519g(this.f91851b - 3, 0, i14, 1);
        m75519g(this.f91851b - 2, 0, i14, 2);
        m75519g(this.f91851b - 1, 0, i14, 3);
        m75519g(0, this.f91852c - 2, i14, 4);
        m75519g(0, this.f91852c - 1, i14, 5);
        m75519g(1, this.f91852c - 1, i14, 6);
        m75519g(2, this.f91852c - 1, i14, 7);
        m75519g(3, this.f91852c - 1, i14, 8);
    }

    /* renamed from: d */
    public final void m75516d(int i14) {
        m75519g(this.f91851b - 1, 0, i14, 1);
        m75519g(this.f91851b - 1, this.f91852c - 1, i14, 2);
        m75519g(0, this.f91852c - 3, i14, 3);
        m75519g(0, this.f91852c - 2, i14, 4);
        m75519g(0, this.f91852c - 1, i14, 5);
        m75519g(1, this.f91852c - 3, i14, 6);
        m75519g(1, this.f91852c - 2, i14, 7);
        m75519g(1, this.f91852c - 1, i14, 8);
    }

    /* renamed from: e */
    public final boolean m75517e(int i14, int i15) {
        return this.f91853d[(i15 * this.f91852c) + i14] == 1;
    }

    /* renamed from: f */
    public final boolean m75518f(int i14, int i15) {
        return this.f91853d[(i15 * this.f91852c) + i14] >= 0;
    }

    /* renamed from: g */
    public final void m75519g(int i14, int i15, int i16, int i17) {
        if (i14 < 0) {
            int i18 = this.f91851b;
            i14 += i18;
            i15 += 4 - ((i18 + 4) % 8);
        }
        if (i15 < 0) {
            int i19 = this.f91852c;
            i15 += i19;
            i14 += 4 - ((i19 + 4) % 8);
        }
        m75521i(i15, i14, (this.f91850a.charAt(i16) & (1 << (8 - i17))) != 0);
    }

    /* renamed from: h */
    public final void m75520h() {
        int i14;
        int i15;
        int i16 = 0;
        int i17 = 0;
        int i18 = 4;
        while (true) {
            if (i18 == this.f91851b && i16 == 0) {
                m75513a(i17);
                i17++;
            }
            if (i18 == this.f91851b - 2 && i16 == 0 && this.f91852c % 4 != 0) {
                m75514b(i17);
                i17++;
            }
            if (i18 == this.f91851b - 2 && i16 == 0 && this.f91852c % 8 == 4) {
                m75515c(i17);
                i17++;
            }
            if (i18 == this.f91851b + 4 && i16 == 2 && this.f91852c % 8 == 0) {
                m75516d(i17);
                i17++;
            }
            while (true) {
                if (i18 < this.f91851b && i16 >= 0 && !m75518f(i16, i18)) {
                    m75522j(i18, i16, i17);
                    i17++;
                }
                int i19 = i18 - 2;
                int i24 = i16 + 2;
                if (i19 < 0 || i24 >= this.f91852c) {
                    break;
                }
                i18 = i19;
                i16 = i24;
            }
            int i25 = i18 - 1;
            int i26 = i16 + 5;
            while (true) {
                if (i25 >= 0 && i26 < this.f91852c && !m75518f(i26, i25)) {
                    m75522j(i25, i26, i17);
                    i17++;
                }
                int i27 = i25 + 2;
                int i28 = i26 - 2;
                i14 = this.f91851b;
                if (i27 >= i14 || i28 < 0) {
                    break;
                }
                i25 = i27;
                i26 = i28;
            }
            i18 = i25 + 5;
            i16 = i26 - 1;
            if (i18 >= i14 && i16 >= (i15 = this.f91852c)) {
                break;
            }
        }
        if (m75518f(i15 - 1, i14 - 1)) {
            return;
        }
        m75521i(this.f91852c - 1, this.f91851b - 1, true);
        m75521i(this.f91852c - 2, this.f91851b - 2, true);
    }

    /* renamed from: i */
    public final void m75521i(int i14, int i15, boolean z14) {
        this.f91853d[(i15 * this.f91852c) + i14] = z14 ? (byte) 1 : (byte) 0;
    }

    /* renamed from: j */
    public final void m75522j(int i14, int i15, int i16) {
        int i17 = i14 - 2;
        int i18 = i15 - 2;
        m75519g(i17, i18, i16, 1);
        int i19 = i15 - 1;
        m75519g(i17, i19, i16, 2);
        int i24 = i14 - 1;
        m75519g(i24, i18, i16, 3);
        m75519g(i24, i19, i16, 4);
        m75519g(i24, i15, i16, 5);
        m75519g(i14, i18, i16, 6);
        m75519g(i14, i19, i16, 7);
        m75519g(i14, i15, i16, 8);
    }
}
