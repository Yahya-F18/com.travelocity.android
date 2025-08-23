package com.appsflyer.internal;

import com.expedia.bookings.data.SuggestionResultType;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
public final class AFk1oSDK extends FilterInputStream {
    private int AFInAppEventType;
    private int AFLogger;
    private final byte[][] areAllFieldsValid;
    private final byte[] component1;
    private final int[] component2;
    private final int component3;
    private final int[] component4;
    private int copy;
    private final int copydefault;
    private final byte[] equals;
    private final int hashCode;
    private int toString;
    private static final byte[] getMonetizationNetwork = AFk1uSDK.getMonetizationNetwork;
    private static final int[] getRevenue = AFk1uSDK.getMediationNetwork;
    private static final int[] getMediationNetwork = AFk1uSDK.AFAdRevenueData;
    private static final int[] getCurrencyIso4217Code = AFk1uSDK.getCurrencyIso4217Code;
    private static final int[] AFAdRevenueData = AFk1uSDK.getRevenue;

    public AFk1oSDK(InputStream inputStream, int i14, byte[] bArr, byte[][] bArr2) {
        this(inputStream, i14, bArr, bArr2, (byte) 0);
    }

    private void AFAdRevenueData(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.component4;
        boolean z14 = true;
        char c14 = 2;
        char c15 = '\b';
        char c16 = 3;
        int i14 = (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int[] iArr2 = this.component2;
        iArr[0] = i14 ^ iArr2[0];
        char c17 = 5;
        char c18 = 6;
        iArr[1] = ((((bArr[4] << 24) | ((bArr[5] & 255) << 16)) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ iArr2[1];
        iArr[2] = ((bArr[11] & 255) | (((bArr[8] << 24) | ((bArr[9] & 255) << 16)) | ((bArr[10] & 255) << 8))) ^ iArr2[2];
        char c19 = 14;
        iArr[3] = (((((bArr[13] & 255) << 16) | (bArr[12] << 24)) | ((bArr[14] & 255) << 8)) | (bArr[15] & 255)) ^ iArr2[3];
        int i15 = 1;
        int i16 = 4;
        while (i15 < this.component3) {
            int[] iArr3 = getRevenue;
            int[] iArr4 = this.component4;
            boolean z15 = z14;
            byte[][] bArr3 = this.areAllFieldsValid;
            byte[] bArr4 = bArr3[0];
            int i17 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = getMediationNetwork;
            byte[] bArr5 = bArr3[z15 ? 1 : 0];
            char c24 = c14;
            int i18 = i17 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & SuggestionResultType.REGION];
            int[] iArr6 = getCurrencyIso4217Code;
            byte[] bArr6 = bArr3[c24];
            char c25 = c16;
            int i19 = i18 ^ iArr6[(iArr4[bArr6[0]] >>> 8) & SuggestionResultType.REGION];
            int[] iArr7 = AFAdRevenueData;
            byte[] bArr7 = bArr3[c25];
            char c26 = c15;
            int i24 = i19 ^ iArr7[iArr4[bArr7[0]] & SuggestionResultType.REGION];
            int[] iArr8 = this.component2;
            int i25 = i24 ^ iArr8[i16];
            char c27 = c19;
            char c28 = c17;
            int i26 = (((iArr3[iArr4[bArr4[z15 ? 1 : 0]] >>> 24] ^ iArr5[(iArr4[bArr5[z15 ? 1 : 0]] >>> 16) & SuggestionResultType.REGION]) ^ iArr6[(iArr4[bArr6[z15 ? 1 : 0]] >>> 8) & SuggestionResultType.REGION]) ^ iArr7[iArr4[bArr7[z15 ? 1 : 0]] & SuggestionResultType.REGION]) ^ iArr8[i16 + 1];
            int i27 = (((iArr3[iArr4[bArr4[c24]] >>> 24] ^ iArr5[(iArr4[bArr5[c24]] >>> 16) & SuggestionResultType.REGION]) ^ iArr6[(iArr4[bArr6[c24]] >>> 8) & SuggestionResultType.REGION]) ^ iArr7[iArr4[bArr7[c24]] & SuggestionResultType.REGION]) ^ iArr8[i16 + 2];
            int i28 = (((iArr3[iArr4[bArr4[c25]] >>> 24] ^ iArr5[(iArr4[bArr5[c25]] >>> 16) & SuggestionResultType.REGION]) ^ iArr6[(iArr4[bArr6[c25]] >>> 8) & SuggestionResultType.REGION]) ^ iArr7[iArr4[bArr7[c25]] & SuggestionResultType.REGION]) ^ iArr8[i16 + 3];
            iArr4[0] = i25;
            iArr4[z15 ? 1 : 0] = i26;
            iArr4[c24] = i27;
            iArr4[c25] = i28;
            i15++;
            i16 += 4;
            z14 = z15 ? 1 : 0;
            c14 = c24;
            c16 = c25;
            c15 = c26;
            c17 = c28;
            c19 = c27;
            c18 = c18;
        }
        boolean z16 = z14;
        char c29 = c14;
        char c34 = c16;
        char c35 = c15;
        int[] iArr9 = this.component2;
        int i29 = iArr9[i16];
        byte[] bArr8 = getMonetizationNetwork;
        int[] iArr10 = this.component4;
        byte[][] bArr9 = this.areAllFieldsValid;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i29 >>> 24));
        byte[] bArr11 = bArr9[z16 ? 1 : 0];
        bArr2[z16 ? 1 : 0] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & SuggestionResultType.REGION] ^ (i29 >>> 16));
        byte[] bArr12 = bArr9[c29];
        bArr2[c29] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & SuggestionResultType.REGION] ^ (i29 >>> 8));
        byte[] bArr13 = bArr9[c34];
        bArr2[c34] = (byte) (i29 ^ bArr8[iArr10[bArr13[0]] & SuggestionResultType.REGION]);
        int i34 = iArr9[i16 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[z16 ? 1 : 0]] >>> 24] ^ (i34 >>> 24));
        bArr2[c17] = (byte) (bArr8[(iArr10[bArr11[z16 ? 1 : 0]] >>> 16) & SuggestionResultType.REGION] ^ (i34 >>> 16));
        bArr2[c18] = (byte) (bArr8[(iArr10[bArr12[z16 ? 1 : 0]] >>> 8) & SuggestionResultType.REGION] ^ (i34 >>> 8));
        bArr2[7] = (byte) (i34 ^ bArr8[iArr10[bArr13[z16 ? 1 : 0]] & SuggestionResultType.REGION]);
        int i35 = iArr9[i16 + 2];
        bArr2[c35] = (byte) (bArr8[iArr10[bArr10[c29]] >>> 24] ^ (i35 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[c29]] >>> 16) & SuggestionResultType.REGION] ^ (i35 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[c29]] >>> 8) & SuggestionResultType.REGION] ^ (i35 >>> 8));
        bArr2[11] = (byte) (i35 ^ bArr8[iArr10[bArr13[c29]] & SuggestionResultType.REGION]);
        int i36 = iArr9[i16 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[c34]] >>> 24] ^ (i36 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[c34]] >>> 16) & SuggestionResultType.REGION] ^ (i36 >>> 16));
        bArr2[c19] = (byte) (bArr8[(iArr10[bArr12[c34]] >>> 8) & SuggestionResultType.REGION] ^ (i36 >>> 8));
        bArr2[15] = (byte) (bArr8[iArr10[bArr13[c34]] & SuggestionResultType.REGION] ^ i36);
    }

    private int getMediationNetwork() throws IOException {
        if (this.toString == Integer.MAX_VALUE) {
            this.toString = ((FilterInputStream) this).in.read();
        }
        if (this.AFInAppEventType == 16) {
            byte[] bArr = this.component1;
            int i14 = this.toString;
            bArr[0] = (byte) i14;
            if (i14 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i15 = 1;
            do {
                int i16 = ((FilterInputStream) this).in.read(this.component1, i15, 16 - i15);
                if (i16 <= 0) {
                    break;
                }
                i15 += i16;
            } while (i15 < 16);
            if (i15 < 16) {
                throw new IllegalStateException("unexpected block size");
            }
            int i17 = this.copydefault;
            if (i17 == this.hashCode) {
                AFAdRevenueData(this.component1, this.equals);
            } else {
                if (this.copy <= i17) {
                    AFAdRevenueData(this.component1, this.equals);
                } else {
                    byte[] bArr2 = this.component1;
                    System.arraycopy(bArr2, 0, this.equals, 0, bArr2.length);
                }
                int i18 = this.copy;
                if (i18 < this.hashCode) {
                    this.copy = i18 + 1;
                } else {
                    this.copy = 1;
                }
            }
            int i19 = ((FilterInputStream) this).in.read();
            this.toString = i19;
            this.AFInAppEventType = 0;
            this.AFLogger = i19 < 0 ? 16 - (this.equals[15] & 255) : 16;
        }
        return this.AFLogger;
    }

    private static byte[][] getRevenue(byte[][] bArr) {
        byte[][] bArr2 = new byte[bArr.length][];
        for (int i14 = 0; i14 < bArr.length; i14++) {
            bArr2[i14] = new byte[bArr[i14].length];
            int i15 = 0;
            while (true) {
                byte[] bArr3 = bArr[i14];
                if (i15 < bArr3.length) {
                    bArr2[i14][bArr3[i15]] = (byte) i15;
                    i15++;
                }
            }
        }
        return bArr2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getMediationNetwork();
        return this.AFLogger - this.AFInAppEventType;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i14) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        getMediationNetwork();
        int i14 = this.AFInAppEventType;
        if (i14 >= this.AFLogger) {
            return -1;
        }
        byte[] bArr = this.equals;
        this.AFInAppEventType = i14 + 1;
        return bArr[i14] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j14) throws IOException {
        long j15 = 0;
        while (j15 < j14 && read() != -1) {
            j15++;
        }
        return j15;
    }

    private AFk1oSDK(InputStream inputStream, int i14, byte[] bArr, byte[][] bArr2, byte b14) {
        super(new BufferedInputStream(inputStream, 4096));
        this.component4 = new int[4];
        this.component1 = new byte[16];
        this.equals = new byte[16];
        this.copy = 1;
        this.toString = Integer.MAX_VALUE;
        this.AFInAppEventType = 16;
        this.AFLogger = 16;
        this.component3 = i14;
        this.component2 = AFk1uSDK.getCurrencyIso4217Code(bArr, i14);
        this.areAllFieldsValid = getRevenue(bArr2);
        this.copydefault = 100;
        this.hashCode = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i14, int i15) throws IOException {
        int i16 = i14 + i15;
        for (int i17 = i14; i17 < i16; i17++) {
            getMediationNetwork();
            int i18 = this.AFInAppEventType;
            if (i18 >= this.AFLogger) {
                if (i17 == i14) {
                    return -1;
                }
                return i15 - (i16 - i17);
            }
            byte[] bArr2 = this.equals;
            this.AFInAppEventType = i18 + 1;
            bArr[i17] = bArr2[i18];
        }
        return i15;
    }
}
