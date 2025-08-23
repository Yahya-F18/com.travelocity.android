package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzase {
    static {
        if (zzasb.zza() && zzasb.zzb()) {
            int i14 = zzaob.zza;
        }
    }

    public static int zza(String str) {
        int length = str.length();
        int i14 = 0;
        int i15 = 0;
        while (i15 < length && str.charAt(i15) < 128) {
            i15++;
        }
        int i16 = length;
        while (true) {
            if (i15 >= length) {
                break;
            }
            char cCharAt = str.charAt(i15);
            if (cCharAt < 2048) {
                i16 += (127 - cCharAt) >>> 31;
                i15++;
            } else {
                int length2 = str.length();
                while (i15 < length2) {
                    char cCharAt2 = str.charAt(i15);
                    if (cCharAt2 < 2048) {
                        i14 += (127 - cCharAt2) >>> 31;
                    } else {
                        i14 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i15) < 65536) {
                                throw new zzasd(i15, length2);
                            }
                            i15++;
                        }
                    }
                    i15++;
                }
                i16 += i14;
            }
        }
        if (i16 >= length) {
            return i16;
        }
        long j14 = i16 + 4294967296L;
        StringBuilder sb4 = new StringBuilder(String.valueOf(j14).length() + 34);
        sb4.append("UTF-8 length does not fit in int: ");
        sb4.append(j14);
        throw new IllegalArgumentException(sb4.toString());
    }

    public static int zzb(String str, byte[] bArr, int i14, int i15) {
        int i16;
        int i17;
        int i18;
        char cCharAt;
        int length = str.length();
        int i19 = 0;
        while (true) {
            i16 = i14 + i15;
            if (i19 >= length || (i18 = i19 + i14) >= i16 || (cCharAt = str.charAt(i19)) >= 128) {
                break;
            }
            bArr[i18] = (byte) cCharAt;
            i19++;
        }
        if (i19 == length) {
            return i14 + length;
        }
        int i24 = i14 + i19;
        while (i19 < length) {
            char cCharAt2 = str.charAt(i19);
            if (cCharAt2 < 128 && i24 < i16) {
                bArr[i24] = (byte) cCharAt2;
                i24++;
            } else if (cCharAt2 < 2048 && i24 <= i16 - 2) {
                bArr[i24] = (byte) ((cCharAt2 >>> 6) | 960);
                bArr[i24 + 1] = (byte) ((cCharAt2 & '?') | 128);
                i24 += 2;
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i24 > i16 - 3) {
                    if (i24 > i16 - 4) {
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i17 = i19 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i17)))) {
                            throw new zzasd(i19, length);
                        }
                        StringBuilder sb4 = new StringBuilder(String.valueOf(cCharAt2).length() + 25 + String.valueOf(i24).length());
                        sb4.append("Failed writing ");
                        sb4.append(cCharAt2);
                        sb4.append(" at index ");
                        sb4.append(i24);
                        throw new ArrayIndexOutOfBoundsException(sb4.toString());
                    }
                    int i25 = i19 + 1;
                    if (i25 != str.length()) {
                        char cCharAt3 = str.charAt(i25);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int i26 = i24 + 3;
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i24] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i24 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i24 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i24 += 4;
                            bArr[i26] = (byte) ((codePoint & 63) | 128);
                            i19 = i25;
                        } else {
                            i19 = i25;
                        }
                    }
                    throw new zzasd(i19 - 1, length);
                }
                bArr[i24] = (byte) ((cCharAt2 >>> '\f') | 480);
                bArr[i24 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                bArr[i24 + 2] = (byte) ((cCharAt2 & '?') | 128);
                i24 += 3;
            }
            i19++;
        }
        return i24;
    }

    public static String zzc(byte[] bArr, int i14, int i15) throws zzaqa {
        int i16;
        int length = bArr.length;
        if ((((length - i14) - i15) | i14 | i15) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i14), Integer.valueOf(i15)));
        }
        int i17 = i14 + i15;
        char[] cArr = new char[i15];
        int i18 = 0;
        while (i14 < i17) {
            byte b14 = bArr[i14];
            if (!zzasc.zza(b14)) {
                break;
            }
            i14++;
            cArr[i18] = (char) b14;
            i18++;
        }
        int i19 = i18;
        while (i14 < i17) {
            int i24 = i14 + 1;
            byte b15 = bArr[i14];
            if (zzasc.zza(b15)) {
                cArr[i19] = (char) b15;
                i19++;
                i14 = i24;
                while (i14 < i17) {
                    byte b16 = bArr[i14];
                    if (zzasc.zza(b16)) {
                        i14++;
                        cArr[i19] = (char) b16;
                        i19++;
                    }
                }
            } else {
                if (b15 < -32) {
                    if (i24 >= i17) {
                        throw new zzaqa("Protocol message had invalid UTF-8.");
                    }
                    i16 = i19 + 1;
                    i14 += 2;
                    zzasc.zzb(b15, bArr[i24], cArr, i19);
                } else if (b15 < -16) {
                    if (i24 >= i17 - 1) {
                        throw new zzaqa("Protocol message had invalid UTF-8.");
                    }
                    i16 = i19 + 1;
                    int i25 = i14 + 2;
                    i14 += 3;
                    zzasc.zzc(b15, bArr[i24], bArr[i25], cArr, i19);
                } else {
                    if (i24 >= i17 - 2) {
                        throw new zzaqa("Protocol message had invalid UTF-8.");
                    }
                    byte b17 = bArr[i24];
                    int i26 = i14 + 3;
                    byte b18 = bArr[i14 + 2];
                    i14 += 4;
                    zzasc.zzd(b15, b17, b18, bArr[i26], cArr, i19);
                    i19 += 2;
                }
                i19 = i16;
            }
        }
        return new String(cArr, 0, i19);
    }
}
