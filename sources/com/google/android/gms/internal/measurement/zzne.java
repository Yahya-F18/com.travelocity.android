package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzne extends zznb {
    @Override // com.google.android.gms.internal.measurement.zznb
    public final int zza(String str, byte[] bArr, int i14, int i15) {
        int i16;
        int i17;
        char cCharAt;
        int length = str.length();
        int i18 = i15 + i14;
        int i19 = 0;
        while (i19 < length && (i17 = i19 + i14) < i18 && (cCharAt = str.charAt(i19)) < 128) {
            bArr[i17] = (byte) cCharAt;
            i19++;
        }
        if (i19 == length) {
            return i14 + length;
        }
        int i24 = i14 + i19;
        while (i19 < length) {
            char cCharAt2 = str.charAt(i19);
            if (cCharAt2 < 128 && i24 < i18) {
                bArr[i24] = (byte) cCharAt2;
                i24++;
            } else if (cCharAt2 < 2048 && i24 <= i18 - 2) {
                int i25 = i24 + 1;
                bArr[i24] = (byte) ((cCharAt2 >>> 6) | 960);
                i24 += 2;
                bArr[i25] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i24 > i18 - 3) {
                    if (i24 > i18 - 4) {
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i16 = i19 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i16)))) {
                            throw new zznd(i19, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i24);
                    }
                    int i26 = i19 + 1;
                    if (i26 != str.length()) {
                        char cCharAt3 = str.charAt(i26);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i24] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i24 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i27 = i24 + 3;
                            bArr[i24 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i24 += 4;
                            bArr[i27] = (byte) ((codePoint & 63) | 128);
                            i19 = i26;
                        } else {
                            i19 = i26;
                        }
                    }
                    throw new zznd(i19 - 1, length);
                }
                bArr[i24] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i28 = i24 + 2;
                bArr[i24 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i24 += 3;
                bArr[i28] = (byte) ((cCharAt2 & '?') | 128);
            }
            i19++;
        }
        return i24;
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final int zza(int i14, byte[] bArr, int i15, int i16) {
        while (i15 < i16 && bArr[i15] >= 0) {
            i15++;
        }
        if (i15 >= i16) {
            return 0;
        }
        while (i15 < i16) {
            int i17 = i15 + 1;
            byte b14 = bArr[i15];
            if (b14 < 0) {
                if (b14 < -32) {
                    if (i17 >= i16) {
                        return b14;
                    }
                    if (b14 >= -62) {
                        i15 += 2;
                        if (bArr[i17] > -65) {
                        }
                    }
                    return -1;
                }
                if (b14 >= -16) {
                    if (i17 >= i16 - 2) {
                        return zzna.zza(bArr, i17, i16);
                    }
                    int i18 = i15 + 2;
                    byte b15 = bArr[i17];
                    if (b15 <= -65 && (((b14 << 28) + (b15 + 112)) >> 30) == 0) {
                        int i19 = i15 + 3;
                        if (bArr[i18] <= -65) {
                            i15 += 4;
                            if (bArr[i19] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i17 >= i16 - 1) {
                    return zzna.zza(bArr, i17, i16);
                }
                int i24 = i15 + 2;
                byte b16 = bArr[i17];
                if (b16 <= -65 && ((b14 != -32 || b16 >= -96) && (b14 != -19 || b16 < -96))) {
                    i15 += 3;
                    if (bArr[i24] > -65) {
                    }
                }
                return -1;
            }
            i15 = i17;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final String zza(byte[] bArr, int i14, int i15) throws zzkp {
        if ((i14 | i15 | ((bArr.length - i14) - i15)) >= 0) {
            int i16 = i14 + i15;
            char[] cArr = new char[i15];
            int i17 = 0;
            while (i14 < i16) {
                byte b14 = bArr[i14];
                if (b14 < 0) {
                    break;
                }
                i14++;
                zznc.zza(b14, cArr, i17);
                i17++;
            }
            int i18 = i17;
            while (i14 < i16) {
                int i19 = i14 + 1;
                byte b15 = bArr[i14];
                if (b15 >= 0) {
                    int i24 = i18 + 1;
                    zznc.zza(b15, cArr, i18);
                    int i25 = i19;
                    while (i25 < i16) {
                        byte b16 = bArr[i25];
                        if (b16 < 0) {
                            break;
                        }
                        i25++;
                        zznc.zza(b16, cArr, i24);
                        i24++;
                    }
                    i18 = i24;
                    i14 = i25;
                } else if (b15 < -32) {
                    if (i19 < i16) {
                        i14 += 2;
                        zznc.zza(b15, bArr[i19], cArr, i18);
                        i18++;
                    } else {
                        throw zzkp.zzd();
                    }
                } else if (b15 < -16) {
                    if (i19 < i16 - 1) {
                        int i26 = i14 + 2;
                        i14 += 3;
                        zznc.zza(b15, bArr[i19], bArr[i26], cArr, i18);
                        i18++;
                    } else {
                        throw zzkp.zzd();
                    }
                } else if (i19 < i16 - 2) {
                    byte b17 = bArr[i19];
                    int i27 = i14 + 3;
                    byte b18 = bArr[i14 + 2];
                    i14 += 4;
                    zznc.zza(b15, b17, b18, bArr[i27], cArr, i18);
                    i18 += 2;
                } else {
                    throw zzkp.zzd();
                }
            }
            return new String(cArr, 0, i18);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i14), Integer.valueOf(i15)));
    }
}
