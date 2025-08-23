package com.appsflyer.internal;

import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
public final class AFk1vSDK extends FilterInputStream {
    private final int AFAdRevenueData;
    private int areAllFieldsValid;
    private byte[] component1;
    private int[] component2;
    private byte[] component3;
    private byte[] component4;
    private int copydefault;
    private final int getCurrencyIso4217Code;
    private final int getMediationNetwork;
    private AFk1sSDK getMonetizationNetwork;
    private int getRevenue;
    private int hashCode;
    private int toString;

    public AFk1vSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i14, boolean z14, int i15) throws IOException {
        this(inputStream, iArr, bArr, i14, false, i15, (byte) 0);
    }

    private int AFAdRevenueData() throws IOException {
        if (this.hashCode == Integer.MAX_VALUE) {
            this.hashCode = ((FilterInputStream) this).in.read();
        }
        if (this.areAllFieldsValid == 8) {
            byte[] bArr = this.component4;
            int i14 = this.hashCode;
            bArr[0] = (byte) i14;
            if (i14 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i15 = 1;
            do {
                int i16 = ((FilterInputStream) this).in.read(this.component4, i15, 8 - i15);
                if (i16 <= 0) {
                    break;
                }
                i15 += i16;
            } while (i15 < 8);
            if (i15 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            int i17 = this.getMediationNetwork;
            if (i17 == this.AFAdRevenueData) {
                getCurrencyIso4217Code();
            } else {
                if (this.getRevenue <= i17) {
                    getCurrencyIso4217Code();
                }
                int i18 = this.getRevenue;
                if (i18 < this.AFAdRevenueData) {
                    this.getRevenue = i18 + 1;
                } else {
                    this.getRevenue = 1;
                }
            }
            int i19 = ((FilterInputStream) this).in.read();
            this.hashCode = i19;
            this.areAllFieldsValid = 0;
            this.toString = i19 < 0 ? 8 - (this.component4[7] & 255) : 8;
        }
        return this.toString;
    }

    private void getCurrencyIso4217Code() {
        if (this.copydefault == 2) {
            byte[] bArr = this.component4;
            System.arraycopy(bArr, 0, this.component3, 0, bArr.length);
        }
        byte[] bArr2 = this.component4;
        int i14 = ((bArr2[0] << 24) & DefaultPolylineConfiguration.color) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i15 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i16 = this.getCurrencyIso4217Code;
        AFk1sSDK aFk1sSDK = this.getMonetizationNetwork;
        AFk1tSDK.AFAdRevenueData(i14, i15, false, i16, aFk1sSDK.getCurrencyIso4217Code, aFk1sSDK.getRevenue, this.component2);
        int[] iArr = this.component2;
        int i17 = iArr[0];
        int i18 = iArr[1];
        byte[] bArr3 = this.component4;
        bArr3[0] = (byte) (i17 >> 24);
        bArr3[1] = (byte) (i17 >> 16);
        bArr3[2] = (byte) (i17 >> 8);
        bArr3[3] = (byte) i17;
        bArr3[4] = (byte) (i18 >> 24);
        bArr3[5] = (byte) (i18 >> 16);
        bArr3[6] = (byte) (i18 >> 8);
        bArr3[7] = (byte) i18;
        if (this.copydefault == 2) {
            for (int i19 = 0; i19 < 8; i19++) {
                byte[] bArr4 = this.component4;
                bArr4[i19] = (byte) (bArr4[i19] ^ this.component1[i19]);
            }
            byte[] bArr5 = this.component3;
            System.arraycopy(bArr5, 0, this.component1, 0, bArr5.length);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFAdRevenueData();
        return this.toString - this.areAllFieldsValid;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFAdRevenueData();
        int i14 = this.areAllFieldsValid;
        if (i14 >= this.toString) {
            return -1;
        }
        byte[] bArr = this.component4;
        this.areAllFieldsValid = i14 + 1;
        return bArr[i14] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j14) throws IOException {
        long j15 = 0;
        while (j15 < j14 && read() != -1) {
            j15++;
        }
        return j15;
    }

    private AFk1vSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i14, boolean z14, int i15, byte b14) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.getRevenue = 1;
        this.hashCode = Integer.MAX_VALUE;
        int iMin = Math.min(Math.max(i14, 3), 16);
        this.getCurrencyIso4217Code = iMin;
        this.component4 = new byte[8];
        byte[] bArr2 = new byte[8];
        this.component1 = bArr2;
        this.component3 = new byte[8];
        this.component2 = new int[2];
        this.areAllFieldsValid = 8;
        this.toString = 8;
        this.copydefault = i15;
        if (i15 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.getMonetizationNetwork = new AFk1sSDK(iArr, iMin, true, false);
        this.getMediationNetwork = 100;
        this.AFAdRevenueData = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i14, int i15) throws IOException {
        int i16 = i14 + i15;
        for (int i17 = i14; i17 < i16; i17++) {
            AFAdRevenueData();
            int i18 = this.areAllFieldsValid;
            if (i18 >= this.toString) {
                if (i17 == i14) {
                    return -1;
                }
                return i15 - (i16 - i17);
            }
            byte[] bArr2 = this.component4;
            this.areAllFieldsValid = i18 + 1;
            bArr[i17] = bArr2[i18];
        }
        return i15;
    }
}
