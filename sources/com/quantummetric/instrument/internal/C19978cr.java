package com.quantummetric.instrument.internal;

import com.expedia.bookings.data.SuggestionResultType;
import java.util.zip.Checksum;

/* renamed from: com.quantummetric.instrument.internal.cr */
/* loaded from: classes11.dex */
final class C19978cr implements Checksum {

    /* renamed from: a */
    private final long f67192a = 0;

    /* renamed from: b */
    private long f67193b;

    /* renamed from: c */
    private long f67194c;

    /* renamed from: d */
    private int f67195d;

    /* renamed from: e */
    private int f67196e;

    /* renamed from: f */
    private long f67197f;

    /* renamed from: g */
    private long f67198g;

    /* renamed from: h */
    private boolean f67199h;

    /* renamed from: i */
    private long f67200i;

    /* renamed from: j */
    private long f67201j;

    /* renamed from: a */
    private static long m56695a(byte[] bArr, int i14) {
        return (bArr[i14 + 7] << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
    }

    @Override // java.util.zip.Checksum
    public final long getValue() {
        if (!this.f67199h) {
            this.f67199h = true;
            this.f67200i = this.f67193b;
            this.f67201j = this.f67194c;
            int i14 = this.f67196e;
            if (i14 > 0) {
                if (i14 > 8) {
                    this.f67201j = (Long.rotateLeft(this.f67198g * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ this.f67201j;
                }
                this.f67200i = (Long.rotateLeft(this.f67197f * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f67200i;
            }
            long j14 = this.f67200i;
            int i15 = this.f67195d;
            long j15 = this.f67201j ^ i15;
            long j16 = (j14 ^ i15) + j15;
            long j17 = j15 + j16;
            long j18 = (j16 ^ (j16 >>> 33)) * (-49064778989728563L);
            long j19 = (j18 ^ (j18 >>> 33)) * (-4265267296055464877L);
            long j24 = (j17 ^ (j17 >>> 33)) * (-49064778989728563L);
            long j25 = (j24 ^ (j24 >>> 33)) * (-4265267296055464877L);
            long j26 = (j25 >>> 33) ^ j25;
            long j27 = (j19 ^ (j19 >>> 33)) + j26;
            this.f67200i = j27;
            this.f67201j = j26 + j27;
        }
        return this.f67200i;
    }

    @Override // java.util.zip.Checksum
    public final void reset() {
        long j14 = this.f67192a;
        this.f67194c = j14;
        this.f67193b = j14;
        this.f67195d = 0;
        this.f67196e = 0;
        this.f67199h = false;
        this.f67198g = 0L;
        this.f67197f = 0L;
        this.f67201j = 0L;
        this.f67200i = 0L;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    @Override // java.util.zip.Checksum
    public final void update(int i14) {
        long j14;
        long j15;
        int i15;
        long j16;
        long j17;
        long j18;
        int i16;
        long j19;
        this.f67199h = false;
        int i17 = this.f67196e;
        switch (i17) {
            case 0:
                j14 = i14 & SuggestionResultType.REGION;
                this.f67197f = j14;
                break;
            case 1:
                j15 = this.f67197f;
                i15 = (i14 & SuggestionResultType.REGION) << 8;
                j16 = i15;
                j14 = j15 | j16;
                this.f67197f = j14;
                break;
            case 2:
                j15 = this.f67197f;
                i15 = (i14 & SuggestionResultType.REGION) << 16;
                j16 = i15;
                j14 = j15 | j16;
                this.f67197f = j14;
                break;
            case 3:
                j14 = this.f67197f | ((i14 & 255) << 24);
                this.f67197f = j14;
                break;
            case 4:
                j14 = ((255 & i14) << 32) | this.f67197f;
                this.f67197f = j14;
                break;
            case 5:
                j15 = this.f67197f;
                j16 = (i14 & 255) << 40;
                j14 = j15 | j16;
                this.f67197f = j14;
                break;
            case 6:
                j15 = this.f67197f;
                j16 = (255 & i14) << 48;
                j14 = j15 | j16;
                this.f67197f = j14;
                break;
            case 7:
                j15 = this.f67197f;
                j16 = (i14 & 255) << 56;
                j14 = j15 | j16;
                this.f67197f = j14;
                break;
            case 8:
                j17 = i14 & SuggestionResultType.REGION;
                this.f67198g = j17;
                break;
            case 9:
                j18 = this.f67198g;
                i16 = (i14 & SuggestionResultType.REGION) << 8;
                j19 = i16;
                j17 = j18 | j19;
                this.f67198g = j17;
                break;
            case 10:
                j18 = this.f67198g;
                i16 = (i14 & SuggestionResultType.REGION) << 16;
                j19 = i16;
                j17 = j18 | j19;
                this.f67198g = j17;
                break;
            case 11:
                j17 = this.f67198g | ((i14 & 255) << 24);
                this.f67198g = j17;
                break;
            case 12:
                j17 = ((255 & i14) << 32) | this.f67198g;
                this.f67198g = j17;
                break;
            case 13:
                j18 = this.f67198g;
                j19 = (i14 & 255) << 40;
                j17 = j18 | j19;
                this.f67198g = j17;
                break;
            case 14:
                j18 = this.f67198g;
                j19 = (255 & i14) << 48;
                j17 = j18 | j19;
                this.f67198g = j17;
                break;
            case 15:
                j18 = this.f67198g;
                j19 = (i14 & 255) << 56;
                j17 = j18 | j19;
                this.f67198g = j17;
                break;
        }
        int i18 = i17 + 1;
        this.f67196e = i18;
        if (i18 == 16) {
            m56696a(this.f67197f, this.f67198g);
            this.f67196e = 0;
        }
        this.f67195d++;
    }

    /* renamed from: a */
    private void m56696a(long j14, long j15) {
        long jRotateLeft = (Long.rotateLeft(j14 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f67193b;
        this.f67193b = jRotateLeft;
        this.f67193b = ((Long.rotateLeft(jRotateLeft, 27) + this.f67194c) * 5) + 1390208809;
        long jRotateLeft2 = (Long.rotateLeft(j15 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ this.f67194c;
        this.f67194c = jRotateLeft2;
        this.f67194c = ((Long.rotateLeft(jRotateLeft2, 31) + this.f67193b) * 5) + 944331445;
    }

    @Override // java.util.zip.Checksum
    public final void update(byte[] bArr, int i14, int i15) {
        this.f67199h = false;
        while (this.f67196e != 0 && i15 > 0) {
            update(bArr[i14]);
            i14++;
            i15--;
        }
        int i16 = i15 & 15;
        int i17 = (i15 + i14) - i16;
        for (int i18 = i14; i18 < i17; i18 += 16) {
            m56696a(m56695a(bArr, i18), m56695a(bArr, i18 + 8));
        }
        this.f67195d += i17 - i14;
        for (int i19 = 0; i19 < i16; i19++) {
            update(bArr[i17 + i19]);
        }
    }
}
