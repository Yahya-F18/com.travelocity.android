package com.google.android.libraries.places.internal;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbni {
    String zza;
    String zzb;
    int zzc = -1;

    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008d, code lost:
    
        if ((r12 - r10) == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x008f, code lost:
    
        r3[r7] = (byte) r14;
        r11 = r17;
        r7 = r7 + 1;
        r10 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d7, code lost:
    
        if (r8 == 16) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d9, code lost:
    
        if (r9 != (-1)) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00db, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00dc, code lost:
    
        r0 = r8 - r9;
        java.lang.System.arraycopy(r3, r9, r3, 16 - r0, r0);
        java.util.Arrays.fill(r3, r9, (16 - r8) + r9, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ec, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f2, code lost:
    
        throw new java.lang.AssertionError();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.net.InetAddress zzf(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbni.zzf(java.lang.String, int, int):java.net.InetAddress");
    }

    public final String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.zza);
        sb4.append("://");
        if (this.zzb.indexOf(58) != -1) {
            sb4.append('[');
            sb4.append(this.zzb);
            sb4.append(']');
        } else {
            sb4.append(this.zzb);
        }
        int iZzd = zzd();
        if (iZzd != zzbnj.zzc(this.zza)) {
            sb4.append(':');
            sb4.append(iZzd);
        }
        return sb4.toString();
    }

    public final zzbni zza(String str) {
        this.zza = CarSearchUrlQueryParams.SCHEME_HTTPS;
        return this;
    }

    public final zzbni zzb(String str) {
        int i14;
        String strSubstring;
        if (str == null) {
            throw new IllegalArgumentException("host == null");
        }
        int i15 = 0;
        int iCharCount = 0;
        while (true) {
            int length = str.length();
            i14 = -1;
            if (iCharCount >= length) {
                strSubstring = str.substring(0, length);
                break;
            }
            if (str.charAt(iCharCount) != '%') {
                iCharCount++;
            } else {
                zzbov zzbovVar = new zzbov();
                zzbovVar.zzw(str, 0, iCharCount);
                while (iCharCount < length) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt != 37) {
                        zzbovVar.zzx(iCodePointAt);
                    } else {
                        int i16 = iCharCount + 2;
                        if (i16 < length) {
                            int iZzd = zzbnj.zzd(str.charAt(iCharCount + 1));
                            int iZzd2 = zzbnj.zzd(str.charAt(i16));
                            if (iZzd != -1 && iZzd2 != -1) {
                                zzbovVar.zzA((iZzd << 4) + iZzd2);
                                iCharCount = i16;
                                iCodePointAt = 37;
                            }
                        }
                        iCodePointAt = 37;
                        zzbovVar.zzx(iCodePointAt);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                strSubstring = zzbovVar.zzo();
            }
        }
        String strZzo = null;
        if (strSubstring.startsWith("[") && strSubstring.endsWith("]")) {
            InetAddress inetAddressZzf = zzf(strSubstring, 1, strSubstring.length() - 1);
            if (inetAddressZzf != null) {
                byte[] address = inetAddressZzf.getAddress();
                if (address.length != 16) {
                    throw new AssertionError();
                }
                int i17 = 0;
                int i18 = 0;
                while (i17 < address.length) {
                    int i19 = i17;
                    while (i19 < 16 && address[i19] == 0 && address[i19 + 1] == 0) {
                        i19 += 2;
                    }
                    int i24 = i19 - i17;
                    int i25 = i24 > i18 ? i24 : i18;
                    if (i24 > i18) {
                        i14 = i17;
                    }
                    i17 = i19 + 2;
                    i18 = i25;
                }
                zzbov zzbovVar2 = new zzbov();
                while (i15 < address.length) {
                    if (i15 == i14) {
                        zzbovVar2.zzA(58);
                        i15 += i18;
                        if (i15 == 16) {
                            zzbovVar2.zzA(58);
                        }
                    } else {
                        if (i15 > 0) {
                            zzbovVar2.zzA(58);
                        }
                        zzbovVar2.zzD(((address[i15] & 255) << 8) | (address[i15 + 1] & 255));
                        i15 += 2;
                    }
                }
                strZzo = zzbovVar2.zzo();
            }
        } else {
            try {
                String lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    while (true) {
                        if (i15 >= lowerCase.length()) {
                            strZzo = lowerCase;
                            break;
                        }
                        char cCharAt = lowerCase.charAt(i15);
                        if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                            break;
                        }
                        i15++;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (strZzo == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        this.zzb = strZzo;
        return this;
    }

    public final zzbni zzc(int i14) {
        if (i14 > 0 && i14 <= 65535) {
            this.zzc = i14;
            return this;
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 17);
        sb4.append("unexpected port: ");
        sb4.append(i14);
        throw new IllegalArgumentException(sb4.toString());
    }

    public final int zzd() {
        int i14 = this.zzc;
        return i14 != -1 ? i14 : zzbnj.zzc(this.zza);
    }

    public final zzbnj zze() {
        if (this.zza == null) {
            throw new IllegalStateException("scheme == null");
        }
        if (this.zzb != null) {
            return new zzbnj(this, null);
        }
        throw new IllegalStateException("host == null");
    }
}
