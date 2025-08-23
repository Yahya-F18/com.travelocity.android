package nj0;

import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: VCDiffCodeTableData.java */
/* renamed from: nj0.d */
/* loaded from: classes17.dex */
public class C55247d implements Cloneable {

    /* renamed from: k */
    public static final InterfaceC70230a f218618k = C70231b.m219083i(C55247d.class);

    /* renamed from: l */
    public static final C55247d f218619l;

    /* renamed from: m */
    public static final int f218620m;

    /* renamed from: d */
    public final byte[] f218621d;

    /* renamed from: e */
    public final byte[] f218622e;

    /* renamed from: f */
    public final byte[] f218623f;

    /* renamed from: g */
    public final byte[] f218624g;

    /* renamed from: h */
    public final byte[] f218625h;

    /* renamed from: i */
    public final byte[] f218626i;

    /* renamed from: j */
    public volatile byte[] f218627j;

    static {
        C55247d c55247d = new C55247d(new byte[]{2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new byte[]{0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 2, 3, 4, 1, 2, 3, 4, 1, 2, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        f218619l = c55247d;
        f218620m = c55247d.m171889f().length;
    }

    public C55247d() {
        this.f218621d = new byte[256];
        this.f218622e = new byte[256];
        this.f218623f = new byte[256];
        this.f218624g = new byte[256];
        this.f218625h = new byte[256];
        this.f218626i = new byte[256];
        this.f218627j = null;
    }

    /* renamed from: a */
    public static String m171885a(int i14) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? "" : "COPY" : "RUN" : "ADD" : "NOOP";
    }

    /* renamed from: d */
    public static boolean m171886d(int i14, short s14, short s15, short s16, short s17, String str) {
        boolean z14;
        if (s14 > 3 || s14 < 0) {
            f218618k.mo219068b("VCDiff: Bad code table; opcode {} has invalid {} instruction type {}", Integer.valueOf(i14), str, Short.valueOf(s14));
            z14 = false;
        } else {
            z14 = true;
        }
        if (s16 > s17 || s16 < 0) {
            f218618k.mo219068b("VCDiff: Bad code table; opcode {} has invalid {} mode {}", Integer.valueOf(i14), str, Short.valueOf(s16));
            z14 = false;
        }
        if (s14 == 0 && s15 != 0) {
            f218618k.mo219068b("VCDiff: Bad code table; opcode {} has {} instruction NOOP with nonzero size {}", Integer.valueOf(i14), str, Short.valueOf(s15));
            z14 = false;
        }
        if (s15 < 0) {
            f218618k.mo219068b("VCDiff: Bad code table; opcode {} has {} instruction with size less than zero {}", Integer.valueOf(i14), str, Short.valueOf(s15));
            z14 = false;
        }
        if (s14 == 3 || s16 == 0) {
            return z14;
        }
        f218618k.mo219068b("VCDiff: Bad code table; opcode {} has non-COPY {} instruction with nonzero mode {}", Integer.valueOf(i14), str, Short.valueOf(s16));
        return false;
    }

    /* renamed from: c */
    public boolean m171887c(short s14) {
        int i14 = s14 + 4;
        boolean[] zArr = new boolean[259];
        for (int i15 = 0; i15 < i14; i15++) {
            zArr[i15] = false;
        }
        int i16 = 0;
        boolean z14 = true;
        while (i16 < 256) {
            short s15 = s14;
            z14 = m171886d(i16, (short) (this.f218622e[i16] & 255), (short) (this.f218624g[i16] & 255), (short) (this.f218626i[i16] & 255), s15, "second") && (m171886d(i16, (short) (this.f218621d[i16] & 255), (short) (this.f218623f[i16] & 255), (short) (this.f218625h[i16] & 255), s15, "first") && z14);
            if (this.f218623f[i16] == 0 && this.f218622e[i16] == 0) {
                byte b14 = this.f218621d[i16];
                byte b15 = this.f218625h[i16];
                if ((b14 & 255) + (b15 & 255) < i14) {
                    zArr[(b14 & 255) + (b15 & 255)] = true;
                }
            }
            i16++;
            s14 = s15;
        }
        for (int i17 = 0; i17 < i14; i17++) {
            if (i17 != 0 && !zArr[i17]) {
                if (i17 >= 3) {
                    f218618k.mo219067a("VCDiff: Bad code table; there is no opcode for inst COPY, size 0, mode {}", Integer.valueOf(i17 - 3));
                } else {
                    f218618k.mo219067a("VCDiff: Bad code table; there is no opcode for inst {}, size -,  mode 0", m171885a(i17));
                }
                z14 = false;
            }
        }
        return z14;
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C55247d clone() {
        return new C55247d(this.f218621d, this.f218622e, this.f218623f, this.f218624g, this.f218625h, this.f218626i);
    }

    /* renamed from: f */
    public byte[] m171889f() {
        if (this.f218627j == null) {
            synchronized (this) {
                try {
                    if (this.f218627j == null) {
                        this.f218627j = new byte[this.f218621d.length + this.f218622e.length + this.f218623f.length + this.f218624g.length + this.f218625h.length + this.f218626i.length];
                        System.arraycopy(this.f218621d, 0, this.f218627j, 0, this.f218621d.length);
                        int length = this.f218621d.length;
                        System.arraycopy(this.f218622e, 0, this.f218627j, length, this.f218622e.length);
                        int length2 = length + this.f218622e.length;
                        System.arraycopy(this.f218623f, 0, this.f218627j, length2, this.f218623f.length);
                        int length3 = length2 + this.f218623f.length;
                        System.arraycopy(this.f218624g, 0, this.f218627j, length3, this.f218624g.length);
                        int length4 = length3 + this.f218624g.length;
                        System.arraycopy(this.f218625h, 0, this.f218627j, length4, this.f218625h.length);
                        System.arraycopy(this.f218626i, 0, this.f218627j, length4 + this.f218625h.length, this.f218626i.length);
                        int length5 = this.f218626i.length;
                    }
                } finally {
                }
            }
        }
        return this.f218627j;
    }

    public C55247d(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        this.f218621d = bArr2;
        byte[] bArr3 = new byte[256];
        this.f218622e = bArr3;
        byte[] bArr4 = new byte[256];
        this.f218623f = bArr4;
        byte[] bArr5 = new byte[256];
        this.f218624g = bArr5;
        byte[] bArr6 = new byte[256];
        this.f218625h = bArr6;
        byte[] bArr7 = new byte[256];
        this.f218626i = bArr7;
        this.f218627j = null;
        if (bArr.length == bArr2.length + bArr3.length + bArr4.length + bArr5.length + bArr6.length + bArr7.length) {
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
            int length = bArr2.length;
            System.arraycopy(bArr, length, bArr3, 0, bArr3.length);
            int length2 = length + bArr3.length;
            System.arraycopy(bArr, length2, bArr4, 0, bArr4.length);
            int length3 = length2 + bArr4.length;
            System.arraycopy(bArr, length3, bArr5, 0, bArr5.length);
            int length4 = length3 + bArr5.length;
            System.arraycopy(bArr, length4, bArr6, 0, bArr6.length);
            System.arraycopy(bArr, length4 + bArr6.length, bArr7, 0, bArr7.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    public C55247d(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        byte[] bArr7 = new byte[256];
        this.f218621d = bArr7;
        byte[] bArr8 = new byte[256];
        this.f218622e = bArr8;
        byte[] bArr9 = new byte[256];
        this.f218623f = bArr9;
        byte[] bArr10 = new byte[256];
        this.f218624g = bArr10;
        byte[] bArr11 = new byte[256];
        this.f218625h = bArr11;
        byte[] bArr12 = new byte[256];
        this.f218626i = bArr12;
        this.f218627j = null;
        if (bArr.length == 256 && bArr2.length == 256 && bArr3.length == 256 && bArr4.length == 256 && bArr5.length == 256 && bArr6.length == 256) {
            System.arraycopy(bArr, 0, bArr7, 0, 256);
            System.arraycopy(bArr2, 0, bArr8, 0, 256);
            System.arraycopy(bArr3, 0, bArr9, 0, 256);
            System.arraycopy(bArr4, 0, bArr10, 0, 256);
            System.arraycopy(bArr5, 0, bArr11, 0, 256);
            System.arraycopy(bArr6, 0, bArr12, 0, 256);
            return;
        }
        throw new IllegalArgumentException();
    }
}
