package p529q6;

import java.io.IOException;
import p037b6.InterfaceC6093r;

/* compiled from: VarintReader.java */
/* renamed from: q6.g */
/* loaded from: classes12.dex */
public final class C62008g {

    /* renamed from: d */
    public static final long[] f246569d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a */
    public final byte[] f246570a = new byte[8];

    /* renamed from: b */
    public int f246571b;

    /* renamed from: c */
    public int f246572c;

    /* renamed from: a */
    public static long m193373a(byte[] bArr, int i14, boolean z14) {
        long j14 = bArr[0] & 255;
        if (z14) {
            j14 &= ~f246569d[i14 - 1];
        }
        for (int i15 = 1; i15 < i14; i15++) {
            j14 = (j14 << 8) | (bArr[i15] & 255);
        }
        return j14;
    }

    /* renamed from: c */
    public static int m193374c(int i14) {
        int i15 = 0;
        while (true) {
            long[] jArr = f246569d;
            if (i15 >= jArr.length) {
                return -1;
            }
            if ((jArr[i15] & i14) != 0) {
                return i15 + 1;
            }
            i15++;
        }
    }

    /* renamed from: b */
    public int m193375b() {
        return this.f246572c;
    }

    /* renamed from: d */
    public long m193376d(InterfaceC6093r interfaceC6093r, boolean z14, boolean z15, int i14) throws IOException {
        if (this.f246571b == 0) {
            if (!interfaceC6093r.mo26881e(this.f246570a, 0, 1, z14)) {
                return -1L;
            }
            int iM193374c = m193374c(this.f246570a[0] & 255);
            this.f246572c = iM193374c;
            if (iM193374c == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f246571b = 1;
        }
        int i15 = this.f246572c;
        if (i15 > i14) {
            this.f246571b = 0;
            return -2L;
        }
        if (i15 != 1) {
            interfaceC6093r.readFully(this.f246570a, 1, i15 - 1);
        }
        this.f246571b = 0;
        return m193373a(this.f246570a, this.f246572c, z15);
    }

    /* renamed from: e */
    public void m193377e() {
        this.f246571b = 0;
        this.f246572c = 0;
    }
}
